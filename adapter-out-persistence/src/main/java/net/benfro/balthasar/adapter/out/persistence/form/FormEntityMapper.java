package net.benfro.balthasar.adapter.out.persistence.form;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOptionId;

/**
 * Domain <-> JPA mapping.
 * <ul>
 *   <li>toDomain builds the aggregate through Lombok's {@code Form.reconstitute()} builder, which the
 *       lombok-mapstruct-binding makes visible to MapStruct.</li>
 *   <li>Question and QuestionOption are records, so MapStruct uses their canonical constructors.</li>
 *   <li>Enum to String and back for category is handled automatically.</li>
 * </ul>
 */
@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
interface FormEntityMapper {

    FormEntity toEntity(Form form);

    Form toDomain(FormEntity entity);

    default Long toLong(FormId id) {
        return id == null ? null : id.value();
    }

    default FormId toFormId(Long value) {
        return value == null ? null : new FormId(value);
    }

    default Long toLong(QuestionId id) {
        return id == null ? null : id.value();
    }

    default QuestionId toQuestionId(Long value) {
        return value == null ? null : new QuestionId(value);
    }

    default Long toLong(QuestionOptionId id) {
        return id == null ? null : id.value();
    }

    default QuestionOptionId toQuestionOptionId(Long value) {
        return value == null ? null : new QuestionOptionId(value);
    }
}
