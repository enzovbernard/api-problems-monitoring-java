package br.com.fiap.problems_monitoring.controller;

import br.com.fiap.problems_monitoring.dto.AlertaRequestDTO;
import br.com.fiap.problems_monitoring.dto.AlertaResponseDTO;
import br.com.fiap.problems_monitoring.service.AlertaService;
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
@RequestMapping("/api/alertas")
@Tag(name = "6. Alertas", description = "Histórico de incidentes e criticidade")
public class AlertaController {

    @Autowired
    private AlertaService service;

    @GetMapping
    @Operation(summary = "Listar todos os alertas")
    public List<AlertaResponseDTO> listarTodos() {
        List<AlertaResponseDTO> lista = service.listarTodos();
        for (AlertaResponseDTO dto : lista) {
            dto.add(linkTo(methodOn(AlertaController.class).buscarPorId(dto.getId())).withSelfRel());
        }
        return lista;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar alerta por ID")
    public ResponseEntity<AlertaResponseDTO> buscarPorId(@PathVariable Long id) {
        AlertaResponseDTO dto = service.buscarPorId(id);
        dto.add(linkTo(methodOn(AlertaController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    @Operation(summary = "Cadastrar um novo alerta")
    public ResponseEntity<AlertaResponseDTO> cadastrar(@RequestBody @Valid AlertaRequestDTO request) {
        AlertaResponseDTO salvo = service.salvar(request);
        salvo.add(linkTo(methodOn(AlertaController.class).buscarPorId(salvo.getId())).withSelfRel());
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um alerta")
    public ResponseEntity<AlertaResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid AlertaRequestDTO request) {
        AlertaResponseDTO atualizado = service.atualizar(id, request);
        atualizado.add(linkTo(methodOn(AlertaController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar alerta")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}