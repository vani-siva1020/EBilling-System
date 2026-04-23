package org.example.billing.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.example.billing.entity.Meter;
import org.example.billing.Repository.MeterRepository;

@Service
public class MeterService {

    @Autowired
    MeterRepository repo;

    public Meter saveMeter(Meter meter) {
        return repo.save(meter);
    }

    public List<Meter> getMeters() {
        return repo.findAll();
    }
}
