package net.benfro.balthasar.domain.model;

public record QuestionOption(QuestionOptionId id, String label) {

    public QuestionOption {
        if (label == null || label.isBlank()) {
            throw new DomainException("label is required");
        }
    }
}
