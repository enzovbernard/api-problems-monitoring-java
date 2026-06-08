package br.com.fiap.problems_monitoring.model;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "T_PM_MANUTENCAO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_manutencao")
    private Long id;

    @Column(name = "dt_manutencao", nullable = false)
    private LocalDate dataManutencao;

    @Column(name = "tipo_manutencao", length = 100, nullable = false)
    private String tipoManutencao;

    @Column(name = "status_manutencao", length = 100)
    private String statusManutencao;

    @ManyToOne
    @JoinColumn(name = "fk_id_funcionario")
    private Funcionario funcionario;

    @ManyToOne
    @JoinColumn(name = "fk_id_alerta", nullable = false)
    private Alerta alerta;
}