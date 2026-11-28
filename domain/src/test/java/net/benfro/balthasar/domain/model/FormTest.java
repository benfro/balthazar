package net.benfro.balthasar.domain.model;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FormTest {

    private static final Instant NOW = Instant.parse("2026-01-01T10:00:00Z");

    @Test
    void questions_can_be_added_to_a_form() {
        Form form = Form.create("Favorite pajs", "Survey about pajs", NOW);
        Question question = new Question(null, "Which paj do you like?", QuestionCategory.SINGLE_TEXT, List.of());

        form.addQuestion(question);

        assertEquals(1, form.getQuestions().size());
        assertEquals(question, form.getQuestions().get(0));
    }

    @Test
    void blank_title_is_rejected() {
        assertThrows(DomainException.class, () -> Form.create(" ", "desc", NOW));
    }

    @Test
    void option_based_question_requires_options() {
        assertThrows(DomainException.class,
                () -> new Question(null, "Pick one", QuestionCategory.ONE_OPTION, List.of()));
    }

    @Test
    void text_question_must_not_have_options() {
        QuestionOption option = new QuestionOption(null, "Apple");
        assertThrows(DomainException.class,
                () -> new Question(null, "Describe", QuestionCategory.SINGLE_TEXT, List.of(option)));
    }

    @Test
    void questions_are_not_modifiable_from_outside() {
        Form form = Form.create("Favorite pajs", "desc", NOW);
        Question question = new Question(null, "Which paj?", QuestionCategory.SINGLE_TEXT, List.of());

        assertThrows(UnsupportedOperationException.class, () -> form.getQuestions().add(question));
    }
}
