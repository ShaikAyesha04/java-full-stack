package com.transport.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transport.demo.model.Consignment;

public interface ConsignmentRepository extends JpaRepository<Consignment, Long> {

    // 🔥 ADD THIS LINE
    List<Consignment> findBySupervisorId(Long supervisorId);
    List<Consignment> findByCustomerId(Long customerId);
}