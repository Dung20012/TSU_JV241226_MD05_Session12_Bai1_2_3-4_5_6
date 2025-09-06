package com.example.session_12.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "order_food_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderFoodDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Food food;

    private Integer quantity;
    private Double priceBuy;
}
