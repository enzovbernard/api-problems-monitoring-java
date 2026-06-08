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
@Table(name = "T_PM_ALERTA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alerta")
    private Long id;

    @Column(name = "dt_alerta", nullable = false)
    private LocalDate dataAlerta;

    @ManyToOne
    @JoinColumn(name = "fk_id_tipo")
    private TipoAlerta tipoAlerta;

    @ManyToOne
    @JoinColumn(name = "fk_id_sensor")
    private Sensor sensor;
}