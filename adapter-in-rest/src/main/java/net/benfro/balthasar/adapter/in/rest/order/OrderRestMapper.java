package net.benfro.balthasar.adapter.in.rest.order;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import net.benfro.balthasar.application.port.in.order.PlaceOrderCommand;
import net.benfro.balthasar.domain.model.Money;
import net.benfro.balthasar.domain.model.Order;
import net.benfro.balthasar.domain.model.OrderId;

import java.math.BigDecimal;

/**
 * DTO <-> command/domain mapping. The generated implementation is an @ApplicationScoped bean.
 * Nested types (LineRequest -> Line, OrderLine -> LineResponse) are mapped implicitly.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
interface OrderRestMapper {

    PlaceOrderCommand toCommand(PlaceOrderRequest request);

    OrderResponse toResponse(Order order);

    default Money toMoney(BigDecimal amount) {
        return amount == null ? null : new Money(amount);
    }

    default BigDecimal toAmount(Money money) {
        return money == null ? null : money.amount();
    }

    default Long toLong(OrderId id) {
        return id == null ? null : id.value();
    }
}
