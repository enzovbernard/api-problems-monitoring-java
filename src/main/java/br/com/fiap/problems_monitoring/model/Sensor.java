package br.com.fiap.problems_monitoring.model;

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
@Table(name = "T_PM_SENSOR")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sensor")
    private Long id;

    @Column(name = "tipo_sensor", length = 100, nullable = false)
    private String tipo;

    @Column(name = "unidade_medida", length = 100, nullable = false)
    private String unidadeMedida;

    @Column(name = "atividade_sensor", length = 1, nullable = false)
    private String atividade;

    @ManyToOne
    @JoinColumn(name = "fk_id_datacenter", nullable = false)
    private DataCenter dataCenter;
}