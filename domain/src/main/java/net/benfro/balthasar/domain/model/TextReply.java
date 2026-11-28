package net.benfro.balthasar.domain.model;

public record TextReply(String value) implements Reply {

    public TextReply {
        if (value == null || value.isBlank()) {
            throw new DomainException("value is required");
        }
    }
}
