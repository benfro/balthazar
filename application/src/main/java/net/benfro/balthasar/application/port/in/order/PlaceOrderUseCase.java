package net.benfro.balthasar.application.port.in.order;

import net.benfro.balthasar.domain.model.OrderId;

public interface PlaceOrderUseCase {

    OrderId placeOrder(PlaceOrderCommand command);
}
