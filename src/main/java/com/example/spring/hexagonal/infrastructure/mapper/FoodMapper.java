package com.example.spring.hexagonal.infrastructure.mapper;

import com.example.spring.hexagonal.domain.model.Food;
import com.example.spring.hexagonal.infrastructure.entity.FoodEntity;
import org.springframework.stereotype.Component;

@Component
public class FoodMapper {
    
    public Food toDomain(FoodEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Food.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .category(entity.getCategory())
                .imageUrl(entity.getImageUrl())
                .isAvailable(entity.isAvailable())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
    
    public FoodEntity toEntity(Food food) {
        if (food == null) {
            return null;
        }
        
        return FoodEntity.builder()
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
