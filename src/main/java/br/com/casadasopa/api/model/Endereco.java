/*
 * Módulo: CRUD de Endereço
 * Responsável pelo módulo (estudo, apresentação e manutenção): Anna Clara
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Endereco")
public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEndereco", nullable = false)
    private Integer idEndereco;

    @Column(name = "cidade", nullable = false, length = 50)
    private String cidade;

    @Column(name = "bairro", nullable = false, length = 50)
    private String bairro;

    @Column(name = "nomeLogradouro", nullable = false, length = 100)
    private String nomeLogradouro;

    @Column(name = "tipoLogradouro", nullable = false, length = 20)
    private String tipoLogradouro;

    @Column(name = "cep", nullable = false, length = 8)
    private String cep;

    @Column(name = "isAtivo", nullable = false)
    private Boolean isAtivo;

    public Integer getIdEndereco() { return idEndereco; }
    public void setIdEndereco(Integer idEndereco) { this.idEndereco = idEndereco; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getNomeLogradouro() { return nomeLogradouro; }
    public void setNomeLogradouro(String nomeLogradouro) { this.nomeLogradouro = nomeLogradouro; }

    public String getTipoLogradouro() { return tipoLogradouro; }
    public void setTipoLogradouro(String tipoLogradouro) { this.tipoLogradouro = tipoLogradouro; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public Boolean getIsAtivo() { return isAtivo; }
    public void setIsAtivo(Boolean isAtivo) { this.isAtivo = isAtivo; }
}
