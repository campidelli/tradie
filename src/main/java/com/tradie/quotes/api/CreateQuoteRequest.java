package com.tradie.quotes.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateQuoteRequest(
    @NotBlank String customerName,
    @NotBlank String serviceDescription,
    @NotNull @DecimalMin(value = "0.0", inclusive = false) BigDecimal amount
) {
}
