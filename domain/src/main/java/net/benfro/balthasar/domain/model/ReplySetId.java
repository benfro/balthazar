package net.benfro.balthasar.domain.model;

import java.util.Objects;

public record ReplySetId(Long value) {

    public ReplySetId {
        Objects.requireNonNull(value, "value");
    }

    public static ReplySetId of(long value) {
        return new ReplySetId(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
