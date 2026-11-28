package net.benfro.balthasar.application.service.replyset;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.port.in.replyset.SubmitReplySetCommand;
import net.benfro.balthasar.application.port.in.replyset.SubmitReplySetUseCase;
import net.benfro.balthasar.application.port.out.replyset.ReplySetRepository;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class SubmitReplySetService implements SubmitReplySetUseCase {

    private final ReplySetRepository replySets;

    @Override
    @Transactional
    public ReplySetId submitReplySet(SubmitReplySetCommand command) {
        ReplySet replySet = ReplySet.create(command.questionId(), command.replies());
        return replySets.save(replySet);
    }
}
