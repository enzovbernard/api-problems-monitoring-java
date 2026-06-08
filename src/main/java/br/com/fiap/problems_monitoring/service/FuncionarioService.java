package br.com.fiap.problems_monitoring.service;

import br.com.fiap.problems_monitoring.dto.FuncionarioRequestDTO;
import br.com.fiap.problems_monitoring.dto.FuncionarioResponseDTO;
import br.com.fiap.problems_monitoring.model.Contato;
import br.com.fiap.problems_monitoring.model.Funcionario;
import br.com.fiap.problems_monitoring.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder; 

    public List<FuncionarioResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(FuncionarioResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public FuncionarioResponseDTO buscarPorId(Long id) {
        Funcionario f = repository.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        return FuncionarioResponseDTO.fromEntity(f);
    }

    public FuncionarioResponseDTO salvar(FuncionarioRequestDTO dto) {
        Funcionario f = new Funcionario();
        f.setNome(dto.nome());
        f.setCargo(dto.cargo());
        
        f.setSenha(passwordEncoder.encode(dto.senha()));
        
        f.setContato(new Contato(dto.emailContato(), dto.telefoneContato()));
        return FuncionarioResponseDTO.fromEntity(repository.save(f));
    }

    public FuncionarioResponseDTO atualizar(Long id, FuncionarioRequestDTO dto) {
        Funcionario f = repository.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        f.setNome(dto.nome());
        f.setCargo(dto.cargo());
        
        f.setSenha(passwordEncoder.encode(dto.senha()));
        
        f.setContato(new Contato(dto.emailContato(), dto.telefoneContato()));
        return FuncionarioResponseDTO.fromEntity(repository.save(f));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}