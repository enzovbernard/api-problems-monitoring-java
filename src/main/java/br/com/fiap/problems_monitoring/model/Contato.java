package br.com.fiap.problems_monitoring.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contato {

    @Column(name = "email_funcionario", length = 100, nullable = false)
    private String email;

    @Column(name = "tel_funcionario", length = 20, nullable = false)
    private String telefone;
}