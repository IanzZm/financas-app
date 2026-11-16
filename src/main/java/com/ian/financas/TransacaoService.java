package com.ian.financas;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransacaoService {
    private TransacaoRepository repository;

    TransacaoService(TransacaoRepository repository){
        this.repository = repository;
    }

    public List<Transacao> listaTransacoes() {
        List<Transacao> todas = repository.findAll();
        return todas;
    }

    public void salvarTransacao(Transacao transacao){
        BigDecimal valor =transacao.getValor();
        BigDecimal zero = new BigDecimal("0");
        if (valor.compareTo(zero) < 0){
            throw new IllegalArgumentException("VALOR MENOR QUE ZERO");
        }
        repository.save(transacao);
    }

    public void deletarTransacao(int id){
        repository.deleteById(id);
    }

    public Transacao buscarporId(int id ){
        Transacao transacao = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Id não encontrado"));
        return transacao;
    }
}
