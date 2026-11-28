package net.benfro.balthasar.application.service.form;

import net.benfro.balthasar.application.port.out.form.FormRepository;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.Question;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOption;
import net.benfro.balthasar.domain.model.QuestionOptionId;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Hand-written fake for the driven port. Mimics database identity columns: assigns the next id
 * on first save, for the form itself and for any newly added question/option.
 */
class InMemoryFormRepository implements FormRepository {

    private final Map<FormId, Form> store = new HashMap<>();
    private final AtomicLong formSequence = new AtomicLong();
    private final AtomicLong questionSequence = new AtomicLong();
    private final AtomicLong optionSequence = new AtomicLong();

    @Override
    public Optional<Form> findById(FormId id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Form save(Form form) {
        FormId id = form.getId() != null ? form.getId() : FormId.of(formSequence.incrementAndGet());
        Form toStore = Form.reconstitute()
                .id(id)
                .title(form.getTitle())
                .description(form.getDescription())
                .questions(form.getQuestions().stream().map(this::withIds).toList())
                .createdAt(form.getCreatedAt())
                .build();
        store.put(id, toStore);
        return toStore;
    }

    private Question withIds(Question question) {
        if (question.id() != null) {
            return question;
        }
        QuestionId id = QuestionId.of(questionSequence.incrementAndGet());
        return new Question(id, question.text(), question.category(),
                question.options().stream().map(this::withId).toList());
    }

    private QuestionOption withId(QuestionOption option) {
        if (option.id() != null) {
            return option;
        }
        return new QuestionOption(QuestionOptionId.of(optionSequence.incrementAndGet()), option.label());
    }

    int size() {
        return store.size();
    }
}
