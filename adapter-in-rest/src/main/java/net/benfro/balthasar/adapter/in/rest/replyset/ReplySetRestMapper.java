package net.benfro.balthasar.adapter.in.rest.replyset;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import net.benfro.balthasar.application.port.in.replyset.SubmitReplySetCommand;
import net.benfro.balthasar.domain.model.DomainException;
import net.benfro.balthasar.domain.model.OptionReply;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOptionId;
import net.benfro.balthasar.domain.model.Reply;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;
import net.benfro.balthasar.domain.model.TextReply;

/**
 * DTO <-> command/domain mapping. The generated implementation is an @ApplicationScoped bean.
 * {@link Reply} is polymorphic, so its two variants are mapped by hand rather than declaratively.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
interface ReplySetRestMapper {

    SubmitReplySetCommand toCommand(SubmitReplySetRequest request);

    ReplySetResponse toResponse(ReplySet replySet);

    default QuestionId toQuestionId(Long value) {
        return value == null ? null : new QuestionId(value);
    }

    default Long toLong(QuestionId id) {
        return id == null ? null : id.value();
    }

    default Long toLong(ReplySetId id) {
        return id == null ? null : id.value();
    }

    default Reply toReply(SubmitReplySetRequest.ReplyItemRequest item) {
        if (item.text() != null) {
            return new TextReply(item.text());
        }
        if (item.optionId() != null) {
            return new OptionReply(new QuestionOptionId(item.optionId()));
        }
        throw new DomainException("Each reply needs either text or optionId");
    }

    default ReplySetResponse.ReplyResponse toReplyResponse(Reply reply) {
        return switch (reply) {
            case TextReply t -> new ReplySetResponse.ReplyResponse(t.value(), null);
            case OptionReply o -> new ReplySetResponse.ReplyResponse(null, o.optionId().value());
        };
    }
}
