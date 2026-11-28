package net.benfro.balthasar.application.port.in;

import net.benfro.balthasar.domain.model.OrderId;

public interface CancelOrderUseCase {

    void cancelOrder(OrderId id);
}
