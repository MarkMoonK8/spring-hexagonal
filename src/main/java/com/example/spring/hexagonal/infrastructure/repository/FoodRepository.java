package com.example.spring.hexagonal.infrastructure.repository;

import com.example.spring.hexagonal.infrastructure.entity.FoodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodRepository extends JpaRepository<FoodEntity, Long> {
    
    List<FoodEntity> findByCategory(String category);
    
    List<FoodEntity> findByIsAvailableTrue();
    
    List<FoodEntity> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT f FROM FoodEntity f WHERE f.name LIKE %:name%")
    List<FoodEntity> findByNameLike(@Param("name") String name);
    
}
