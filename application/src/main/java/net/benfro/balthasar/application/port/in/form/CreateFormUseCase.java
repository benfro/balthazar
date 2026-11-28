package net.benfro.balthasar.application.port.in.form;

import net.benfro.balthasar.domain.model.FormId;

public interface CreateFormUseCase {

    FormId createForm(CreateFormCommand command);
}
