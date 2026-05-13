package com.transport.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.transport.demo.model.Consignment;
import com.transport.demo.model.Ticket;
import com.transport.demo.repository.ConsignmentRepository;
import com.transport.demo.repository.TicketRepository;

@Service
public class TicketService {

    private final TicketRepository repo;
    private final ConsignmentRepository consignmentRepo;

    public TicketService(TicketRepository repo,
                         ConsignmentRepository consignmentRepo) {
        this.repo = repo;
        this.consignmentRepo = consignmentRepo;
    }

    public Ticket create(Ticket t) {
        Consignment c = consignmentRepo.findById(
                t.getConsignment().getId()).orElseThrow();

        t.setConsignment(c);
        t.setStatus("OPEN");

        return repo.save(t);
    }

    public List<Ticket> getAll() {
        return repo.findAll();
    }

    public Ticket updateStatus(Long id, String status) {
        Ticket t = repo.findById(id).orElseThrow();
        t.setStatus(status);
        return repo.save(t);
    }
}