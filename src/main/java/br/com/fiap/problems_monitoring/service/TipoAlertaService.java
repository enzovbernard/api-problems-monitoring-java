package br.com.fiap.problems_monitoring.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.problems_monitoring.dto.TipoAlertaRequestDTO;
import br.com.fiap.problems_monitoring.dto.TipoAlertaResponseDTO;
import br.com.fiap.problems_monitoring.model.TipoAlerta;
import br.com.fiap.problems_monitoring.repository.TipoAlertaRepository;

@Service
public class TipoAlertaService {

    @Autowired
    private TipoAlertaRepository repository;

    public List<TipoAlertaResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(TipoAlertaResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TipoAlertaResponseDTO buscarPorId(Long id) {
        TipoAlerta t = repository.findById(id).orElseThrow(() -> new RuntimeException("Tipo de Alerta não encontrado"));
        return TipoAlertaResponseDTO.fromEntity(t);
    }

    public TipoAlertaResponseDTO salvar(TipoAlertaRequestDTO dto) {
        TipoAlerta t = new TipoAlerta();
        t.setTipo(dto.tipo());
        t.setNivelAlerta(dto.nivelAlerta());
        t.setDescricao(dto.descricao());
        
        return TipoAlertaResponseDTO.fromEntity(repository.save(t));
    }

    public TipoAlertaResponseDTO atualizar(Long id, TipoAlertaRequestDTO dto) {
        TipoAlerta t = repository.findById(id).orElseThrow(() -> new RuntimeException("Tipo de Alerta não encontrado"));
        t.setTipo(dto.tipo());
        t.setNivelAlerta(dto.nivelAlerta());
        t.setDescricao(dto.descricao());
        
        return TipoAlertaResponseDTO.fromEntity(repository.save(t));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}