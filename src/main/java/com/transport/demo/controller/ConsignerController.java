package com.transport.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.transport.demo.model.Consigner;
import com.transport.demo.service.ConsignerService;

@RestController
@RequestMapping("/api/consigners")
public class ConsignerController {

    private final ConsignerService service;

    public ConsignerController(ConsignerService service) {
        this.service = service;
    }

    @PostMapping
    public Consigner create(@RequestBody Consigner c) {
        return service.save(c);
    }

    @GetMapping
    public List<Consigner> getAll() {
        return service.getAll();
    }
}