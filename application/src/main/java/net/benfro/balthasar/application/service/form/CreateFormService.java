package net.benfro.balthasar.application.service.form;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.port.in.form.CreateFormCommand;
import net.benfro.balthasar.application.port.in.form.CreateFormUseCase;
import net.benfro.balthasar.application.port.out.form.FormRepository;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;

import java.time.Clock;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class CreateFormService implements CreateFormUseCase {

    private final FormRepository forms;
    private final Clock clock;

    @Override
    @Transactional
    public FormId createForm(CreateFormCommand command) {
        Form form = Form.create(command.title(), command.description(), clock.instant());
        return forms.save(form).getId();
    }
}
