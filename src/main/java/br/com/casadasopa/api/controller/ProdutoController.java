/*
 * Módulo: CRUD de Produto
 * Responsável pelo módulo (estudo, apresentação e manutenção): Davi
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.controller;

import br.com.casadasopa.api.dto.ProdutoDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;

    public ProdutoController(ProdutoService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<Produto>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscaPorId(id));
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody ProdutoDto dto) {
        Produto novo = service.criar(dto);
        URI uri = URI.create("/produtos/" + novo.getIdProduto());
        return ResponseEntity.created(uri).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Integer id, @Valid @RequestBody ProdutoDto dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
