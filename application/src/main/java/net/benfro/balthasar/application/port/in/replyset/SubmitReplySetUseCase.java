package net.benfro.balthasar.application.port.in.replyset;

import net.benfro.balthasar.domain.model.ReplySetId;

public interface SubmitReplySetUseCase {

    ReplySetId submitReplySet(SubmitReplySetCommand command);
}
