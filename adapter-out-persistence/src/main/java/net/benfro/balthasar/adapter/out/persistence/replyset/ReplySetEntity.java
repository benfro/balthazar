package net.benfro.balthasar.adapter.out.persistence.replyset;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Persistence model. Never leaves this module; the domain {@code ReplySet} is mapped to and from it.
 * {@code questionId} is a plain column, not a JPA relationship: this aggregate must never load the
 * {@code Question} entity, which belongs to the separate {@code Form} aggregate.
 */
@Entity
@Table(name = "reply_set")
@Getter
@Setter
@NoArgsConstructor
public class ReplySetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "question_id", nullable = false)
    private Long questionId;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "reply_set_id", nullable = false)
    @OrderColumn(name = "reply_no")
    private List<ReplyEntity> replies = new ArrayList<>();
}
