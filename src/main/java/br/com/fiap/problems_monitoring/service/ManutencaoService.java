package br.com.fiap.problems_monitoring.service;

import br.com.fiap.problems_monitoring.dto.ManutencaoRequestDTO;
import br.com.fiap.problems_monitoring.dto.ManutencaoResponseDTO;
import br.com.fiap.problems_monitoring.model.Manutencao;
import br.com.fiap.problems_monitoring.repository.AlertaRepository;
import br.com.fiap.problems_monitoring.repository.FuncionarioRepository;
import br.com.fiap.problems_monitoring.repository.ManutencaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ManutencaoService {

    @Autowired
    private ManutencaoRepository repository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private AlertaRepository alertaRepository;

    public List<ManutencaoResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(ManutencaoResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ManutencaoResponseDTO buscarPorId(Long id) {
        Manutencao m = repository.findById(id).orElseThrow(() -> new RuntimeException("Manutenção não encontrada"));
        return ManutencaoResponseDTO.fromEntity(m);
    }

    public ManutencaoResponseDTO salvar(ManutencaoRequestDTO dto) {
        Manutencao m = new Manutencao();
        m.setDataManutencao(dto.dataManutencao());
        m.setTipoManutencao(dto.tipoManutencao());
        m.setStatusManutencao(dto.statusManutencao());
        
        m.setFuncionario(funcionarioRepository.findById(dto.funcionarioId())
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado")));
        m.setAlerta(alertaRepository.findById(dto.alertaId())
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado")));
        
        return ManutencaoResponseDTO.fromEntity(repository.save(m));
    }

    public ManutencaoResponseDTO atualizar(Long id, ManutencaoRequestDTO dto) {
        Manutencao m = repository.findById(id).orElseThrow(() -> new RuntimeException("Manutenção não encontrada"));
        m.setDataManutencao(dto.dataManutencao());
        m.setTipoManutencao(dto.tipoManutencao());
        m.setStatusManutencao(dto.statusManutencao());
        
        m.setFuncionario(funcionarioRepository.findById(dto.funcionarioId())
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado")));
        m.setAlerta(alertaRepository.findById(dto.alertaId())
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado")));
        
        return ManutencaoResponseDTO.fromEntity(repository.save(m));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}