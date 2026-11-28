package net.benfro.balthasar.application.service.replyset;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.ReplySetNotFoundException;
import net.benfro.balthasar.application.port.in.replyset.GetReplySetUseCase;
import net.benfro.balthasar.application.port.out.replyset.ReplySetRepository;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class GetReplySetService implements GetReplySetUseCase {

    private final ReplySetRepository replySets;

    @Override
    @Transactional
    public ReplySet getReplySet(ReplySetId id) {
        return replySets.findById(id).orElseThrow(() -> new ReplySetNotFoundException(id));
    }
}
