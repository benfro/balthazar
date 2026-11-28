package net.benfro.balthasar.application.port.out.replyset;

import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;

import java.util.Optional;

/**
 * Driven port. Works on whole aggregates; there are no partial updates.
 */
public interface ReplySetRepository {

    Optional<ReplySet> findById(ReplySetId id);

    /**
     * Returns the id to use going forward: the database assigns one on first save
     * (see {@link ReplySet#create}).
     */
    ReplySetId save(ReplySet replySet);
}
