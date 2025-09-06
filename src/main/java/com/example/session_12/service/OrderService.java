package com.example.session_12.service;

import com.example.session_12.dto.OrderDTO;
import com.example.session_12.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface OrderService {
    Page<Order> getAllOrders(Pageable pageable);
    Optional<Order> getOrderById(Long id);
    Order createOrder(OrderDTO orderDTO, Long salesAgentId); // salesAgentId lấy từ Account đăng nhập
}
