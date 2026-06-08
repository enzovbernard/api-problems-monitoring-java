package br.com.fiap.problems_monitoring.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "T_PM_TIPO_ALERTA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoAlerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo")
    private Long id;

    @Column(name = "tipo", length = 100, nullable = false)
    private String tipo;

    @Column(name = "nivel_alerta", length = 100, nullable = false)
    private String nivelAlerta;

    @Lob
    @Column(name = "descricao", nullable = false)
    private String descricao;
}