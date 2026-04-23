package org.example.billing.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.example.billing.entity.Payment;
import org.example.billing.Repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    PaymentRepository repo;

    public Payment pay(Payment payment) {
        payment.setStatus("PAID");
        return repo.save(payment);
    }

    public List<Payment> getPayments() {
        return repo.findAll();
    }
}