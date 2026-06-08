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
import br.com.fiap.problems_monitoring.dto.ManutencaoRequestDTO;
import br.com.fiap.problems_monitoring.dto.ManutencaoResponseDTO;
import br.com.fiap.problems_monitoring.service.ManutencaoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/manutencoes")
@Tag(name = "7. Manutenções", description = "Ordens de serviço para correção de problemas")
public class ManutencaoController {

    @Autowired
    private ManutencaoService service;

    @GetMapping
    public List<ManutencaoResponseDTO> listarTodos() {
        List<ManutencaoResponseDTO> lista = service.listarTodos();
        for (ManutencaoResponseDTO dto : lista) {
            dto.add(linkTo(methodOn(ManutencaoController.class).buscarPorId(dto.getId())).withSelfRel());
        }
        return lista;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ManutencaoResponseDTO> buscarPorId(@PathVariable Long id) {
        ManutencaoResponseDTO dto = service.buscarPorId(id);
        dto.add(linkTo(methodOn(ManutencaoController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ManutencaoResponseDTO> cadastrar(@RequestBody @Valid ManutencaoRequestDTO request) {
        ManutencaoResponseDTO salvo = service.salvar(request);
        salvo.add(linkTo(methodOn(ManutencaoController.class).buscarPorId(salvo.getId())).withSelfRel());
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ManutencaoResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid ManutencaoRequestDTO request) {
        ManutencaoResponseDTO atualizado = service.atualizar(id, request);
        atualizado.add(linkTo(methodOn(ManutencaoController.class).buscarPorId(id)).withSelfRel());
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}