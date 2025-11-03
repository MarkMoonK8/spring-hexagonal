package com.example.spring.hexagonal.application.mapper;

import com.example.spring.hexagonal.application.port.in.command.CreateFoodCommand;
import com.example.spring.hexagonal.application.port.in.command.UpdateFoodInfoCommand;
import com.example.spring.hexagonal.application.port.in.command.UpdateFoodPriceCommand;
import com.example.spring.hexagonal.application.port.in.command.UpdateFoodAvailabilityCommand;
import com.example.spring.hexagonal.domain.model.Food;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class FoodCommandToDomainMapper {
    
    public Food toDomain(CreateFoodCommand command) {
        return Food.builder()
                .name(command.name())
                .description(command.description())
                .price(command.price())
                .category(command.category())
                .imageUrl(command.imageUrl())
                .isAvailable(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }
    
    public UpdateFoodInfoData toDomain(UpdateFoodInfoCommand command) {
        return new UpdateFoodInfoData(
                command.id(),
                command.name(),
                command.description(),
                command.category()
        );
    }
    
    public UpdateFoodPriceData toDomain(UpdateFoodPriceCommand command) {
        return new UpdateFoodPriceData(
                command.id(),
                command.price()
        );
    }
    
    public UpdateFoodAvailabilityData toDomain(UpdateFoodAvailabilityCommand command) {
        return new UpdateFoodAvailabilityData(
                command.id(),
                command.available()
        );
    }
    
    public record UpdateFoodInfoData(Long id, String name, String description, String category) {}
    public record UpdateFoodPriceData(Long id, java.math.BigDecimal price) {}
    public record UpdateFoodAvailabilityData(Long id, boolean available) {}
}
