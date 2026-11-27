/*
 * Módulo: CRUD de Venda
 * Responsável pelo módulo (estudo, apresentação e manutenção): Agatha
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.controller;

import br.com.casadasopa.api.dto.VendaDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.service.VendaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {
    private final VendaService service;

    public VendaController(VendaService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<Venda>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venda> buscaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscaPorId(id));
    }

    @PostMapping
    public ResponseEntity<Venda> criar(@Valid @RequestBody VendaDto dto) {
        Venda novo = service.criar(dto);
        URI uri = URI.create("/vendas/" + novo.getIdVenda());
        return ResponseEntity.created(uri).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Venda> atualizar(@PathVariable Integer id, @Valid @RequestBody VendaDto dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
