package com.aureon.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record Holding(
        UUID id,
        UUID userId,
        String symbol,
        BigDecimal quantity,
        BigDecimal purchasePrice,
        String purchaseCurrency,
        LocalDate purchaseDate,
        String notes
) {
}
