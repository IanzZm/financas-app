package com.ian.financas.controller;

import com.ian.financas.model.Transacao;
import com.ian.financas.service.TransacaoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TransacaoController {
    private TransacaoService service;

    TransacaoController(TransacaoService service){
        this.service = service;
    }

    @GetMapping("/transacoes")
    public List<Transacao> listaTransacoes(){
        return service.listarTodas();
    }


}
