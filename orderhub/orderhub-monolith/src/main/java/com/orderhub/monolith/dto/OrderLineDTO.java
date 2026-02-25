package com.orderhub.monolith.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OrderLineDTO(
        @NotBlank String productId,
        @NotBlank String productName,
        @NotNull BigDecimal unitPrice,
        @Positive int quantity
) {
}
