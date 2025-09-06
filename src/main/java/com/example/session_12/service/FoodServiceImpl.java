package com.example.session_12.service;

import com.example.session_12.entity.Food;
import com.example.session_12.repository.FoodRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService {

    private final FoodRepository foodRepository;

    private static final Logger logger = LoggerFactory.getLogger("appLogger");

    @Override
    public Page<Food> getAllFoods(Pageable pageable) {
        return foodRepository.findAll(pageable);
    }

    @Override
    public Food addFood(Food food) {
        try {
            return foodRepository.save(food);
        } catch (Exception e) {
            logger.error("Error adding food: {}", e.getMessage());
            return null;
        }
    }

    @Override
    public Optional<Food> updateFood(Long id, Food food) {
        try {
            return foodRepository.findById(id).map(existing -> {
                existing.setFoodName(food.getFoodName());
                existing.setPrice(food.getPrice());
                existing.setDescription(food.getDescription());
                return foodRepository.save(existing);
            });
        } catch (Exception e) {
            logger.error("Error updating food id {}: {}", id, e.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public boolean deleteFood(Long id) {
        try {
            if (foodRepository.existsById(id)) {
                foodRepository.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception e) {
            logger.error("Error deleting food id {}: {}", id, e.getMessage());
            return false;
        }
    }
}
