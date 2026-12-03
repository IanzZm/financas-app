package com.ian.financas;

import com.ian.financas.exception.TransacaoNaoEncontradaException;
import com.ian.financas.model.CategoriaTransacao;
import com.ian.financas.model.TipoTransacao;
import com.ian.financas.model.Transacao;
import com.ian.financas.service.TransacaoService;
import com.ian.financas.view.Visualizador;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;


@Transactional
@SpringBootTest
class FinancasApplicationTests {

    @Autowired
    private TransacaoService service;

    @Test
    void contextLoads() {
    }

    @Test
    void deveListarTodas() {
        List<Transacao> todas = service.listarTodas();
        Visualizador.relatorio(todas);
    }


    @Test
    void deveSalvarTransacao() {
        Transacao transacao = new Transacao("Teste", new BigDecimal("1999.91"), TipoTransacao.DESPESA, LocalDate.now(), CategoriaTransacao.ALIMENTACAO);
        service.salvar(transacao);
        int id = transacao.getId();
        service.buscarPorId(id);
    }

    @Test
    void naoDeveSalvarValorNegativo() {
        Transacao transacaoNegativa = new Transacao("Erro", new BigDecimal("-50"), TipoTransacao.DESPESA, LocalDate.now(), CategoriaTransacao.ALIMENTACAO);
        assertThrows(IllegalArgumentException.class, () -> {
            service.salvar(transacaoNegativa);
        });
    }

    @Test
    void deveBuscarPorId() {
        Transacao transacao = new Transacao("Teste", new BigDecimal("1999.91"), TipoTransacao.DESPESA, LocalDate.now(), CategoriaTransacao.ALIMENTACAO);
        service.salvar(transacao);
        int id = transacao.getId();
        Transacao busca = service.buscarPorId(id);
        System.out.println(busca);
    }

    @Test
    void naoDeveBuscarIdInexistente() {
        assertThrows(TransacaoNaoEncontradaException.class, () -> {
            service.buscarPorId(99999);
        });
    }

    @Test
    void deveRemoverPorId() {
        Transacao transacao = new Transacao("Teste", new BigDecimal("1999.91"), TipoTransacao.DESPESA, LocalDate.now(), CategoriaTransacao.ALIMENTACAO);
        service.salvar(transacao);
        int id = transacao.getId();
        service.removerPorId(id);
        assertThrows(TransacaoNaoEncontradaException.class, () -> {
            service.buscarPorId(id);
        });

    }
}
