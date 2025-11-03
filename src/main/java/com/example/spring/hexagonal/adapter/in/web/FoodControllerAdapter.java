package com.example.spring.hexagonal.adapter.in.web;

import com.example.spring.hexagonal.adapter.in.web.mapper.FoodRequestMapper;
import com.example.spring.hexagonal.adapter.in.web.request.CreateFoodRequest;
import com.example.spring.hexagonal.adapter.in.web.response.ApiResponse;
import com.example.spring.hexagonal.application.annotation.RequireAuth;
import com.example.spring.hexagonal.application.port.in.FoodUseCase;
import com.example.spring.hexagonal.domain.model.Food;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
public class FoodControllerAdapter {
    
    private final FoodUseCase foodUseCase;
    private final FoodRequestMapper mapper;

    @RequireAuth
    @PostMapping("/food")
    public ResponseEntity<ApiResponse<Food>> createFood(@RequestBody CreateFoodRequest request) {
        var command = mapper.toCreateFoodCommand(request);
        Food food = foodUseCase.createFood(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(food));
    }
    
    @GetMapping("/food/{id}")
    public ResponseEntity<ApiResponse<Food>> getFoodById(@PathVariable Long id) {
        Food food = foodUseCase.getFoodById(id);
        return ResponseEntity.ok(ApiResponse.success(food));
    }

}
