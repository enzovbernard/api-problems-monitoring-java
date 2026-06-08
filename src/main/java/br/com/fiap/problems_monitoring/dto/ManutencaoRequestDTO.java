package br.com.fiap.problems_monitoring.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ManutencaoRequestDTO(
    @NotNull(message = "A data da manutenção é obrigatória")
    LocalDate dataManutencao,

    @NotBlank(message = "O tipo da manutenção é obrigatório")
    String tipoManutencao,

    String statusManutencao,

    @NotNull(message = "O ID do funcionário é obrigatório")
    Long funcionarioId,

    @NotNull(message = "O ID do alerta é obrigatório")
    Long alertaId
) {}