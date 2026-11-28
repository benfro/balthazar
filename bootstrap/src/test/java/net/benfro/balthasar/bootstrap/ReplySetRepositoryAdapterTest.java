package net.benfro.balthasar.bootstrap;

import io.quarkus.test.TestTransaction;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import net.benfro.balthasar.application.port.out.form.FormRepository;
import net.benfro.balthasar.application.port.out.replyset.ReplySetRepository;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.Question;
import net.benfro.balthasar.domain.model.QuestionCategory;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;
import net.benfro.balthasar.domain.model.TextReply;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the persistence adapter against a real PostgreSQL (Dev Services) through the port interface.
 * A question row must exist first (reply_set.question_id has a foreign key to it), so a Form is
 * saved through its own repository to set one up - the two aggregates are still never loaded together.
 */
@QuarkusTest
class ReplySetRepositoryAdapterTest {

    @Inject
    ReplySetRepository repository;

    @Inject
    FormRepository forms;

    @Inject
    EntityManager em;

    @Test
    @TestTransaction
    void saves_and_loads_the_whole_aggregate() {
        Form form = Form.create("Favorite pajs", "Survey about pajs", Instant.parse("2026-01-01T10:00:00Z"));
        form.addQuestion(new Question(null, "Which paj do you like?", QuestionCategory.SINGLE_TEXT, List.of()));
        Form savedForm = forms.save(form);
        QuestionId questionId = savedForm.getQuestions().get(0).id();
        em.flush();
        em.clear();

        ReplySet replySet = ReplySet.create(questionId, List.of(new TextReply("Apple pie")));
        ReplySetId id = repository.save(replySet);
        em.flush();
        em.clear(); // force a real round trip to the database

        ReplySet loaded = repository.findById(id).orElseThrow();
        assertEquals(questionId, loaded.getQuestionId());
        assertEquals(List.of(new TextReply("Apple pie")), loaded.getReplies());
    }
}
