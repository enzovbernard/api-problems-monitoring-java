package br.com.fiap.problems_monitoring.repository;

import br.com.fiap.problems_monitoring.model.TipoAlerta; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoAlertaRepository extends JpaRepository<TipoAlerta, Long> {
}