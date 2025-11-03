package com.example.spring.hexagonal.adapter.in.web.mapper;

import com.example.spring.hexagonal.adapter.in.web.request.CreateFoodRequest;
import com.example.spring.hexagonal.adapter.in.web.request.FoodRequest;
import com.example.spring.hexagonal.application.port.in.command.CreateFoodCommand;
import com.example.spring.hexagonal.domain.model.Food;
import org.springframework.stereotype.Component;

@Component
public class FoodRequestMapper {

    public CreateFoodCommand toCreateFoodCommand(CreateFoodRequest request) {
        return new CreateFoodCommand(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getCategory(),
                request.getImageUrl()
        );
    }

    public FoodRequest toFoodRequest(Food food) {
        return FoodRequest.builder()
                .id(food.getId())
                .name(food.getName())
                .description(food.getDescription())
                .price(food.getPrice())
                .category(food.getCategory())
                .imageUrl(food.getImageUrl())
                .isAvailable(food.isAvailable())
                .createdAt(food.getCreatedAt())
                .updatedAt(food.getUpdatedAt())
                .build();
    }
}
