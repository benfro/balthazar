package net.benfro.balthasar.application.port.in;

import net.benfro.balthasar.domain.model.Order;
import net.benfro.balthasar.domain.model.OrderId;

public interface GetOrderUseCase {

    /**
     * @throws net.benfro.balthasar.application.OrderNotFoundException if no order has the id
     */
    Order getOrder(OrderId id);
}
