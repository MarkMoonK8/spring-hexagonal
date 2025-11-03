package com.example.spring.hexagonal.adapter.out;

import com.example.spring.hexagonal.domain.model.Food;
import com.example.spring.hexagonal.domain.port.out.FoodStoragePort;
import com.example.spring.hexagonal.infrastructure.entity.FoodEntity;
import com.example.spring.hexagonal.infrastructure.mapper.FoodMapper;
import com.example.spring.hexagonal.infrastructure.repository.FoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FoodStorageAdapter implements FoodStoragePort {
    
    private final FoodRepository foodRepository;
    private final FoodMapper foodMapper;
    
    @Override
    public Food save(Food food) {
        FoodEntity entity = foodMapper.toEntity(food);
        FoodEntity savedEntity = foodRepository.save(entity);
        return foodMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Food> findById(Long id) {
        return foodRepository.findById(id)
                .map(foodMapper::toDomain);
    }
}
