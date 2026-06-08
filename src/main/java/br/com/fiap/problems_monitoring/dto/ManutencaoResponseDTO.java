package br.com.fiap.problems_monitoring.dto;

import br.com.fiap.problems_monitoring.model.Manutencao;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;
import java.time.LocalDate;

@Getter
@Setter
public class ManutencaoResponseDTO extends RepresentationModel<ManutencaoResponseDTO> {
    private Long id;
    private LocalDate dataManutencao;
    private String tipoManutencao;
    private String statusManutencao;
    private Long funcionarioId;
    private Long alertaId;

    public ManutencaoResponseDTO(Long id, LocalDate dataManutencao, String tipoManutencao, String statusManutencao, Long funcionarioId, Long alertaId) {
        this.id = id;
        this.dataManutencao = dataManutencao;
        this.tipoManutencao = tipoManutencao;
        this.statusManutencao = statusManutencao;
        this.funcionarioId = funcionarioId;
        this.alertaId = alertaId;
    }

    public static ManutencaoResponseDTO fromEntity(Manutencao m) {
        return new ManutencaoResponseDTO(
            m.getId(),
            m.getDataManutencao(),
            m.getTipoManutencao(),
            m.getStatusManutencao(),
            m.getFuncionario() != null ? m.getFuncionario().getId() : null,
            m.getAlerta() != null ? m.getAlerta().getId() : null
        );
    }
}