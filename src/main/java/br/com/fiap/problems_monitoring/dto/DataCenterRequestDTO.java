package br.com.fiap.problems_monitoring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DataCenterRequestDTO(
    @NotBlank(message = "O setor é obrigatório")
    @Size(min = 3, max = 100, message = "O setor deve ter entre 3 e 100 caracteres")
    String setor,

    @NotBlank(message = "O status é obrigatório")
    @Size(min = 1, max = 1, message = "O status deve ter apenas 1 caractere")
    String status
) {}