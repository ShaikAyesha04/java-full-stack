package com.transport.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transport.demo.model.Consignee;

public interface ConsigneeRepository extends JpaRepository<Consignee, Long> {
}