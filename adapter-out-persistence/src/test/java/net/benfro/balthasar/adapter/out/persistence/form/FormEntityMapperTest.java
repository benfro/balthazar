package net.benfro.balthasar.adapter.out.persistence.form;

import org.junit.jupiter.api.Test;

import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;
import net.benfro.balthasar.domain.model.Question;
import net.benfro.balthasar.domain.model.QuestionCategory;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.QuestionOption;
import net.benfro.balthasar.domain.model.QuestionOptionId;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Mapper round trip without Quarkus or a database. The generated impl has a no-arg constructor.
 * Uses reconstitute() directly, since toEntity() on a brand new, unsaved Form.create() has a null
 * id by design - the database assigns one on save.
 */
class FormEntityMapperTest {

    private final FormEntityMapper mapper = new FormEntityMapperImpl();

    @Test
    void round_trip_preserves_the_aggregate() {
        Question question = new Question(new QuestionId(7L), "Which pajs are your favorite?",
                QuestionCategory.MULTI_OPTION,
                List.of(new QuestionOption(new QuestionOptionId(1L), "Apple"),
                        new QuestionOption(new QuestionOptionId(2L), "Cherry")));
        Form form = Form.reconstitute()
                .id(new FormId(42L))
                .title("Favorite pajs")
                .description("Survey about pajs")
                .questions(List.of(question))
                .createdAt(Instant.parse("2026-01-01T10:00:00Z"))
                .build();

        FormEntity entity = mapper.toEntity(form);
        assertEquals(42L, entity.getId());
        assertEquals("MULTI_OPTION", entity.getQuestions().get(0).getCategory());
        assertEquals("Apple", entity.getQuestions().get(0).getOptions().get(0).getLabel());

        Form back = mapper.toDomain(entity);
        assertEquals(form, back);
        assertEquals(form.getQuestions(), back.getQuestions());
        assertEquals(form.getCreatedAt(), back.getCreatedAt());
    }
}
