package net.benfro.balthasar.domain.model;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Aggregate root for the design of a form. Holds its questions; never holds any collected
 * answers - those live in the separate {@link ReplySet} aggregate, referenced by {@link QuestionId}.
 */
@Getter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Form {

    @EqualsAndHashCode.Include
    private final FormId id;
    private final String title;
    private final String description;
    private final Instant createdAt;
    @Getter(AccessLevel.NONE)
    private final List<Question> questions;

    /**
     * Rebuilds an existing aggregate, e.g. from the database. Creation rules are not re-run.
     * Exposed as {@code Form.reconstitute()...build()}; MapStruct picks this builder up automatically.
     */
    @Builder(builderMethodName = "reconstitute")
    private Form(FormId id, String title, String description, List<Question> questions, Instant createdAt) {
        this.id = id;
        this.title = Objects.requireNonNull(title, "title");
        this.description = description == null ? "" : description;
        this.questions = new ArrayList<>(questions == null ? List.of() : questions);
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
    }

    /**
     * The id is assigned by the database on save (see {@code FormRepository.save}), so a freshly
     * created form has none yet.
     */
    public static Form create(String title, String description, Instant now) {
        if (title == null || title.isBlank()) {
            throw new DomainException("title is required");
        }
        return new Form(null, title, description, List.of(), now);
    }

    public void addQuestion(Question question) {
        questions.add(Objects.requireNonNull(question, "question"));
    }

    public List<Question> getQuestions() {
        return List.copyOf(questions);
    }
}
