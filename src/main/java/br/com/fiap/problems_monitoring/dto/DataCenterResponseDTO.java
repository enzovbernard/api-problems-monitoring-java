package br.com.fiap.problems_monitoring.dto;

import br.com.fiap.problems_monitoring.model.DataCenter;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

@Getter
@Setter
public class DataCenterResponseDTO extends RepresentationModel<DataCenterResponseDTO> {
    private Long id;
    private String setor;
    private String status;

    public DataCenterResponseDTO(Long id, String setor, String status) {
        this.id = id;
        this.setor = setor;
        this.status = status;
    }

    public static DataCenterResponseDTO fromEntity(DataCenter dc) {
        return new DataCenterResponseDTO(dc.getId(), dc.getSetor(), dc.getStatus());
    }
}