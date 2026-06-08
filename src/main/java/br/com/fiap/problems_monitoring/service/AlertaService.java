package br.com.fiap.problems_monitoring.service;

import br.com.fiap.problems_monitoring.dto.AlertaRequestDTO;
import br.com.fiap.problems_monitoring.dto.AlertaResponseDTO;
import br.com.fiap.problems_monitoring.model.Alerta;
import br.com.fiap.problems_monitoring.repository.AlertaRepository;
import br.com.fiap.problems_monitoring.repository.SensorRepository;
import br.com.fiap.problems_monitoring.repository.TipoAlertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlertaService {

    @Autowired
    private AlertaRepository repository;

    @Autowired
    private TipoAlertaRepository tipoAlertaRepository;

    @Autowired
    private SensorRepository sensorRepository;

    public List<AlertaResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(AlertaResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public AlertaResponseDTO buscarPorId(Long id) {
        Alerta a = repository.findById(id).orElseThrow(() -> new RuntimeException("Alerta não encontrado"));
        return AlertaResponseDTO.fromEntity(a);
    }

    public AlertaResponseDTO salvar(AlertaRequestDTO dto) {
        Alerta a = new Alerta();
        a.setDataAlerta(dto.dataAlerta());
        a.setTipoAlerta(tipoAlertaRepository.findById(dto.tipoAlertaId()).orElseThrow());
        a.setSensor(sensorRepository.findById(dto.sensorId()).orElseThrow());
        return AlertaResponseDTO.fromEntity(repository.save(a));
    }

    public AlertaResponseDTO atualizar(Long id, AlertaRequestDTO dto) {
        Alerta a = repository.findById(id).orElseThrow(() -> new RuntimeException("Alerta não encontrado"));
        a.setDataAlerta(dto.dataAlerta());
        a.setTipoAlerta(tipoAlertaRepository.findById(dto.tipoAlertaId()).orElseThrow());
        a.setSensor(sensorRepository.findById(dto.sensorId()).orElseThrow());
        return AlertaResponseDTO.fromEntity(repository.save(a));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}