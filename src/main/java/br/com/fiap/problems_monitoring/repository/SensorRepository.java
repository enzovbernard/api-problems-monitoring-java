package br.com.fiap.problems_monitoring.repository;

import br.com.fiap.problems_monitoring.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Long> {
}