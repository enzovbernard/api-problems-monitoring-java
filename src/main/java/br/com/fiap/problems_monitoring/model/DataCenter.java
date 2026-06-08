package br.com.fiap.problems_monitoring.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "T_PM_DATACENTER")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DataCenter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_datacenter")
    private Long id;

    @Column(name = "setor", length = 100)
    private String setor;

    @Column(name = "status_datacenter", length = 1, nullable = false)
    private String status;
}