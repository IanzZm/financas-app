package com.ian.financas.controller;

import com.ian.financas.model.Transacao;
import com.ian.financas.service.TransacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/transacoes")
    public void salvarTransacao(@RequestBody Transacao transacao){
        service.salvar(transacao);
    }

    @PutMapping("/transacoes/{id}")
    public void atualizarTransacao(@PathVariable int id, @RequestBody Transacao transacao){
        service.atualizarTransacao(id, transacao);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/transacoes/{id}")
    public void deletarTransacao(@PathVariable int id){
        service.removerPorId(id);
    }


}
