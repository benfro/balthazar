package net.benfro.balthasar.application.service.order;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.benfro.balthasar.application.port.in.order.PlaceOrderCommand;
import net.benfro.balthasar.application.port.in.order.PlaceOrderUseCase;
import net.benfro.balthasar.application.port.out.order.OrderRepository;
import net.benfro.balthasar.domain.model.Order;
import net.benfro.balthasar.domain.model.OrderId;
import net.benfro.balthasar.domain.model.OrderLine;

import java.time.Clock;

/**
 * Package-private: callers depend on the port, never on the implementation.
 * The use case owns the transaction boundary.
 */
@ApplicationScoped
@RequiredArgsConstructor(onConstructor_ = @Inject)
class PlaceOrderService implements PlaceOrderUseCase {

    private final OrderRepository orders;
    private final Clock clock;

    @Override
    @Transactional
    public OrderId placeOrder(PlaceOrderCommand command) {
        Order order = Order.create(command.customerId(), clock.instant());
        command.lines().forEach(line ->
                order.addLine(new OrderLine(line.productId(), line.quantity(), line.unitPrice())));
        order.place();
        return orders.save(order);
    }
}
