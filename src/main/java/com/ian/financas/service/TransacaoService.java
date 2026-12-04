package com.ian.financas.service;

import com.ian.financas.exception.TransacaoNaoEncontradaException;
import com.ian.financas.model.Transacao;
import com.ian.financas.repository.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransacaoService {
    private TransacaoRepository repository;

    TransacaoService(TransacaoRepository repository) {
        this.repository = repository;
    }

    public List<Transacao> listarTodas() {
        List<Transacao> todas = repository.findAll();
        return todas;
    }

    public Transacao salvar(Transacao transacao) {
        BigDecimal valor = transacao.getValor();
        BigDecimal zero = new BigDecimal("0");
        if (valor.compareTo(zero) < 0) {
            throw new IllegalArgumentException("O valor da transação não pode ser negativo.");
        }

        return repository.save(transacao);
    }

    public Transacao buscarPorId(int id) {
        Transacao transacao = repository.findById(id)
                .orElseThrow(() -> new TransacaoNaoEncontradaException("Transação não encontrada. Id: " + id));
        return transacao;
    }

    public void removerPorId(int id) {
        repository.deleteById(id);
    }

    public void atualizarTransacao(int id, Transacao novaTransacao) {
        Transacao transacao = buscarPorId(id);
        transacao.setNome(novaTransacao.getNome());
        transacao.setValor(novaTransacao.getValor());
        transacao.setTipo(novaTransacao.getTipo());
        transacao.setData(novaTransacao.getData());
        transacao.setCategoria(novaTransacao.getCategoria());
        salvar(transacao);
    }
}
