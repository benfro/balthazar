package net.benfro.balthasar.application.service.order;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.OrderNotFoundException;
import net.benfro.balthasar.application.port.in.order.CancelOrderUseCase;
import net.benfro.balthasar.application.port.out.order.OrderRepository;
import net.benfro.balthasar.domain.model.Order;
import net.benfro.balthasar.domain.model.OrderId;

@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class CancelOrderService implements CancelOrderUseCase {

    private final OrderRepository orders;

    @Override
    @Transactional
    public void cancelOrder(OrderId id) {
        Order order = orders.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
        order.cancel();
        orders.save(order);
    }
}
