/*
 * Módulo: CRUD de Usuário
 * Responsável pelo módulo (estudo, apresentação e manutenção): João Pedro
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.controller;

import br.com.casadasopa.api.dto.UsuarioDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscaPorId(id));
    }

    @PostMapping
    public ResponseEntity<Usuario> criar(@Valid @RequestBody UsuarioDto dto) {
        Usuario novo = service.criar(dto);
        URI uri = URI.create("/usuarios/" + novo.getIdUsuario());
        return ResponseEntity.created(uri).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Integer id, @Valid @RequestBody UsuarioDto dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
