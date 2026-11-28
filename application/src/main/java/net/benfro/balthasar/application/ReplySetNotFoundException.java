package net.benfro.balthasar.application;

import net.benfro.balthasar.domain.model.ReplySetId;

public class ReplySetNotFoundException extends RuntimeException {

    public ReplySetNotFoundException(ReplySetId id) {
        super("Reply set not found: " + id);
    }
}
