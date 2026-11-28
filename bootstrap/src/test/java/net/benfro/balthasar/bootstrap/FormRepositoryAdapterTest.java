package net.benfro.balthasar.bootstrap;

import io.quarkus.test.TestTransaction;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import net.benfro.balthasar.application.port.out.form.FormRepository;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.Question;
import net.benfro.balthasar.domain.model.QuestionCategory;
import net.benfro.balthasar.domain.model.QuestionOption;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests the persistence adapter against a real PostgreSQL (Dev Services) through the port interface.
 */
@QuarkusTest
class FormRepositoryAdapterTest {

    @Inject
    FormRepository repository;

    @Inject
    EntityManager em;

    @Test
    @TestTransaction
    void saves_and_loads_the_whole_aggregate() {
        Form form = Form.create("Favorite pajs", "Survey about pajs", Instant.parse("2026-01-01T10:00:00Z"));
        form.addQuestion(new Question(null, "Which paj do you like?", QuestionCategory.SINGLE_TEXT, List.of()));
        form.addQuestion(new Question(null, "Which pajs are your favorite? Select max three",
                QuestionCategory.MULTI_OPTION,
                List.of(new QuestionOption(null, "Apple"), new QuestionOption(null, "Cherry"),
                        new QuestionOption(null, "Pumpkin"))));

        Form saved = repository.save(form);
        em.flush();
        em.clear(); // force a real round trip to the database

        Form loaded = repository.findById(saved.getId()).orElseThrow();
        assertEquals(2, loaded.getQuestions().size());
        assertEquals(QuestionCategory.MULTI_OPTION, loaded.getQuestions().get(1).category());
        assertEquals(3, loaded.getQuestions().get(1).options().size());
        assertNotNull(loaded.getQuestions().get(1).options().get(0).id());
    }

    @Test
    @TestTransaction
    void adds_a_question_to_an_existing_form() {
        Form form = Form.create("Favorite pajs", "Survey about pajs", Instant.parse("2026-01-01T10:00:00Z"));
        Form saved = repository.save(form);
        em.flush();
        em.clear();

        Form loaded = repository.findById(saved.getId()).orElseThrow();
        loaded.addQuestion(new Question(null, "Which paj do you like?", QuestionCategory.SINGLE_TEXT, List.of()));
        repository.save(loaded);
        em.flush();
        em.clear();

        assertEquals(1, repository.findById(saved.getId()).orElseThrow().getQuestions().size());
    }
}
