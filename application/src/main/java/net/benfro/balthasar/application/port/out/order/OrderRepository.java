package net.benfro.balthasar.application.port.out.order;

import net.benfro.balthasar.domain.model.Order;
import net.benfro.balthasar.domain.model.OrderId;

import java.util.Optional;

/**
 * Driven port. Works on whole aggregates; there are no partial updates.
 */
public interface OrderRepository {

    Optional<Order> findById(OrderId id);

    /**
     * Returns the id to use going forward: the database assigns one on first save
     * (see {@link Order#create}), and returns the existing one on update.
     */
    OrderId save(Order order);
}
