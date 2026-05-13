package com.transport.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transport.demo.model.Consigner;

public interface ConsignerRepository extends JpaRepository<Consigner, Long> {
}