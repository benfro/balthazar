package net.benfro.balthasar.adapter.out.persistence.replyset;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Persistence model for one {@code Reply}. Never leaves this module. Flat single-table shape for the
 * domain's two {@code Reply} variants: {@code type} discriminates ("TEXT"/"OPTION"), and exactly one of
 * {@code textValue}/{@code optionId} is populated accordingly - mapped by hand in {@link ReplySetEntityMapper}.
 */
@Entity
@Table(name = "reply")
@Getter
@Setter
@NoArgsConstructor
public class ReplyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type;

    @Column(name = "text_value")
    private String textValue;

    @Column(name = "option_id")
    private Long optionId;
}
