package br.com.fiap.problems_monitoring.repository;

import br.com.fiap.problems_monitoring.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    
    Optional<Funcionario> findByContatoEmail(String email);
}