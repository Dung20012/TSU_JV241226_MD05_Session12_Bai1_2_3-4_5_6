package com.example.session_12.service.impl;

import com.example.session_12.dto.OrderDTO;
import com.example.session_12.entity.*;
import com.example.session_12.repository.*;
import com.example.session_12.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderFoodDetailRepository orderFoodDetailRepository;
    private final OrderTicketDetailRepository orderTicketDetailRepository;
    private final FoodRepository foodRepository;
    private final TicketRepository ticketRepository;
    private final AccountRepository accountRepository;

    private static final Logger logger = LoggerFactory.getLogger("appLogger");

    @Override
    public Page<Order> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    @Override
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    @Transactional
    public Order createOrder(OrderDTO orderDTO, Long salesAgentId) {
        try {
            Account agent = accountRepository.findById(salesAgentId)
                    .orElseThrow(() -> new RuntimeException("Sales agent not found"));

            Order order = new Order();
            order.setSalesAgent(agent);
            order.setOrderDate(LocalDateTime.now());

            // tính tổng tiền
            double total = 0;

            Order savedOrder = orderRepository.save(order);

            // xử lý food
            if(orderDTO.getFoodIds() != null) {
                for(var entry : orderDTO.getFoodIds().entrySet()) {
                    Long foodId = entry.getKey();
                    Integer qty = entry.getValue();
                    Food food = foodRepository.findById(foodId)
                            .orElseThrow(() -> new RuntimeException("Food not found id " + foodId));
                    OrderFoodDetail detail = new OrderFoodDetail();
                    detail.setOrder(savedOrder);
                    detail.setFood(food);
                    detail.setQuantity(qty);
                    detail.setPriceBuy(food.getPrice());
                    orderFoodDetailRepository.save(detail);

                    total += food.getPrice() * qty;
                }
            }

            // xử lý ticket
            if(orderDTO.getTicketIds() != null) {
                for(var entry : orderDTO.getTicketIds().entrySet()) {
                    Long ticketId = entry.getKey();
                    Integer qty = entry.getValue();
                    Ticket ticket = ticketRepository.findById(ticketId)
                            .orElseThrow(() -> new RuntimeException("Ticket not found id " + ticketId));
                    OrderTicketDetail detail = new OrderTicketDetail();
                    detail.setOrder(savedOrder);
                    detail.setTicket(ticket);
                    detail.setQuantity(qty);
                    detail.setPriceBuy(ticket.getPrice());
                    orderTicketDetailRepository.save(detail);

                    total += ticket.getPrice() * qty;
                }
            }

            savedOrder.setTotalAmount(total);
            return orderRepository.save(savedOrder);

        } catch (Exception e) {
            logger.error("Error creating order: {}", e.getMessage());
            return null;
        }
    }
}
