package net.benfro.balthasar.adapter.out.persistence.form;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Persistence model. Never leaves this module; the domain {@code QuestionOption} is mapped to and from it.
 * Has its own identity, unlike {@code OrderLineEmbeddable}, because a {@code Question}'s options are
 * referenced by id from the separate {@code ReplySet} aggregate.
 */
@Entity
@Table(name = "question_option")
@Getter
@Setter
@NoArgsConstructor
public class QuestionOptionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String label;
}
