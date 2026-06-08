package br.com.fiap.problems_monitoring.dto;

import br.com.fiap.problems_monitoring.model.Alerta;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;
import java.time.LocalDate;

@Getter
@Setter
public class AlertaResponseDTO extends RepresentationModel<AlertaResponseDTO> {
    private Long id;
    private LocalDate dataAlerta;
    private String tipoAlerta;
    private String nomeSensor;

    public AlertaResponseDTO(Long id, LocalDate dataAlerta, String tipoAlerta, String nomeSensor) {
        this.id = id;
        this.dataAlerta = dataAlerta;
        this.tipoAlerta = tipoAlerta;
        this.nomeSensor = nomeSensor;
    }

    public static AlertaResponseDTO fromEntity(Alerta alerta) {
        return new AlertaResponseDTO(
            alerta.getId(),
            alerta.getDataAlerta(),
            alerta.getTipoAlerta().getTipo(),
            alerta.getSensor().getTipo()
        );
    }
}