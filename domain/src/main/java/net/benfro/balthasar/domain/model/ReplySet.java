package net.benfro.balthasar.domain.model;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Aggregate root for the answer(s) given to one {@link Question}. References the question only
 * by {@link QuestionId} - it never loads or embeds the question definition itself.
 */
@Getter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ReplySet {

    @EqualsAndHashCode.Include
    private final ReplySetId id;
    private final QuestionId questionId;
    @Getter(AccessLevel.NONE)
    private final List<Reply> replies;

    /**
     * Rebuilds an existing aggregate, e.g. from the database. Creation rules are not re-run.
     * Exposed as {@code ReplySet.reconstitute()...build()}; MapStruct picks this builder up automatically.
     */
    @Builder(builderMethodName = "reconstitute")
    private ReplySet(ReplySetId id, QuestionId questionId, List<Reply> replies) {
        this.id = id;
        this.questionId = Objects.requireNonNull(questionId, "questionId");
        this.replies = new ArrayList<>(replies == null ? List.of() : replies);
    }

    /**
     * The id is assigned by the database on save (see {@code ReplySetRepository.save}), so a
     * freshly created reply set has none yet.
     */
    public static ReplySet create(QuestionId questionId, List<Reply> replies) {
        if (replies == null || replies.isEmpty()) {
            throw new DomainException("A reply set needs at least one reply");
        }
        return new ReplySet(null, questionId, replies);
    }

    public List<Reply> getReplies() {
        return List.copyOf(replies);
    }
}
