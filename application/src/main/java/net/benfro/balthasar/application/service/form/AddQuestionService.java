package net.benfro.balthasar.application.service.form;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.FormNotFoundException;
import net.benfro.balthasar.application.port.in.form.AddQuestionCommand;
import net.benfro.balthasar.application.port.in.form.AddQuestionUseCase;
import net.benfro.balthasar.application.port.out.form.FormRepository;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.Question;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOption;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class AddQuestionService implements AddQuestionUseCase {

    private final FormRepository forms;

    @Override
    @Transactional
    public QuestionId addQuestion(FormId formId, AddQuestionCommand command) {
        Form form = forms.findById(formId).orElseThrow(() -> new FormNotFoundException(formId));
        form.addQuestion(new Question(null, command.text(), command.category(),
                command.optionLabels().stream().map(label -> new QuestionOption(null, label)).toList()));
        Form saved = forms.save(form);
        return saved.getQuestions().get(saved.getQuestions().size() - 1).id();
    }
}
