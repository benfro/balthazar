package net.benfro.balthasar.adapter.out.persistence.order;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.port.out.order.OrderRepository;
import net.benfro.balthasar.domain.model.Order;
import net.benfro.balthasar.domain.model.OrderId;

import java.util.Optional;

/**
 * Implements the out-port. Joins the caller's transaction (the use case owns the boundary).
 */
@ApplicationScoped
@RequiredArgsConstructor
class OrderRepositoryAdapter implements OrderRepository {

    private final OrderJpaRepository jpa;
    private final OrderEntityMapper mapper;

    @Override
    public Optional<Order> findById(OrderId id) {
        return jpa.findByIdOptional(id.value()).map(mapper::toDomain);
    }

    @Override
    public OrderId save(Order order) {
        // merge = insert or update. Lines are replaced as a whole, matching aggregate semantics.
        // The generated id lands on the entity merge() returns, not the one passed in.
        OrderEntity merged = jpa.getEntityManager().merge(mapper.toEntity(order));
        return mapper.toOrderId(merged.getId());
    }
}
