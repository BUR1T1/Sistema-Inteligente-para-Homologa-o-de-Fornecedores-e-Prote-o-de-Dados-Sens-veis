package com.processador.api.Models;


import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

@Entity
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Id id;

    @ManyToOne
    @JoinColumn (name = "lote_id")
    private Lote lote;

    private String razaoSocial;
    private String cnpj;
    private String cep;
    private String logradouroCorrigido;
    private String cidade;
    private String uf;
    private String statusCnpj;
    private String statusCep;



    public Lote getLote() {
        return lote;
    }

    public void setLote(Lote lote) {
        this.lote = lote;
    }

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

    public String getLogradouroCorrigido() {
        return logradouroCorrigido;
    }

    public void setLogradouroCorrigido(String logradouroCorrigido) {
        this.logradouroCorrigido = logradouroCorrigido;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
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
}
