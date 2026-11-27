/*
 * Módulo: CRUD de Usuário
 * Responsável pelo módulo (estudo, apresentação e manutenção): João Pedro
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.dto;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public class UsuarioDto {
    @NotBlank @Size(max = 150)
    private String nome;

    @NotBlank @Email @Size(max = 255)
    private String email;

    @NotBlank @Size(max = 20)
    private String telefone;

    @NotBlank @Size(min = 8, max = 72)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String senha;

    @NotBlank @Pattern(regexp = "administradora|vendedora")
    private String cargo;

    @DecimalMin("0") @DecimalMax("100") @Digits(integer = 3, fraction = 2)
    private BigDecimal comissao;

    @NotNull
    private Boolean isAtivo = true;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public BigDecimal getComissao() { return comissao; }
    public void setComissao(BigDecimal comissao) { this.comissao = comissao; }

    public Boolean getIsAtivo() { return isAtivo; }
    public void setIsAtivo(Boolean isAtivo) { this.isAtivo = isAtivo; }
}
