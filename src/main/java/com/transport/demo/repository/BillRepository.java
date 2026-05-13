package com.transport.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.transport.demo.model.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {

    Bill findByConsignment_Id(Long consignmentId); // ✅ CORRECT
}