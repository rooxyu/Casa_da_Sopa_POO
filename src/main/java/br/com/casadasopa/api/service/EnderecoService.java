/*
 * Módulo: CRUD de Endereço
 * Responsável pelo módulo (estudo, apresentação e manutenção): Anna Clara
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.service;

import br.com.casadasopa.api.dto.EnderecoDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.repository.EnderecoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class EnderecoService {
    private final EnderecoRepository repository;

    public EnderecoService(EnderecoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Endereco> listar() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Endereco buscaPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
    }

    public Endereco criar(EnderecoDto dto) {
        Endereco entidade = new Endereco();
        preencher(entidade, dto);
        // flush faz erros de unicidade serem devolvidos nesta requisição.
        return repository.saveAndFlush(entidade);
    }

    public Endereco atualizar(Integer id, EnderecoDto dto) {
        Endereco entidade = buscaPorId(id);
        preencher(entidade, dto);
        entidade.setIdEndereco(id);
        return repository.saveAndFlush(entidade);
    }

    public void remover(Integer id) {
        repository.delete(buscaPorId(id));
        repository.flush();
    }

    private void preencher(Endereco entidade, EnderecoDto dto) {
        entidade.setCidade(dto.getCidade());
        entidade.setBairro(dto.getBairro());
        entidade.setNomeLogradouro(dto.getNomeLogradouro());
        entidade.setTipoLogradouro(dto.getTipoLogradouro());
        entidade.setCep(dto.getCep());
        entidade.setIsAtivo(dto.getIsAtivo());
    }
}
