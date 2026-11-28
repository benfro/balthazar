package net.benfro.balthasar.domain.model;

import java.util.Objects;

public record QuestionId(Long value) {

    public QuestionId {
        Objects.requireNonNull(value, "value");
    }

    public static QuestionId of(long value) {
        return new QuestionId(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
