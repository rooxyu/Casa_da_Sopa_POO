/*
 * Módulo: CRUD de Venda
 * Responsável pelo módulo (estudo, apresentação e manutenção): Agatha
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.service;

import br.com.casadasopa.api.dto.VendaDto;
import br.com.casadasopa.api.model.*;
import br.com.casadasopa.api.repository.VendaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class VendaService {
    private final VendaRepository repository;

    public VendaService(VendaRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Venda> listar() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Venda buscaPorId(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
    }

    public Venda criar(VendaDto dto) {
        Venda entidade = new Venda();
        preencher(entidade, dto);
        // flush faz erros de unicidade serem devolvidos nesta requisição.
        return repository.saveAndFlush(entidade);
    }

    public Venda atualizar(Integer id, VendaDto dto) {
        Venda entidade = buscaPorId(id);
        preencher(entidade, dto);
        entidade.setIdVenda(id);
        return repository.saveAndFlush(entidade);
    }

    public void remover(Integer id) {
        repository.delete(buscaPorId(id));
        repository.flush();
    }

    private void preencher(Venda entidade, VendaDto dto) {
        entidade.setDataVenda(dto.getDataVenda());
        entidade.setValorTotal(dto.getValorTotal());
        entidade.setFormaPagamento(dto.getFormaPagamento());
        entidade.setStatus(dto.getStatus());
        entidade.setObservacao(dto.getObservacao());
        entidade.setIdCliente(dto.getIdCliente());
        entidade.setIdUsuario(dto.getIdUsuario());
        entidade.setIdEndereco(dto.getIdEndereco());
        entidade.setDataPagamento(dto.getDataPagamento());
    }
}
