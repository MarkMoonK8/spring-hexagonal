package com.example.spring.hexagonal.application.port.in.command;

import java.math.BigDecimal;

public record UpdateFoodPriceCommand(
        Long id,
        BigDecimal price
) {
    public UpdateFoodPriceCommand {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("유효한 음식 ID가 필요합니다.");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("가격은 0 이상이어야 합니다.");
        }
    }
}
