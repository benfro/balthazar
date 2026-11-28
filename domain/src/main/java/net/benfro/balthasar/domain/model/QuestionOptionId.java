package net.benfro.balthasar.domain.model;

import java.util.Objects;

public record QuestionOptionId(Long value) {

    public QuestionOptionId {
        Objects.requireNonNull(value, "value");
    }

    public static QuestionOptionId of(long value) {
        return new QuestionOptionId(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
