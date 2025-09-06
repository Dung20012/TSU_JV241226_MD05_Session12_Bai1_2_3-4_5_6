package com.example.session_12.service;

import com.example.session_12.entity.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TicketService {
    Page<Ticket> getAllTickets(Pageable pageable);
    Ticket addTicket(Ticket ticket);
    Optional<Ticket> updateTicket(Long id, Ticket ticket);
    boolean deleteTicket(Long id);
}
