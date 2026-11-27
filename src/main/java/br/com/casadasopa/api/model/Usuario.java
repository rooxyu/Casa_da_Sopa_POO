/*
 * Módulo: CRUD de Usuário
 * Responsável pelo módulo (estudo, apresentação e manutenção): João Pedro
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;

@Entity
@Table(name = "Usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idUsuario", nullable = false)
    private Integer idUsuario;

    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @Column(name = "email", nullable = false, length = 255, unique = true)
    private String email;

    @Column(name = "telefone", nullable = false, length = 20, unique = true)
    private String telefone;

    @JsonIgnore
    @Column(name = "senha", nullable = false, length = 150)
    private String senha;

    @Column(name = "cargo", nullable = false, length = 40)
    private String cargo;

    @Column(name = "comissao", nullable = true, precision = 5, scale = 2)
    private BigDecimal comissao;

    @Column(name = "isAtivo", nullable = false)
    private Boolean isAtivo;

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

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
