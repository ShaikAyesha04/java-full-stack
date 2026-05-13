package com.transport.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transport.demo.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByStatus(String status);

    List<Ticket> findByCustomerId(Long customerId);
}