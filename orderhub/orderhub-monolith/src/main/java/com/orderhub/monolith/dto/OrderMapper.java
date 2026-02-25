package com.orderhub.monolith.dto;

import com.orderhub.monolith.domain.Order;
import com.orderhub.monolith.domain.OrderLine;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

public final class OrderMapper {
    private static final Currency DEFAULT_CURRENCY = Currency.getInstance("EUR");

    private OrderMapper() {
    }

    public static OrderDTO toDTO(Order order) {
        BigDecimal amount = order.getTotal() == null ? BigDecimal.ZERO : order.getTotal();

        List<OrderLineDTO> lines = order.getLines() == null ? List.of() :
                order.getLines().stream().map(OrderMapper::toDTO).toList();

        return new OrderDTO(
                order.getId(),
                order.getCustomerId(),
                lines,
                new Money(amount, DEFAULT_CURRENCY),
                order.getStatus(),
                order.getCreatedAt()
        );
    }

    private static OrderLineDTO toDTO(OrderLine line) {
        return new OrderLineDTO(
                line.getProductId(),
                line.getProductName(),
                line.getPrice(),
                line.getQuantity()
        );
    }
}
