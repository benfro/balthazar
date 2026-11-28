package net.benfro.balthasar.adapter.in.rest.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * Wire format. {@code category} is one of SINGLE_TEXT, MULTI_TEXT, ONE_OPTION, MULTI_OPTION.
 * {@code optionLabels} is required for the two option-based categories, and must be absent otherwise
 * - enforced by the domain, not here.
 */
public record AddQuestionRequest(
        @NotBlank String text,
        @NotNull String category,
        List<@NotBlank String> optionLabels) {
}
