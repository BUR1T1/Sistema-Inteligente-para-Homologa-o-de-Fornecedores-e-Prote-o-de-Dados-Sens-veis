package com.processador.api.Service;

import com.processador.api.Dto.CepResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CepService {

    private final RestTemplate restTemplate;

    public CepService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    public CepResponse buscaCep(String cep){
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        return restTemplate.getForObject(url, CepResponse.class);
    }

}
