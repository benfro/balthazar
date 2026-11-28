package net.benfro.balthasar.adapter.in.rest.replyset;

import java.util.List;

public record ReplySetResponse(Long id, Long questionId, List<ReplyResponse> replies) {

    public record ReplyResponse(String text, Long optionId) {
    }
}
