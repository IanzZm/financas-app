package com.ian.financas;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class FinancasApplicationTests {

    @Autowired
    private TransacaoRepository repository;

	@Test
	void contextLoads() {
	}

    @Test
    void buscarTodos(){
        List<Transacao> todas = repository.findAll();
        Visualizador.relatorio(todas);
    }

}
