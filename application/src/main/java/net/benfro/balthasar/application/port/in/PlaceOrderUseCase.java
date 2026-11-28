package net.benfro.balthasar.application.port.in;

import net.benfro.balthasar.domain.model.OrderId;

public interface PlaceOrderUseCase {

    OrderId placeOrder(PlaceOrderCommand command);
}
