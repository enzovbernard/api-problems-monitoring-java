package br.com.fiap.problems_monitoring.dto;

import br.com.fiap.problems_monitoring.model.TipoAlerta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoAlertaResponseDTO extends RepresentationModel<TipoAlertaResponseDTO> {

    private Long id;
    private String tipo;
    private String nivelAlerta;
    private String descricao;
    public static TipoAlertaResponseDTO fromEntity(TipoAlerta tipoAlerta) {
        return new TipoAlertaResponseDTO(
                tipoAlerta.getId(),
                tipoAlerta.getTipo(),
                tipoAlerta.getNivelAlerta(),
                tipoAlerta.getDescricao()
        );
    }
}