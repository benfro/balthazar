package net.benfro.balthasar.application.service.replyset;

import org.junit.jupiter.api.Test;
import net.benfro.balthasar.application.ReplySetNotFoundException;
import net.benfro.balthasar.application.port.in.replyset.SubmitReplySetCommand;
import net.benfro.balthasar.domain.model.DomainException;
import net.benfro.balthasar.domain.model.OptionReply;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOptionId;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;
import net.benfro.balthasar.domain.model.TextReply;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Plain JUnit, no Quarkus: wire the services by hand with fakes.
 */
class ReplySetServicesTest {

    private static final QuestionId QUESTION_ID = QuestionId.of(1L);

    private final InMemoryReplySetRepository repository = new InMemoryReplySetRepository();

    private final SubmitReplySetService submitReplySet = new SubmitReplySetService(repository);
    private final GetReplySetService getReplySet = new GetReplySetService(repository);

    @Test
    void submits_and_stores_a_text_reply() {
        ReplySetId id = submitReplySet.submitReplySet(SubmitReplySetCommand.builder()
                .questionId(QUESTION_ID)
                .replies(List.of(new TextReply("Apple pie")))
                .build());

        ReplySet stored = getReplySet.getReplySet(id);
        assertEquals(QUESTION_ID, stored.getQuestionId());
        assertEquals(List.of(new TextReply("Apple pie")), stored.getReplies());
    }

    @Test
    void submits_multiple_option_replies() {
        ReplySetId id = submitReplySet.submitReplySet(SubmitReplySetCommand.builder()
                .questionId(QUESTION_ID)
                .replies(List.of(new OptionReply(QuestionOptionId.of(1L)), new OptionReply(QuestionOptionId.of(2L))))
                .build());

        assertEquals(2, getReplySet.getReplySet(id).getReplies().size());
    }

    @Test
    void rejects_a_reply_set_without_replies_and_stores_nothing() {
        assertThrows(DomainException.class, () -> submitReplySet.submitReplySet(
                SubmitReplySetCommand.builder().questionId(QUESTION_ID).replies(List.of()).build()));
        assertEquals(0, repository.size());
    }

    @Test
    void unknown_reply_set_is_reported() {
        assertThrows(ReplySetNotFoundException.class, () -> getReplySet.getReplySet(ReplySetId.of(999L)));
    }
}
