package br.com.fiap.problems_monitoring.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.problems_monitoring.dto.TipoAlertaRequestDTO;
import br.com.fiap.problems_monitoring.dto.TipoAlertaResponseDTO;
import br.com.fiap.problems_monitoring.service.TipoAlertaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tipos-alerta")
@Tag(name = "5. Tipos de Alerta", description = "Cadastro de categorias e níveis de criticidade dos alertas")
public class TipoAlertaController {

    @Autowired
    private TipoAlertaService service;

    @GetMapping
    @Operation(summary = "Listar todos os tipos de alerta")
    public List<TipoAlertaResponseDTO> listarTodos() {
        List<TipoAlertaResponseDTO> lista = service.listarTodos();
        for (TipoAlertaResponseDTO dto : lista) {
            dto.add(linkTo(methodOn(TipoAlertaController.class).buscarPorId(dto.getId())).withSelfRel());
        }
        return lista;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tipo de alerta por ID")
    public ResponseEntity<TipoAlertaResponseDTO> buscarPorId(@PathVariable Long id) {
        TipoAlertaResponseDTO dto = service.buscarPorId(id);
        dto.add(linkTo(methodOn(TipoAlertaController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    @Operation(summary = "Cadastrar novo tipo de alerta")
    public ResponseEntity<TipoAlertaResponseDTO> cadastrar(@RequestBody @Valid TipoAlertaRequestDTO request) {
        TipoAlertaResponseDTO salvo = service.salvar(request);
        salvo.add(linkTo(methodOn(TipoAlertaController.class).buscarPorId(salvo.getId())).withSelfRel());
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar tipo de alerta")
    public ResponseEntity<TipoAlertaResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid TipoAlertaRequestDTO request) {
        TipoAlertaResponseDTO atualizado = service.atualizar(id, request);
        atualizado.add(linkTo(methodOn(TipoAlertaController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar tipo de alerta")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}