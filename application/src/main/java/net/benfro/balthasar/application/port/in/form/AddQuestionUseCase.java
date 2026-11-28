package net.benfro.balthasar.application.port.in.form;

import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.QuestionId;

public interface AddQuestionUseCase {

    /**
     * @throws net.benfro.balthasar.application.FormNotFoundException if no form has the id
     */
    QuestionId addQuestion(FormId formId, AddQuestionCommand command);
}
