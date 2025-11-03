package com.example.spring.hexagonal.application.port.in.command;

public record UpdateFoodInfoCommand(
        Long id,
        String name,
        String description,
        String category
) {
    public UpdateFoodInfoCommand {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("유효한 음식 ID가 필요합니다.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("음식 이름은 필수입니다.");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("카테고리는 필수입니다.");
        }
    }
}
