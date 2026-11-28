package net.benfro.balthasar.application;

import net.benfro.balthasar.domain.model.OrderId;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(OrderId id) {
        super("Order not found: " + id);
    }
}
