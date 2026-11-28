package net.benfro.balthasar.application.port.in.form;

import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;

public interface GetFormUseCase {

    /**
     * @throws net.benfro.balthasar.application.FormNotFoundException if no form has the id
     */
    Form getForm(FormId id);
}
