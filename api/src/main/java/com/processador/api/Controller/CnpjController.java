package com.processador.api.Controller;

import com.processador.api.Dto.CnpjResponse;
import com.processador.api.Service.CnpjService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fornecedor")
public class CnpjController {

    @Autowired
    CnpjService cnpjService;

    @GetMapping("/{cnpj}")
    public ResponseEntity<CnpjResponse> buscarFornecedor(@PathVariable String cnpj){
        CnpjResponse reposta = cnpjService.buscarCnpj(cnpj);
        return ResponseEntity.ok(reposta);
    }
}
