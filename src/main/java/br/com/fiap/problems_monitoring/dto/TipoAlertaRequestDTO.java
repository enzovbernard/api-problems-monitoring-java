package br.com.fiap.problems_monitoring.dto;

import jakarta.validation.constraints.NotBlank;

public record TipoAlertaRequestDTO(
    @NotBlank(message = "O tipo é obrigatório")
    String tipo,

    @NotBlank(message = "O nível do alerta é obrigatório")
    String nivelAlerta,

    @NotBlank(message = "A descrição é obrigatória")
    String descricao
) {}