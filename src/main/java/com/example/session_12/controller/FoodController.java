package com.example.session_12.controller;

import com.example.session_12.entity.Food;
import com.example.session_12.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    // Lấy danh sách món ăn có phân trang
    @GetMapping
    public ResponseEntity<Page<Food>> getAllFoods(@RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "10") int size) {
        Page<Food> foods = foodService.getAllFoods(PageRequest.of(page, size));
        return ResponseEntity.ok(foods);
    }

    // Thêm mới món ăn
    @PostMapping("/add")
    public ResponseEntity<Food> addFood(@RequestBody Food food) {
        Food saved = foodService.addFood(food);
        if (saved == null) {
            // lỗi vẫn ghi vào app.log trong service
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(saved);
    }

    // Cập nhật món ăn
    @PutMapping("/edit/{id}")
    public ResponseEntity<Food> updateFood(@PathVariable Long id, @RequestBody Food food) {
        return foodService.updateFood(id, food)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Xóa món ăn
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteFood(@PathVariable Long id) {
        boolean deleted = foodService.deleteFood(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        } else {
            // lỗi vẫn ghi vào app.log trong service
            return ResponseEntity.notFound().build();
        }
    }
}
