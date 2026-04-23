package org.example.billing.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.example.billing.entity.Meter;
public interface MeterRepository extends JpaRepository<Meter, Integer> {
}