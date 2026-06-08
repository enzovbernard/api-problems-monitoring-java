package br.com.fiap.problems_monitoring.service;

import br.com.fiap.problems_monitoring.dto.SensorRequestDTO;
import br.com.fiap.problems_monitoring.dto.SensorResponseDTO;
import br.com.fiap.problems_monitoring.model.Sensor;
import br.com.fiap.problems_monitoring.repository.DataCenterRepository;
import br.com.fiap.problems_monitoring.repository.SensorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SensorService {

    @Autowired
    private SensorRepository repository;

    @Autowired
    private DataCenterRepository dataCenterRepository;

    public List<SensorResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(SensorResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public SensorResponseDTO buscarPorId(Long id) {
        Sensor s = repository.findById(id).orElseThrow(() -> new RuntimeException("Sensor não encontrado"));
        return SensorResponseDTO.fromEntity(s);
    }

    public SensorResponseDTO salvar(SensorRequestDTO dto) {
        Sensor s = new Sensor();
        s.setTipo(dto.tipo());
        s.setUnidadeMedida(dto.unidadeMedida());
        s.setAtividade("A"); 
        
        s.setDataCenter(dataCenterRepository.findById(dto.dataCenterId())
                .orElseThrow(() -> new RuntimeException("DataCenter não encontrado com o ID fornecido")));
        
        return SensorResponseDTO.fromEntity(repository.save(s));
    }

    public SensorResponseDTO atualizar(Long id, SensorRequestDTO dto) {
        Sensor s = repository.findById(id).orElseThrow(() -> new RuntimeException("Sensor não encontrado"));
        s.setTipo(dto.tipo());
        s.setUnidadeMedida(dto.unidadeMedida());
        s.setDataCenter(dataCenterRepository.findById(dto.dataCenterId())
                .orElseThrow(() -> new RuntimeException("DataCenter não encontrado com o ID fornecido")));
        
        return SensorResponseDTO.fromEntity(repository.save(s));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}