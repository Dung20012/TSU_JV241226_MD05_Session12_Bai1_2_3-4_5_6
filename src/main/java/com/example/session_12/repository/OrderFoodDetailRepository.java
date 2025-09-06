package com.example.session_12.repository;

import com.example.session_12.entity.OrderFoodDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderFoodDetailRepository extends JpaRepository<OrderFoodDetail, Long> {
}
