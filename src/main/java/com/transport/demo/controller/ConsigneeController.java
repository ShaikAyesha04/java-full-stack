package com.transport.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.transport.demo.model.Consignee;
import com.transport.demo.service.ConsigneeService;

@RestController
@RequestMapping("/api/consignees")
public class ConsigneeController {

    private final ConsigneeService service;

    public ConsigneeController(ConsigneeService service) {
        this.service = service;
    }

    @PostMapping
    public Consignee create(@RequestBody Consignee c) {
        return service.save(c);
    }

    @GetMapping
    public List<Consignee> getAll() {
        return service.getAll();
    }
}