package br.com.fiap.problems_monitoring.controller;

import br.com.fiap.problems_monitoring.dto.SensorRequestDTO;
import br.com.fiap.problems_monitoring.dto.SensorResponseDTO;
import br.com.fiap.problems_monitoring.service.SensorService;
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
@RequestMapping("/api/sensores")
@Tag(name = "4. Sensores", description = "Mapeamento e status dos sensores de telemetria")
public class SensorController {

    @Autowired
    private SensorService service;

    @GetMapping
    @Operation(summary = "Listar todos os sensores")
    public List<SensorResponseDTO> listarTodos() {
        List<SensorResponseDTO> lista = service.listarTodos();
        for (SensorResponseDTO dto : lista) {
            dto.add(linkTo(methodOn(SensorController.class).buscarPorId(dto.getId())).withSelfRel());
        }
        return lista;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar sensor por ID")
    public ResponseEntity<SensorResponseDTO> buscarPorId(@PathVariable Long id) {
        SensorResponseDTO dto = service.buscarPorId(id);
        dto.add(linkTo(methodOn(SensorController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    @Operation(summary = "Cadastrar um novo sensor")
    public ResponseEntity<SensorResponseDTO> cadastrar(@RequestBody @Valid SensorRequestDTO request) {
        SensorResponseDTO salvo = service.salvar(request);
        salvo.add(linkTo(methodOn(SensorController.class).buscarPorId(salvo.getId())).withSelfRel());
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um sensor")
    public ResponseEntity<SensorResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid SensorRequestDTO request) {
        SensorResponseDTO atualizado = service.atualizar(id, request);
        atualizado.add(linkTo(methodOn(SensorController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar sensor")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}