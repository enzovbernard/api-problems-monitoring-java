package br.com.fiap.problems_monitoring.dto;

import br.com.fiap.problems_monitoring.model.Sensor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

@Getter
@Setter
public class SensorResponseDTO extends RepresentationModel<SensorResponseDTO> {
    private Long id;
    private String tipo;
    private String unidadeMedida;
    private String nomeDataCenter;

    public SensorResponseDTO(Long id, String tipo, String unidadeMedida, String nomeDataCenter) {
        this.id = id;
        this.tipo = tipo;
        this.unidadeMedida = unidadeMedida;
        this.nomeDataCenter = nomeDataCenter;
    }

    public static SensorResponseDTO fromEntity(Sensor sensor) {
        return new SensorResponseDTO(
            sensor.getId(),
            sensor.getTipo(),
            sensor.getUnidadeMedida(),
            sensor.getDataCenter().getSetor()
        );
    }
}