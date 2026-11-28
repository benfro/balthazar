package net.benfro.balthasar.application.service.replyset;

import net.benfro.balthasar.application.port.out.replyset.ReplySetRepository;
import net.benfro.balthasar.domain.model.ReplySet;
import net.benfro.balthasar.domain.model.ReplySetId;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Hand-written fake for the driven port. Mimics a database identity column: assigns the next id
 * on first save.
 */
class InMemoryReplySetRepository implements ReplySetRepository {

    private final Map<ReplySetId, ReplySet> store = new HashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Optional<ReplySet> findById(ReplySetId id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public ReplySetId save(ReplySet replySet) {
        ReplySetId id = replySet.getId() != null ? replySet.getId() : ReplySetId.of(sequence.incrementAndGet());
        ReplySet toStore = replySet.getId() != null ? replySet : ReplySet.reconstitute()
                .id(id)
                .questionId(replySet.getQuestionId())
                .replies(replySet.getReplies())
                .build();
        store.put(id, toStore);
        return id;
    }

    int size() {
        return store.size();
    }
}
