package com.transport.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.transport.demo.model.Consignment;
import com.transport.demo.repository.ConsignmentRepository;

@RestController
@RequestMapping("/supervisor")
@CrossOrigin
public class SupervisorController {

    @Autowired
    private ConsignmentRepository repo;

    // ✅ Get assigned consignments
    @GetMapping("/orders/{supervisorId}")
    public List<Consignment> getOrders(@PathVariable Long supervisorId) {
        return repo.findBySupervisorId(supervisorId);
    }

    // ✅ Assign vehicle → IN_TRANSIT
    @PostMapping("/assign-vehicle")
    public String assignVehicle(
            @RequestParam Long orderId,
            @RequestParam String vehicleNo,
            @RequestParam String gpsLink) {

        Consignment c = repo.findById(orderId).orElseThrow();

        if (c.getStatus() == null || !c.getStatus().equalsIgnoreCase("ASSIGNED")) {
            return "Order must be ASSIGNED first";
        }

        c.setVehicleNo(vehicleNo);
        c.setGpsLink(gpsLink);
        c.setStatus("IN_TRANSIT");

        repo.save(c);

        return "Vehicle assigned → IN_TRANSIT";
    }

    // ✅ Deliver
    @PostMapping("/deliver/{id}")
    public String deliver(@PathVariable Long id) {

        Consignment c = repo.findById(id).orElseThrow();

        if (c.getStatus() == null || !c.getStatus().equalsIgnoreCase("IN_TRANSIT")) {
            return "Must be IN_TRANSIT first";
        }

        c.setStatus("DELIVERED");

        repo.save(c);

        return "Delivered";
    }
}