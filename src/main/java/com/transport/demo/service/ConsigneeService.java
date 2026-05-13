package com.transport.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.transport.demo.model.Consignee;
import com.transport.demo.repository.ConsigneeRepository;

@Service
public class ConsigneeService {

    private final ConsigneeRepository repo;

    public ConsigneeService(ConsigneeRepository repo) {
        this.repo = repo;
    }

    public Consignee save(Consignee c) {
        return repo.save(c);
    }

    public List<Consignee> getAll() {
        return repo.findAll();
    }
   
}