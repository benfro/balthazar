package net.benfro.balthasar.adapter.in.rest.form;

import jakarta.validation.constraints.NotBlank;

/**
 * Wire format. Syntactic validation happens here; business rules stay in the domain.
 */
public record CreateFormRequest(@NotBlank String title, String description) {
}
