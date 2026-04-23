package org.example.billing.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.example.billing.entity.Bill;
import org.example.billing.Service.BillService;

@RestController
@RequestMapping("/bills")
public class BillController {

    @Autowired
    BillService service;

    @PostMapping
    public Bill generate(@RequestBody Bill bill) {
        return service.generateBill(bill);
    }

    @GetMapping
    public List<Bill> getBills() {
        return service.getBills();
    }
}

