package net.benfro.balthasar.adapter.out.persistence.replyset;

import org.junit.jupiter.api.Test;

import net.benfro.balthasar.domain.model.OptionReply;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOptionId;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;
import net.benfro.balthasar.domain.model.TextReply;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Mapper round trip without Quarkus or a database. The generated impl has a no-arg constructor.
 * Uses reconstitute() directly, since toEntity() on a brand new, unsaved ReplySet.create() has a
 * null id by design - the database assigns one on save.
 */
class ReplySetEntityMapperTest {

    private final ReplySetEntityMapper mapper = new ReplySetEntityMapperImpl();

    @Test
    void round_trip_preserves_a_text_reply() {
        ReplySet replySet = ReplySet.reconstitute()
                .id(new ReplySetId(42L))
                .questionId(new QuestionId(7L))
                .replies(List.of(new TextReply("Apple pie")))
                .build();

        ReplySetEntity entity = mapper.toEntity(replySet);
        assertEquals(42L, entity.getId());
        assertEquals(7L, entity.getQuestionId());
        assertEquals("TEXT", entity.getReplies().get(0).getType());
        assertEquals("Apple pie", entity.getReplies().get(0).getTextValue());

        ReplySet back = mapper.toDomain(entity);
        assertEquals(replySet, back);
        assertEquals(replySet.getReplies(), back.getReplies());
    }

    @Test
    void round_trip_preserves_multiple_option_replies() {
        ReplySet replySet = ReplySet.reconstitute()
                .id(new ReplySetId(42L))
                .questionId(new QuestionId(7L))
                .replies(List.of(new OptionReply(new QuestionOptionId(1L)), new OptionReply(new QuestionOptionId(2L))))
                .build();

        ReplySetEntity entity = mapper.toEntity(replySet);
        assertEquals(2, entity.getReplies().size());
        assertEquals("OPTION", entity.getReplies().get(0).getType());
        assertEquals(1L, entity.getReplies().get(0).getOptionId());

        ReplySet back = mapper.toDomain(entity);
        assertEquals(replySet.getReplies(), back.getReplies());
    }
}
