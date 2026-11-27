/*
 * Módulo: CRUD de Cliente
 * Responsável pelo módulo (estudo, apresentação e manutenção): Ana Vitória
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.dto;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ClienteDto {
    @NotBlank @Size(max = 150)
    private String nome;

    @NotBlank @Size(max = 20)
    private String telefone;

    @NotNull
    private Boolean isAtivo = true;

    @NotNull @Positive
    private Integer idUsuario;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public Boolean getIsAtivo() { return isAtivo; }
    public void setIsAtivo(Boolean isAtivo) { this.isAtivo = isAtivo; }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
}
