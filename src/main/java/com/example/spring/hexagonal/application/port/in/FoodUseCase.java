package com.example.spring.hexagonal.application.port.in;

import com.example.spring.hexagonal.application.port.in.command.*;
import com.example.spring.hexagonal.domain.model.Food;

public interface FoodUseCase {
    
    Food createFood(CreateFoodCommand command);

    Food getFoodById(Long id);
    

}