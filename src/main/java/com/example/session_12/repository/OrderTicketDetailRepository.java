package com.example.session_12.repository;

import com.example.session_12.entity.OrderTicketDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderTicketDetailRepository extends JpaRepository<OrderTicketDetail, Long> {
}
