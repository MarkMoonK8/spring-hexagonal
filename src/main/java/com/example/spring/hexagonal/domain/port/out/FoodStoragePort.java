package com.example.spring.hexagonal.domain.port.out;

import com.example.spring.hexagonal.domain.model.Food;
import java.util.List;
import java.util.Optional;

public interface FoodStoragePort {
    
    Food save(Food food);
    
    Optional<Food> findById(Long id);
}
