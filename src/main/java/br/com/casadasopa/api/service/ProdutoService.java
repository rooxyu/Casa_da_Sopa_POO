/*
 * Módulo: CRUD de Produto
 * Responsável pelo módulo (estudo, apresentação e manutenção): Davi
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.service;

import br.com.casadasopa.api.dto.ProdutoDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Produto> listar() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Produto buscaPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
    }

    public Produto criar(ProdutoDto dto) {
        Produto entidade = new Produto();
        preencher(entidade, dto);
        // flush faz erros de unicidade serem devolvidos nesta requisição.
        return repository.saveAndFlush(entidade);
    }

    public Produto atualizar(Integer id, ProdutoDto dto) {
        Produto entidade = buscaPorId(id);
        preencher(entidade, dto);
        entidade.setIdProduto(id);
        return repository.saveAndFlush(entidade);
    }

    public void remover(Integer id) {
        repository.delete(buscaPorId(id));
        repository.flush();
    }

    private void preencher(Produto entidade, ProdutoDto dto) {
        entidade.setNome(dto.getNome());
        entidade.setDescricao(dto.getDescricao());
        entidade.setPrecoUnitario(dto.getPrecoUnitario());
        entidade.setEstoqueAtual(dto.getEstoqueAtual());
        entidade.setEstoqueMinimo(dto.getEstoqueMinimo());
        entidade.setIsAtivo(dto.getIsAtivo());
    }
}
