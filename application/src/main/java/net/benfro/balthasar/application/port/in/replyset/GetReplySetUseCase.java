package net.benfro.balthasar.application.port.in.replyset;

import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;

public interface GetReplySetUseCase {

    /**
     * @throws net.benfro.balthasar.application.ReplySetNotFoundException if no reply set has the id
     */
    ReplySet getReplySet(ReplySetId id);
}
