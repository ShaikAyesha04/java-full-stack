package com.transport.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.transport.demo.model.Bill;
import com.transport.demo.service.BillService;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BillService service;

    public BillController(BillService service) {
        this.service = service;
    }

    // ✅ GET ALL BILLS
    @GetMapping
    public List<Bill> getAllBills() {
        return service.getAllBills();
    }

    // ✅ GENERATE BILL
    @PostMapping("/generate/{consignmentId}")
    public Bill generate(@PathVariable Long consignmentId) {
        return service.generateBill(consignmentId);
    }

    // ✅ PAY BILL
    @PutMapping("/pay/{billId}")
    public Bill pay(@PathVariable Long billId) {
        return service.payBill(billId);
    }
}