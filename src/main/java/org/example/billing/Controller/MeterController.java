package org.example.billing.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.example.billing.entity.Meter;
import org.example.billing.Service.MeterService;

@RestController
@RequestMapping("/meter")
public class MeterController {

    @Autowired
    MeterService service;

    @PostMapping
    public Meter addMeter(@RequestBody Meter meter) {
        return service.saveMeter(meter);
    }

    @GetMapping
    public List<Meter> getMeters() {
        return service.getMeters();
    }
}
