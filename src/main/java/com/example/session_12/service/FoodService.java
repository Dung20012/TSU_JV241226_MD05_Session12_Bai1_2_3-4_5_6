package com.example.session_12.service;

import com.example.session_12.entity.Food;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface FoodService {
    Page<Food> getAllFoods(Pageable pageable);
    Food addFood(Food food);
    Optional<Food> updateFood(Long id, Food food);
    boolean deleteFood(Long id);
}
