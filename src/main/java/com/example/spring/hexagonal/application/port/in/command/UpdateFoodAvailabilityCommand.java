package com.example.spring.hexagonal.application.port.in.command;

public record UpdateFoodAvailabilityCommand(
        Long id,
        boolean available
) {
    public UpdateFoodAvailabilityCommand {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("유효한 음식 ID가 필요합니다.");
        }
    }
}
