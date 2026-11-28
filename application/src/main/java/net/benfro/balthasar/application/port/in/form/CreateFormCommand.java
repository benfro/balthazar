package net.benfro.balthasar.application.port.in.form;

import lombok.Builder;

@Builder
public record CreateFormCommand(String title, String description) {
}
