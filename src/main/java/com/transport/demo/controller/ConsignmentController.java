package com.transport.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.transport.demo.model.Consignment;
import com.transport.demo.service.ConsignmentService;

@RestController
@RequestMapping("/api/consignments")
public class ConsignmentController {

    private final ConsignmentService service;

    public ConsignmentController(ConsignmentService service) {
        this.service = service;
    }

   @PostMapping
public Consignment create(@RequestBody Consignment c) {

   

    return service.save(c);
}

    @GetMapping
    public List<Consignment> getAll() {
        return service.getAll();
    }
    @PutMapping("/{id}/status")
    public Consignment updateStatus(@PathVariable Long id,
                                @RequestParam String value) {
    return service.updateStatus(id, value);
}
@PutMapping("/{id}/location")
public Consignment updateLocation(@PathVariable Long id,
                                 @RequestParam String value) {
    return service.updateLocation(id, value);
}

@PutMapping("/{id}/assign")
public Consignment assignToSupervisor(@PathVariable Long id) {

    Consignment c = service.getById(id);  // ✅ use service

    c.setSupervisorId(1L);               // 🔥 MUST
    c.setStatus("ASSIGNED");             // 🔥 MUST

    return service.save(c);              // ✅ save via service
}
@GetMapping("/customer/{customerId}")
public List<Consignment> getByCustomer(@PathVariable Long customerId) {
    return service.getByCustomerId(customerId); // ✅ correct
}
}