package com.ian.financas;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class FinancasApplicationTests {

    @Autowired
    private TransacaoRepository repository;

    @Autowired
    private TransacaoService service;

    @Test
    void contextLoads() {
    }

    @Test
    void buscarTodos() {
        List<Transacao> todas = repository.findAll();
        Visualizador.relatorio(todas);
    }

    @Test
    void pegarClasse() {
        System.out.println(service.getClass());
    }

    @Test
    void buscarTodosService() {
        List<Transacao> lista = service.listaTransacoes();
        Visualizador.relatorio(lista);
    }

    @Test
    void salvarTransacao() {
        Transacao t1 = new Transacao("Teste", new BigDecimal("1999.91"), TipoTransacao.DESPESA, LocalDate.now(), CategoriaTransacao.ALIMENTACAO);

        service.salvarTransacao(t1);
    }

    @Test
    void naoDeveSalvarValorNegativo() {
        Transacao t1 = new Transacao("Erro", new BigDecimal("-50"), TipoTransacao.DESPESA, LocalDate.now(), CategoriaTransacao.ALIMENTACAO);
        assertThrows(IllegalArgumentException.class, () -> {
            service.salvarTransacao(t1);
        });
    }

    @Test
    void apagarTrasacao(){
        service.deletarTransacao(32);
    }

    @Test
    void buscarTransacaoId(){
        Transacao transacao = service.buscarporId(30);
        System.out.println(transacao);
    }

    @Test
    void naoDeveBuscarPorId(){
        assertThrows(IllegalArgumentException.class, () ->{
            Transacao transacao = service.buscarporId(99999);}
                 );
        }
}

