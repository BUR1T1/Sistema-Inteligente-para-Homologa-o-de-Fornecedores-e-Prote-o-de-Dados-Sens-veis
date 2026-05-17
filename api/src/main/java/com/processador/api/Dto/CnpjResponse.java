package com.processador.api.Dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CnpjResponse {
    private String cnpj;
    private String razao_social;
    private Boolean descricao_situacao_cadastral;


    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazao_social() {
        return razao_social;
    }

    public void setRazao_social(String razao_social) {
        this.razao_social = razao_social;
    }

    public Boolean getDescricao_situacao_cadastral() {
        return descricao_situacao_cadastral;
    }

    public void setDescricao_situacao_cadastral(Boolean descricao_situacao_cadastral) {
        this.descricao_situacao_cadastral = descricao_situacao_cadastral;
    }
}