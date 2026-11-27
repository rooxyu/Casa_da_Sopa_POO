/*
 * Módulo: CRUD de Venda
 * Responsável pelo módulo (estudo, apresentação e manutenção): Agatha
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.dto;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class VendaDto {
    @NotNull
    private LocalDateTime dataVenda;

    @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2)
    private BigDecimal valorTotal;

    @NotBlank @Size(max = 30)
    private String formaPagamento;

    @NotBlank @Pattern(regexp = "em_aberto|confirmado|entregue|cancelado")
    private String status = "em_aberto";

    @Size(max = 255)
    private String observacao;

    @NotNull @Positive
    private Integer idCliente;

    @NotNull @Positive
    private Integer idUsuario;

    @NotNull @Positive
    private Integer idEndereco;

    private LocalDateTime dataPagamento;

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
