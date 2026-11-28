package net.benfro.balthasar.application;

import net.benfro.balthasar.domain.model.FormId;

public class FormNotFoundException extends RuntimeException {

    public FormNotFoundException(FormId id) {
        super("Form not found: " + id);
    }
}
