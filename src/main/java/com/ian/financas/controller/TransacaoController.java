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

    @GetMapping("/transacoes/{id}")
    public Transacao buscarTransacao(@PathVariable int id){
        Transacao transacao = service.buscarPorId(id);
        return transacao;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/transacoes")
    public Transacao salvarTransacao(@RequestBody Transacao transacao){
        transacao = service.salvar(transacao);
        return transacao;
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
