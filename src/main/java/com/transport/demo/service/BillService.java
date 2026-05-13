package com.transport.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.transport.demo.model.Bill;
import com.transport.demo.model.Consignment;
import com.transport.demo.repository.BillRepository;
import com.transport.demo.repository.ConsignmentRepository;

@Service
public class BillService {

    private final BillRepository billRepo;
    private final ConsignmentRepository consignmentRepo;

    public BillService(BillRepository billRepo,
                       ConsignmentRepository consignmentRepo) {
        this.billRepo = billRepo;
        this.consignmentRepo = consignmentRepo;
    }

    public Bill generateBill(Long consignmentId) {

        Consignment c = consignmentRepo.findById(consignmentId).orElseThrow();

        Bill bill = new Bill();
        bill.setConsignment(c);

        double amount = c.getWeight() * c.getRate();
        bill.setAmount(amount);
        bill.setStatus("GENERATED");

        return billRepo.save(bill);
    }

    public Bill payBill(Long billId) {

        Bill bill = billRepo.findById(billId).orElseThrow();

        bill.setStatus("PAID");

        return billRepo.save(bill);
    }
    public List<Bill> getAllBills() {
    return billRepo.findAll();
}
}