package net.benfro.balthasar.application.service.order;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.OrderNotFoundException;
import net.benfro.balthasar.application.port.in.order.GetOrderUseCase;
import net.benfro.balthasar.application.port.out.order.OrderRepository;
import net.benfro.balthasar.domain.model.Order;
import net.benfro.balthasar.domain.model.OrderId;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class GetOrderService implements GetOrderUseCase {

    private final OrderRepository orders;

    @Override
    @Transactional
    public Order getOrder(OrderId id) {
        return orders.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
    }
}
