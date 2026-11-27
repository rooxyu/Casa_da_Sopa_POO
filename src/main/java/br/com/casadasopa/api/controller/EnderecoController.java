/*
 * Módulo: CRUD de Endereço
 * Responsável pelo módulo (estudo, apresentação e manutenção): Anna Clara
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.controller;

import br.com.casadasopa.api.dto.EnderecoDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.service.EnderecoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {
    private final EnderecoService service;

    public EnderecoController(EnderecoService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<Endereco>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Endereco> buscaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscaPorId(id));
    }

    @PostMapping
    public ResponseEntity<Endereco> criar(@Valid @RequestBody EnderecoDto dto) {
        Endereco novo = service.criar(dto);
        URI uri = URI.create("/enderecos/" + novo.getIdEndereco());
        return ResponseEntity.created(uri).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Endereco> atualizar(@PathVariable Integer id, @Valid @RequestBody EnderecoDto dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
