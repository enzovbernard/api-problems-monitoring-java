package br.com.fiap.problems_monitoring.dto;

import jakarta.validation.constraints.NotBlank;

public record FuncionarioRequestDTO(
    @NotBlank(message = "O nome é obrigatório")
    String nome,

    @NotBlank(message = "O cargo é obrigatório")
    String cargo,

    @NotBlank(message = "A senha é obrigatória")
    String senha,
    String emailContato,
    String telefoneContato
) {}