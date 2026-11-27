/*
 * Módulo: CRUD de Produto
 * Responsável pelo módulo (estudo, apresentação e manutenção): Davi
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.dto;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public class ProdutoDto {
    @NotBlank @Size(max = 150)
    private String nome;

    @NotBlank @Size(max = 255)
    private String descricao;

    @NotNull @PositiveOrZero @Digits(integer = 8, fraction = 2)
    private BigDecimal precoUnitario;

    @NotNull @PositiveOrZero
    private Integer estoqueAtual = 0;

    @NotNull @PositiveOrZero
    private Integer estoqueMinimo = 0;

    @NotNull
    private Boolean isAtivo = true;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }

    public Integer getEstoqueAtual() { return estoqueAtual; }
    public void setEstoqueAtual(Integer estoqueAtual) { this.estoqueAtual = estoqueAtual; }

    public Integer getEstoqueMinimo() { return estoqueMinimo; }
    public void setEstoqueMinimo(Integer estoqueMinimo) { this.estoqueMinimo = estoqueMinimo; }

    public Boolean getIsAtivo() { return isAtivo; }
    public void setIsAtivo(Boolean isAtivo) { this.isAtivo = isAtivo; }
}
