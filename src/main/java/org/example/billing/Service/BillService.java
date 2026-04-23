package org.example.billing.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.example.billing.entity.Bill;
import org.example.billing.Repository.BillRepository;

@Service
public class BillService {

    @Autowired
    BillRepository repo;

    public Bill generateBill(Bill bill) {
        double amount = bill.getUnitsConsumed() * 5; // simple logic
        bill.setAmount(amount);
        return repo.save(bill);
    }

    public List<Bill> getBills() {
        return repo.findAll();
    }
}