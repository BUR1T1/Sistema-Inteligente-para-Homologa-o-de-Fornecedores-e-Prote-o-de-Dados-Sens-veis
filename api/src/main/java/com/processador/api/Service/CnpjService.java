package com.processador.api.Service;

import com.processador.api.Dto.CnpjResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CnpjService {

    private final RestTemplate restTemplate;

    public CnpjService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public CnpjResponse buscarCnpj(String cnpj){
        String url = "https://brasilapi.com.br/api/cnpj/v1/" + cnpj;
        return restTemplate.getForObject(url, CnpjResponse.class);
    }
}
