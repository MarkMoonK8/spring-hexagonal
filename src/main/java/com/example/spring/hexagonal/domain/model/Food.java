package com.example.spring.hexagonal.domain.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class Food {
    
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private String imageUrl;
    private boolean isAvailable;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    

    // 도메인 비즈니스 로직
    public void updatePrice(BigDecimal newPrice) {
        validatePrice(newPrice);
        this.price = newPrice;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateAvailability(boolean available) {
        this.isAvailable = available;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateInfo(String name, String description, String category) {
        validateName(name);
        validateCategory(category);
        this.name = name.trim();
        this.description = description;
        this.category = category;
        this.updatedAt = LocalDateTime.now();
    }
    
    public boolean isExpensive() {
        return price != null && price.compareTo(new BigDecimal("10000")) > 0;
    }
    
    public boolean isCheap() {
        return price != null && price.compareTo(new BigDecimal("5000")) < 0;
    }
    
    // 비즈니스 규칙 검증 (Domain Layer)
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("음식 이름은 필수입니다.");
        }
        if (name.length() > 100) {
            throw new IllegalArgumentException("음식 이름은 100자 이하여야 합니다.");
        }
    }
    
    private void validatePrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("가격은 필수입니다.");
        }
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("가격은 0 이상이어야 합니다.");
        }
        if (price.compareTo(new BigDecimal("999999999")) > 0) {
            throw new IllegalArgumentException("가격이 너무 큽니다.");
        }
    }
    
    private void validateCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("카테고리는 필수입니다.");
        }
        if (category.length() > 50) {
            throw new IllegalArgumentException("카테고리는 50자 이하여야 합니다.");
        }
    }

    public void validateForCreation() {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("음식 이름은 필수입니다.");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("가격은 0 이상이어야 합니다.");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("카테고리는 필수입니다.");
        }
    }

}
