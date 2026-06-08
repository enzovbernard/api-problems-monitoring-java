package br.com.fiap.problems_monitoring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record SensorRequestDTO(
    @NotBlank(message = "O tipo do sensor é obrigatório")
    String tipo,

    @NotBlank(message = "A unidade de medida é obrigatória")
    String unidadeMedida,

    @NotNull(message = "O ID do DataCenter é obrigatório")
    Long dataCenterId,
    
    @NotBlank(message = "A atividade do sensor é obrigatória (Use 'A' ou 'I')")
    String atividade
) {}