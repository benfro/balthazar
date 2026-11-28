package net.benfro.balthasar.domain.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReplySetTest {

    private static final QuestionId QUESTION_ID = QuestionId.of(1L);

    @Test
    void reply_set_holds_its_replies() {
        TextReply reply = new TextReply("Apple pie");

        ReplySet replySet = ReplySet.create(QUESTION_ID, List.of(reply));

        assertEquals(QUESTION_ID, replySet.getQuestionId());
        assertEquals(List.of(reply), replySet.getReplies());
    }

    @Test
    void reply_set_can_hold_multiple_option_replies() {
        OptionReply first = new OptionReply(QuestionOptionId.of(1L));
        OptionReply second = new OptionReply(QuestionOptionId.of(2L));

        ReplySet replySet = ReplySet.create(QUESTION_ID, List.of(first, second));

        assertEquals(List.of(first, second), replySet.getReplies());
    }

    @Test
    void reply_set_needs_at_least_one_reply() {
        assertThrows(DomainException.class, () -> ReplySet.create(QUESTION_ID, List.of()));
    }

    @Test
    void blank_text_reply_is_rejected() {
        assertThrows(DomainException.class, () -> new TextReply(" "));
    }

    @Test
    void replies_are_not_modifiable_from_outside() {
        ReplySet replySet = ReplySet.create(QUESTION_ID, List.of(new TextReply("Apple pie")));

        assertThrows(UnsupportedOperationException.class,
                () -> replySet.getReplies().add(new TextReply("Cherry pie")));
    }
}
