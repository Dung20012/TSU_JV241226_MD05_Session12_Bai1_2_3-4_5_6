package com.example.session_12.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "order_ticket_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderTicketDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Ticket ticket;

    private Integer quantity;
    private Double priceBuy;
}
