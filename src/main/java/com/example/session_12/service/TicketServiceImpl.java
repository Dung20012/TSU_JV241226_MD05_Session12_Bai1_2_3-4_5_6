package com.example.session_12.service.impl;

import com.example.session_12.entity.Ticket;
import com.example.session_12.repository.TicketRepository;
import com.example.session_12.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    private static final Logger logger = LoggerFactory.getLogger("appLogger");

    @Override
    public Page<Ticket> getAllTickets(Pageable pageable) {
        return ticketRepository.findAll(pageable);
    }

    @Override
    public Ticket addTicket(Ticket ticket) {
        try {
            return ticketRepository.save(ticket);
        } catch (Exception e) {
            logger.error("Error adding ticket: {}", e.getMessage());
            return null;
        }
    }

    @Override
    public Optional<Ticket> updateTicket(Long id, Ticket ticket) {
        try {
            return ticketRepository.findById(id).map(existing -> {
                existing.setTicketName(ticket.getTicketName());
                existing.setPrice(ticket.getPrice());
                existing.setDescription(ticket.getDescription());
                return ticketRepository.save(existing);
            });
        } catch (Exception e) {
            logger.error("Error updating ticket id {}: {}", id, e.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public boolean deleteTicket(Long id) {
        try {
            if (ticketRepository.existsById(id)) {
                ticketRepository.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception e) {
            logger.error("Error deleting ticket id {}: {}", id, e.getMessage());
            return false;
        }
    }
}
