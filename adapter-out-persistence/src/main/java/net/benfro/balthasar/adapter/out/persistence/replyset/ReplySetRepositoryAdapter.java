package net.benfro.balthasar.adapter.out.persistence.replyset;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.port.out.replyset.ReplySetRepository;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;

import java.util.Optional;

/**
 * Implements the out-port. Joins the caller's transaction (the use case owns the boundary).
 */
@ApplicationScoped
@RequiredArgsConstructor
class ReplySetRepositoryAdapter implements ReplySetRepository {

    private final ReplySetJpaRepository jpa;
    private final ReplySetEntityMapper mapper;

    @Override
    public Optional<ReplySet> findById(ReplySetId id) {
        return jpa.findByIdOptional(id.value()).map(mapper::toDomain);
    }

    @Override
    public ReplySetId save(ReplySet replySet) {
        // merge = insert or update. Replies are replaced as a whole, matching aggregate semantics.
        // The generated id lands on the entity merge() returns, not the one passed in.
        ReplySetEntity merged = jpa.getEntityManager().merge(mapper.toEntity(replySet));
        return mapper.toReplySetId(merged.getId());
    }
}
