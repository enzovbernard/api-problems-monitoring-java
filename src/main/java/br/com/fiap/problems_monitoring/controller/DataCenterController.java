package br.com.fiap.problems_monitoring.controller;

import br.com.fiap.problems_monitoring.dto.DataCenterRequestDTO;
import br.com.fiap.problems_monitoring.dto.DataCenterResponseDTO;
import br.com.fiap.problems_monitoring.service.DataCenterService;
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
@RequestMapping("/api/datacenters")
@Tag(name = "3. Data Centers", description = "Cadastro dos ambientes físicos monitorados")
public class DataCenterController {

    @Autowired
    private DataCenterService service;

    @GetMapping
    @Operation(summary = "Listar todos os Data Centers")
    public List<DataCenterResponseDTO> listarTodos() {
        List<DataCenterResponseDTO> lista = service.listarTodos();
        for (DataCenterResponseDTO dto : lista) {
            dto.add(linkTo(methodOn(DataCenterController.class).buscarPorId(dto.getId())).withSelfRel());
            dto.add(linkTo(methodOn(DataCenterController.class).listarTodos()).withRel("todos-datacenters"));
        }
        return lista;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Data Center por ID")
    public DataCenterResponseDTO buscarPorId(@PathVariable Long id) {
        DataCenterResponseDTO dto = service.buscarPorId(id);
        dto.add(linkTo(methodOn(DataCenterController.class).buscarPorId(id)).withSelfRel());
        dto.add(linkTo(methodOn(DataCenterController.class).listarTodos()).withRel("todos-datacenters"));
        return dto;
    }

    @PostMapping
    @Operation(summary = "Cadastrar um novo Data Center")
    public ResponseEntity<DataCenterResponseDTO> cadastrar(@RequestBody @Valid DataCenterRequestDTO request) {
        DataCenterResponseDTO salvo = service.salvar(request);
        salvo.add(linkTo(methodOn(DataCenterController.class).buscarPorId(salvo.getId())).withSelfRel());
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um Data Center existente")
    public ResponseEntity<DataCenterResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid DataCenterRequestDTO request) {
        DataCenterResponseDTO atualizado = service.atualizar(id, request);
        atualizado.add(linkTo(methodOn(DataCenterController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar um Data Center por ID")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}