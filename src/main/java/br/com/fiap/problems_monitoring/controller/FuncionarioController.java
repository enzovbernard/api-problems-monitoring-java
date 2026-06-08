package br.com.fiap.problems_monitoring.controller;

import br.com.fiap.problems_monitoring.dto.FuncionarioRequestDTO;
import br.com.fiap.problems_monitoring.dto.FuncionarioResponseDTO;
import br.com.fiap.problems_monitoring.service.FuncionarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/funcionarios")
@Tag(name = "2. Funcionários", description = "Cadastro e gerenciamento de operadores")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @GetMapping
    @Operation(summary = "Listar todos os funcionários")
    public List<FuncionarioResponseDTO> listarTodos() {
        List<FuncionarioResponseDTO> lista = service.listarTodos();
        for (FuncionarioResponseDTO dto : lista) {
            dto.add(linkTo(methodOn(FuncionarioController.class).buscarPorId(dto.getId())).withSelfRel());
        }
        return lista;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar funcionário por ID")
    public ResponseEntity<FuncionarioResponseDTO> buscarPorId(@PathVariable Long id) {
        FuncionarioResponseDTO dto = service.buscarPorId(id);
        dto.add(linkTo(methodOn(FuncionarioController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    @Operation(summary = "Cadastrar um novo funcionário")
    public ResponseEntity<FuncionarioResponseDTO> cadastrar(@RequestBody @Valid FuncionarioRequestDTO request) {
        FuncionarioResponseDTO salvo = service.salvar(request);
        salvo.add(linkTo(methodOn(FuncionarioController.class).buscarPorId(salvo.getId())).withSelfRel());
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um funcionário")
    public ResponseEntity<FuncionarioResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid FuncionarioRequestDTO request) {
        FuncionarioResponseDTO atualizado = service.atualizar(id, request);
        atualizado.add(linkTo(methodOn(FuncionarioController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar funcionário")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}