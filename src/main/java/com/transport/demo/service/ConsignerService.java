package com.transport.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.transport.demo.model.Consigner;
import com.transport.demo.repository.ConsignerRepository;

@Service
public class ConsignerService {

    private final ConsignerRepository repo;

    public ConsignerService(ConsignerRepository repo) {
        this.repo = repo;
    }

    public Consigner save(Consigner c) {
        return repo.save(c);
    }

    public List<Consigner> getAll() {
        return repo.findAll();
    }
}