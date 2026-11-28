package net.benfro.balthasar.application.service.form;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.FormNotFoundException;
import net.benfro.balthasar.application.port.in.form.GetFormUseCase;
import net.benfro.balthasar.application.port.out.form.FormRepository;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class GetFormService implements GetFormUseCase {

    private final FormRepository forms;

    @Override
    @Transactional
    public Form getForm(FormId id) {
        return forms.findById(id).orElseThrow(() -> new FormNotFoundException(id));
    }
}
