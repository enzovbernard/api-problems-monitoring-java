package br.com.fiap.problems_monitoring.dto;

import br.com.fiap.problems_monitoring.model.Funcionario;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

@Getter
@Setter
public class FuncionarioResponseDTO extends RepresentationModel<FuncionarioResponseDTO> {
    private Long id;
    private String nome;
    private String cargo;
    private String emailContato;
    private String telefoneContato;

    public FuncionarioResponseDTO(Long id, String nome, String cargo, String emailContato, String telefoneContato) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
        this.emailContato = emailContato;
        this.telefoneContato = telefoneContato;
    }

    public static FuncionarioResponseDTO fromEntity(Funcionario f) {
        return new FuncionarioResponseDTO(
            f.getId(),
            f.getNome(),
            f.getCargo(),
            f.getContato() != null ? f.getContato().getEmail() : null,
            f.getContato() != null ? f.getContato().getTelefone() : null
        );
    }
}