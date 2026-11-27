/*
 * Módulo: CRUD de Endereço
 * Responsável pelo módulo (estudo, apresentação e manutenção): Anna Clara
 * Atribuição de responsabilidade; não indica autoria original.
 */

package br.com.casadasopa.api.dto;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;

public class EnderecoDto {
    @NotBlank @Size(max = 50)
    private String cidade;

    @NotBlank @Size(max = 50)
    private String bairro;

    @NotBlank @Size(max = 100)
    private String nomeLogradouro;

    @NotBlank @Size(max = 20)
    private String tipoLogradouro;

    @NotBlank @Pattern(regexp = "[0-9]{8}")
    private String cep;

    @NotNull
    private Boolean isAtivo = true;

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
