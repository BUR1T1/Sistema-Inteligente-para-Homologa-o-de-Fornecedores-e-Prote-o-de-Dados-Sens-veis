package com.processador.api.Dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FornecedorDto {
    private String razaoSocial;
    private String cnpj;
    private String cep;
    private String logradouro;
    private String statusCnpj;
    private String statusCep;
    private String logradouroCorrigido;
    private String bairroCorrigido;
    private String cidadeCorrigida;
    private String ufCorrigida;

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getStatusCnpj() {
        return statusCnpj;
    }

    public void setStatusCnpj(String statusCnpj) {
        this.statusCnpj = statusCnpj;
    }

    public String getStatusCep() {
        return statusCep;
    }

    public void setStatusCep(String statusCep) {
        this.statusCep = statusCep;
    }

    public String getLogradouroCorrigido() {
        return logradouroCorrigido;
    }

    public void setLogradouroCorrigido(String logradouroCorrigido) {
        this.logradouroCorrigido = logradouroCorrigido;
    }

    public String getBairroCorrigido() {
        return bairroCorrigido;
    }

    public void setBairroCorrigido(String bairroCorrigido) {
        this.bairroCorrigido = bairroCorrigido;
    }

    public String getCidadeCorrigida() {
        return cidadeCorrigida;
    }

    public void setCidadeCorrigida(String cidadeCorrigida) {
        this.cidadeCorrigida = cidadeCorrigida;
    }

    public String getUfCorrigida() {
        return ufCorrigida;
    }

    public void setUfCorrigida(String ufCorrigida) {
        this.ufCorrigida = ufCorrigida;
    }
}
