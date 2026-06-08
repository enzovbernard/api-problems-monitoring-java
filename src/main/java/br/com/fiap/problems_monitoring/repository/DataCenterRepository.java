package br.com.fiap.problems_monitoring.repository;

import br.com.fiap.problems_monitoring.model.DataCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataCenterRepository extends JpaRepository<DataCenter, Long> {
}