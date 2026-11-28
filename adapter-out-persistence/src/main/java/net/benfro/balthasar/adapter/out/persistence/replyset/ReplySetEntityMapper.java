package net.benfro.balthasar.adapter.out.persistence.replyset;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import net.benfro.balthasar.domain.model.DomainException;
import net.benfro.balthasar.domain.model.OptionReply;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOptionId;
import net.benfro.balthasar.domain.model.Reply;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;
import net.benfro.balthasar.domain.model.TextReply;

/**
 * Domain <-> JPA mapping.
 * <ul>
 *   <li>toDomain builds the aggregate through Lombok's {@code ReplySet.reconstitute()} builder, which the
 *       lombok-mapstruct-binding makes visible to MapStruct.</li>
 *   <li>{@link Reply} is polymorphic and {@link ReplyEntity} is a flat single-table shape, so that
 *       conversion is mapped by hand rather than declaratively.</li>
 * </ul>
 */
@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
interface ReplySetEntityMapper {

    ReplySetEntity toEntity(ReplySet replySet);

    ReplySet toDomain(ReplySetEntity entity);

    default Long toLong(ReplySetId id) {
        return id == null ? null : id.value();
    }

    default ReplySetId toReplySetId(Long value) {
        return value == null ? null : new ReplySetId(value);
    }

    default Long toLong(QuestionId id) {
        return id == null ? null : id.value();
    }

    default QuestionId toQuestionId(Long value) {
        return value == null ? null : new QuestionId(value);
    }

    default ReplyEntity toEntity(Reply reply) {
        ReplyEntity entity = new ReplyEntity();
        switch (reply) {
            case TextReply t -> {
                entity.setType("TEXT");
                entity.setTextValue(t.value());
            }
            case OptionReply o -> {
                entity.setType("OPTION");
                entity.setOptionId(o.optionId().value());
            }
        }
        return entity;
    }

    default Reply toReply(ReplyEntity entity) {
        return switch (entity.getType()) {
            case "TEXT" -> new TextReply(entity.getTextValue());
            case "OPTION" -> new OptionReply(new QuestionOptionId(entity.getOptionId()));
            default -> throw new DomainException("Unknown reply type: " + entity.getType());
        };
    }
}
