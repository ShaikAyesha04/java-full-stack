package com.transport.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import com.transport.demo.model.Consignment;
import com.transport.demo.model.Ticket;
import com.transport.demo.repository.ConsignmentRepository;
import com.transport.demo.repository.TicketRepository;
import org.springframework.web.bind.annotation.DeleteMapping;
@RestController
@RequestMapping("/api/tickets")   // 🔥 FIXED (added /api)
@CrossOrigin
public class TicketController {

    @Autowired
    private TicketRepository ticketRepo;

    @Autowired
    private ConsignmentRepository consignmentRepository;

    // ✅ Create ticket
   @PostMapping
public Ticket create(@RequestBody Ticket t) {

    if (t.getConsignment() != null && t.getConsignment().getId() != null) {
        Consignment c = consignmentRepository
                .findById(t.getConsignment().getId())
                .orElseThrow();

        t.setConsignment(c);
    }

    return ticketRepo.save(t);
}
    // ✅ Get ALL tickets (Supervisor)
    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketRepo.findAll();
    }

    // ✅ Get ONLY customer tickets 🔥 (THIS WAS MISSING)
    @GetMapping("/customer/{customerId}")
    public List<Ticket> getByCustomer(@PathVariable Long customerId) {
        return ticketRepo.findByCustomerId(customerId);
    }

    // ✅ Update ticket
    @PostMapping("/update")
    public Ticket updateTicket(@RequestParam Long id,
                               @RequestParam String status,
                               @RequestParam String response) {

        Ticket t = ticketRepo.findById(id).orElseThrow();

        t.setStatus(status);
        t.setResponse(response);

        return ticketRepo.save(t);
    }
    @DeleteMapping("/{id}")
public String deleteTicket(@PathVariable Long id) {
    ticketRepo.deleteById(id);
    return "Deleted";
}
}