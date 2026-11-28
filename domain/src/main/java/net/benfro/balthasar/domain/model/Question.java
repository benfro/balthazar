package net.benfro.balthasar.domain.model;

import java.util.List;

public record Question(QuestionId id, String text, QuestionCategory category, List<QuestionOption> options) {

    public Question {
        if (text == null || text.isBlank()) {
            throw new DomainException("text is required");
        }
        if (category == null) {
            throw new DomainException("category is required");
        }
        options = List.copyOf(options == null ? List.of() : options);
        boolean isOptionBased = category == QuestionCategory.ONE_OPTION || category == QuestionCategory.MULTI_OPTION;
        if (isOptionBased && options.isEmpty()) {
            throw new DomainException(category + " questions require at least one option");
        }
        if (!isOptionBased && !options.isEmpty()) {
            throw new DomainException(category + " questions must not have options");
        }
    }
}
