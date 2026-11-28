package net.benfro.balthasar.adapter.in.rest.form;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import net.benfro.balthasar.application.port.in.form.AddQuestionCommand;
import net.benfro.balthasar.application.port.in.form.CreateFormCommand;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOptionId;

/**
 * DTO <-> command/domain mapping. The generated implementation is an @ApplicationScoped bean.
 * Nested types (Question -> QuestionResponse, QuestionOption -> QuestionOptionResponse) are mapped implicitly.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
interface FormRestMapper {

    CreateFormCommand toCommand(CreateFormRequest request);

    AddQuestionCommand toCommand(AddQuestionRequest request);

    FormResponse toResponse(Form form);

    default Long toLong(FormId id) {
        return id == null ? null : id.value();
    }

    default Long toLong(QuestionId id) {
        return id == null ? null : id.value();
    }

    default Long toLong(QuestionOptionId id) {
        return id == null ? null : id.value();
    }
}
