package net.benfro.balthasar.application.port.out.form;

import net.benfro.balthasar.domain.model.Form;
import net.benfro.balthasar.domain.model.FormId;

import java.util.Optional;

/**
 * Driven port. Works on whole aggregates; there are no partial updates. Returns the saved
 * aggregate (not just its id) because saving can assign ids to newly added questions/options too.
 */
public interface FormRepository {

    Optional<Form> findById(FormId id);

    Form save(Form form);
}
