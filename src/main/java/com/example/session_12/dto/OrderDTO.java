package com.example.session_12.dto;

import lombok.Data;

import java.util.Map;

@Data
public class OrderDTO {
    private Map<Long, Integer> foodIds; // foodId -> quantity
    private Map<Long, Integer> ticketIds; // ticketId -> quantity
}
