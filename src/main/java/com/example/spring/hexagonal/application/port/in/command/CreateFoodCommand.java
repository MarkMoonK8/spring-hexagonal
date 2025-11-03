package com.example.spring.hexagonal.application.port.in.command;

import java.math.BigDecimal;

public record CreateFoodCommand(
        String name,
        String description,
        BigDecimal price,
        String category,
        String imageUrl
) {
    public CreateFoodCommand {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("음식 이름은 필수입니다.");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("가격은 0 이상이어야 합니다.");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("카테고리는 필수입니다.");
        }
    }
}
