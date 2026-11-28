package net.benfro.balthasar.application.port.in.replyset;

import lombok.Builder;
import net.benfro.balthasar.domain.model.QuestionId;
import net.benfro.balthasar.domain.model.Reply;

import java.util.List;

@Builder
public record SubmitReplySetCommand(QuestionId questionId, List<Reply> replies) {

    public SubmitReplySetCommand {
        replies = replies == null ? List.of() : List.copyOf(replies);
    }
}
