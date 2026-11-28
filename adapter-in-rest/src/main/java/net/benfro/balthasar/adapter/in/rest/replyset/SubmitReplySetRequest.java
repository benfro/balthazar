package net.benfro.balthasar.adapter.in.rest.replyset;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * Wire format. Each reply item carries exactly one of {@code text} or {@code optionId};
 * which one is valid is enforced by the domain, not here.
 */
public record SubmitReplySetRequest(
        @NotNull Long questionId,
        @NotEmpty List<@Valid @NotNull ReplyItemRequest> replies) {

    public record ReplyItemRequest(String text, Long optionId) {
    }
}
