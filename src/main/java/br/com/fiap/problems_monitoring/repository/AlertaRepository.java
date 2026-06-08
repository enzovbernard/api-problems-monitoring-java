package br.com.fiap.problems_monitoring.repository;

import br.com.fiap.problems_monitoring.model.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertaRepository extends JpaRepository<Alerta, Long> {
}