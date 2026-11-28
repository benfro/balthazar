package net.benfro.balthasar.domain.model;

import java.util.Objects;

public record OptionReply(QuestionOptionId optionId) implements Reply {

    public OptionReply {
        Objects.requireNonNull(optionId, "optionId");
    }
}
