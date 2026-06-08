package br.com.fiap.problems_monitoring.service;

import br.com.fiap.problems_monitoring.dto.DataCenterRequestDTO;
import br.com.fiap.problems_monitoring.dto.DataCenterResponseDTO;
import br.com.fiap.problems_monitoring.model.DataCenter;
import br.com.fiap.problems_monitoring.repository.DataCenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataCenterService {

    @Autowired
    private DataCenterRepository repository;

    public List<DataCenterResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public DataCenterResponseDTO buscarPorId(Long id) {
        DataCenter dc = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("DataCenter não encontrado com o ID: " + id));
        return convertToResponseDTO(dc);
    }

    public DataCenterResponseDTO salvar(DataCenterRequestDTO request) {
        DataCenter dc = new DataCenter();
        dc.setSetor(request.setor());
        dc.setStatus(request.status());
        
        DataCenter salvo = repository.save(dc);
        return convertToResponseDTO(salvo);
    }

    public DataCenterResponseDTO atualizar(Long id, DataCenterRequestDTO request) {
        DataCenter dc = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("DataCenter não encontrado com o ID: " + id));
        
        dc.setSetor(request.setor());
        dc.setStatus(request.status());
        
        DataCenter atualizado = repository.save(dc);
        return convertToResponseDTO(atualizado);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("DataCenter não encontrado com o ID: " + id);
        }
        repository.deleteById(id);
    }

    private DataCenterResponseDTO convertToResponseDTO(DataCenter dc) {
        return new DataCenterResponseDTO(dc.getId(), dc.getSetor(), dc.getStatus());
    }
}