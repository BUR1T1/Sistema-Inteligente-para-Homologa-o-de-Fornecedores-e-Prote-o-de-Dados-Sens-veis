package com.processador.api.Controller;

import com.processador.api.Dto.CepResponse;
import com.processador.api.Service.CepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cep")
public class CepController {

    @Autowired
    private CepService cepService;

    @GetMapping("/validarCep/{cep}")
    public ResponseEntity<CepResponse> chamaCep(@PathVariable String cep) {
        CepResponse respostaCep = cepService.buscaCep(cep);
        return ResponseEntity.ok(respostaCep);
    }
}
