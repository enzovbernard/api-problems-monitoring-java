package br.com.fiap.problems_monitoring.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;

public record AlertaRequestDTO(
    
    @NotNull(message = "A data do alerta é obrigatória")
    @PastOrPresent(message = "A data não pode ser no futuro")
    LocalDate dataAlerta,

    @NotNull(message = "O ID do tipo de alerta é obrigatório")
    Long tipoAlertaId,

    @NotNull(message = "O ID do sensor é obrigatório")
    Long sensorId
) {}