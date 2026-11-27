/*
 * Módulo: CRUD de Venda
 * Responsável pelo módulo (estudo, apresentação e manutenção): Agatha
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Vendas")
public class Venda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idVenda", nullable = false)
    private Integer idVenda;

    @Column(name = "dataVenda", nullable = false)
    private LocalDateTime dataVenda;

    @Column(name = "valorTotal", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;

    @Column(name = "formaPagamento", nullable = false, length = 30)
    private String formaPagamento;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    @Column(name = "observacao", nullable = true, length = 255)
    private String observacao;

    @Column(name = "idCliente", nullable = false)
    private Integer idCliente;

    @Column(name = "idUsuario", nullable = false)
    private Integer idUsuario;

    @Column(name = "idEndereco", nullable = false)
    private Integer idEndereco;

    @Column(name = "dataPagamento", nullable = true)
    private LocalDateTime dataPagamento;

    public Integer getIdVenda() { return idVenda; }
    public void setIdVenda(Integer idVenda) { this.idVenda = idVenda; }

    public LocalDateTime getDataVenda() { return dataVenda; }
    public void setDataVenda(LocalDateTime dataVenda) { this.dataVenda = dataVenda; }

    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }

    public String getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento) { this.formaPagamento = formaPagamento; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public Integer getIdEndereco() { return idEndereco; }
    public void setIdEndereco(Integer idEndereco) { this.idEndereco = idEndereco; }

    public LocalDateTime getDataPagamento() { return dataPagamento; }
    public void setDataPagamento(LocalDateTime dataPagamento) { this.dataPagamento = dataPagamento; }
}
