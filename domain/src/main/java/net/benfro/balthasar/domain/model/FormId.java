package net.benfro.balthasar.domain.model;

import java.util.Objects;

public record FormId(Long value) {

    public FormId {
        Objects.requireNonNull(value, "value");
    }

    public static FormId of(long value) {
        return new FormId(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
