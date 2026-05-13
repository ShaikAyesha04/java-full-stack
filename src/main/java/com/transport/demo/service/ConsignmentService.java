package com.transport.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.transport.demo.model.Bill;
import com.transport.demo.model.Consignee;
import com.transport.demo.model.Consigner;
import com.transport.demo.model.Consignment;
import com.transport.demo.repository.BillRepository;
import com.transport.demo.repository.ConsigneeRepository;
import com.transport.demo.repository.ConsignerRepository;
import com.transport.demo.repository.ConsignmentRepository;

@Service
public class ConsignmentService {

    private final ConsignmentRepository repo;
    private final ConsignerRepository consignerRepo;
    private final ConsigneeRepository consigneeRepo;
    private final BillRepository billRepo;

    public ConsignmentService(ConsignmentRepository repo,
                              ConsignerRepository consignerRepo,
                              ConsigneeRepository consigneeRepo,
                              BillRepository billRepo) {
        this.repo = repo;
        this.consignerRepo = consignerRepo;
        this.consigneeRepo = consigneeRepo;
        this.billRepo = billRepo;
    }
public Consignment save(Consignment c) {

    // 🔥 DO NOT overwrite existing relations unnecessarily
    if (c.getConsigner() != null && c.getConsigner().getId() != null) {
        Consigner consigner = consignerRepo.findById(c.getConsigner().getId()).orElseThrow();
        c.setConsigner(consigner);
    }

    if (c.getConsignee() != null && c.getConsignee().getId() != null) {
        Consignee consignee = consigneeRepo.findById(c.getConsignee().getId()).orElseThrow();
        c.setConsignee(consignee);
    }

    return repo.save(c);
}

    public List<Consignment> getAll() {
        return repo.findAll();
    }
public Consignment directSave(Consignment c){
    return repo.save(c);
}
public Consignment updateStatus(Long id, String status) {

    Consignment c = repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Consignment not found"));

    String current = c.getStatus();
System.out.println("STATUS API CALLED → " + status);
    // ✅ Manager Flow
    if (status.equals("CONFIRMED")) {
        c.setStatus("CONFIRMED");
    }
    else if (status.equals("APPROVED")) {
        c.setStatus("APPROVED");
    }
    else if (status.equals("BILL_GENERATED")) {
    c.setStatus("BILL_GENERATED");
}
    else if (status.equals("PAID")) {
        c.setStatus("PAID");
    }

    // ✅ Supervisor Flow
    else if (status.equals("IN_TRANSIT")) {

        if (!current.equals("ASSIGNED")) {
            throw new IllegalArgumentException("Order must be ASSIGNED first");
        }

        c.setStatus("IN_TRANSIT");
    }

    else if (status.equals("DELIVERED")) {

        if (!current.equals("IN_TRANSIT")) {
            throw new IllegalArgumentException("Order must be IN_TRANSIT first");
        }

        Bill bill = billRepo.findByConsignment_Id(id);

        if (bill == null || !bill.getStatus().equals("PAID")) {
            throw new IllegalArgumentException("Payment not completed.");
        }

        c.setStatus("DELIVERED");
    }

    else {
        throw new IllegalArgumentException("Invalid status update");
    }

    return repo.save(c);
}
    
 public Consignment updateLocation(Long id, String location) {

    Consignment c = repo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Consignment not found"));

    c.setCurrentLocation(location);
    c.setLastUpdatedTime(java.time.LocalDateTime.now().toString());

    return repo.save(c);
}
public Consignment getById(Long id) {
    return repo.findById(id).orElseThrow();
}
public List<Consignment> getByCustomerId(Long customerId) {
    return repo.findByCustomerId(customerId);
}

}