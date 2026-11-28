package net.benfro.balthasar.adapter.out.persistence.form;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.port.out.form.FormRepository;
import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;

import java.util.Optional;

/**
 * Implements the out-port. Joins the caller's transaction (the use case owns the boundary).
 */
@ApplicationScoped
@RequiredArgsConstructor
class FormRepositoryAdapter implements FormRepository {

    private final FormJpaRepository jpa;
    private final FormEntityMapper mapper;

    @Override
    public Optional<Form> findById(FormId id) {
        return jpa.findByIdOptional(id.value()).map(mapper::toDomain);
    }

    @Override
    public Form save(Form form) {
        // merge = insert or update. Questions/options are replaced as a whole, matching aggregate semantics.
        // The generated ids land on the entity merge() returns, not the ones passed in.
        FormEntity merged = jpa.getEntityManager().merge(mapper.toEntity(form));
        return mapper.toDomain(merged);
    }
}
