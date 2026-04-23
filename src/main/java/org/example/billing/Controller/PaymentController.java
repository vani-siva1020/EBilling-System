package org.example.billing.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.example.billing.entity.Payment;
import org.example.billing.Service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    PaymentService service;

    @PostMapping
    public Payment pay(@RequestBody Payment payment) {
        return service.pay(payment);
    }

    @GetMapping
    public List<Payment> getPayments() {
        return service.getPayments();
    }
}
