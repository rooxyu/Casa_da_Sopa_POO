/*
 * Módulo: CRUD de Cliente
 * Responsável pelo módulo (estudo, apresentação e manutenção): Ana Vitória
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.service;

import br.com.casadasopa.api.dto.ClienteDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Cliente> listar() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Cliente buscaPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
    }

    public Cliente criar(ClienteDto dto) {
        Cliente entidade = new Cliente();
        preencher(entidade, dto);
        // flush faz erros de unicidade serem devolvidos nesta requisição.
        return repository.saveAndFlush(entidade);
    }

    public Cliente atualizar(Integer id, ClienteDto dto) {
        Cliente entidade = buscaPorId(id);
        preencher(entidade, dto);
        entidade.setIdCliente(id);
        return repository.saveAndFlush(entidade);
    }

    public void remover(Integer id) {
        repository.delete(buscaPorId(id));
        repository.flush();
    }

    private void preencher(Cliente entidade, ClienteDto dto) {
        entidade.setNome(dto.getNome());
        entidade.setTelefone(dto.getTelefone());
        entidade.setIsAtivo(dto.getIsAtivo());
        entidade.setIdUsuario(dto.getIdUsuario());
    }
}
