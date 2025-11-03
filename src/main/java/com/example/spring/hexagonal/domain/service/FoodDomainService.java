package com.example.spring.hexagonal.domain.service;

import com.example.spring.hexagonal.domain.model.Food;
import com.example.spring.hexagonal.domain.port.out.FoodStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FoodDomainService {
    
    private final FoodStoragePort foodStoragePort;
    
    public Food createFood(Food food) {
        // 도메인 규칙 검증
        food.validateForCreation();
        return foodStoragePort.save(food);
    }
    
    public Optional<Food> getFoodById(Long id) {
        return foodStoragePort.findById(id);
    }

    
}
