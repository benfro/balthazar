package net.benfro.balthasar.application.service.form;

import org.junit.jupiter.api.Test;
import net.benfro.balthasar.application.FormNotFoundException;
import net.benfro.balthasar.application.port.in.form.AddQuestionCommand;
import net.benfro.balthasar.application.port.in.form.CreateFormCommand;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.QuestionCategory;
import net.benfro.balthasar.domain.model.QuestionId;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Plain JUnit, no Quarkus: wire the services by hand with fakes.
 */
class FormServicesTest {

    private static final Instant NOW = Instant.parse("2026-01-01T10:00:00Z");

    private final InMemoryFormRepository repository = new InMemoryFormRepository();
    private final Clock clock = Clock.fixed(NOW, ZoneOffset.UTC);

    private final CreateFormService createForm = new CreateFormService(repository, clock);
    private final AddQuestionService addQuestion = new AddQuestionService(repository);
    private final GetFormService getForm = new GetFormService(repository);

    @Test
    void creates_and_stores_a_form() {
        FormId id = createForm.createForm(new CreateFormCommand("Favorite pajs", "Survey"));

        Form stored = getForm.getForm(id);
        assertEquals("Favorite pajs", stored.getTitle());
        assertEquals(NOW, stored.getCreatedAt());
    }

    @Test
    void adds_a_text_question_to_a_form() {
        FormId formId = createForm.createForm(new CreateFormCommand("Favorite pajs", "Survey"));

        QuestionId questionId = addQuestion.addQuestion(formId,
                AddQuestionCommand.builder().text("Which paj?").category(QuestionCategory.SINGLE_TEXT).build());

        Form stored = getForm.getForm(formId);
        assertEquals(1, stored.getQuestions().size());
        assertEquals(questionId, stored.getQuestions().get(0).id());
    }

    @Test
    void adds_a_multi_option_question_with_assigned_option_ids() {
        FormId formId = createForm.createForm(new CreateFormCommand("Favorite pajs", "Survey"));

        addQuestion.addQuestion(formId, AddQuestionCommand.builder()
                .text("Which pajs are your favorite? Select max three")
                .category(QuestionCategory.MULTI_OPTION)
                .optionLabels(List.of("Apple", "Cherry", "Pumpkin"))
                .build());

        Form stored = getForm.getForm(formId);
        assertEquals(3, stored.getQuestions().get(0).options().size());
        stored.getQuestions().get(0).options().forEach(option -> assertNotNull(option.id()));
    }

    @Test
    void unknown_form_is_reported() {
        assertThrows(FormNotFoundException.class, () -> getForm.getForm(FormId.of(999L)));
    }
}
