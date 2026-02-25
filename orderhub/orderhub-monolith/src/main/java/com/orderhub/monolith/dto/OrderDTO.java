package com.orderhub.monolith.dto;

import com.orderhub.monolith.domain.OrderStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.List;

public record OrderDTO(
        @NotBlank String id,
        @NotBlank String customerId,
        @NotNull List<OrderLineDTO> lines,
        @NotNull Money total,
        @NotNull OrderStatus status,
        @NotNull Instant createdAt
) {
}
