package com.ian.financas;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "API de Finanças Pessoais",
        version = "1.0",
        description = "API REST para registrar e consultar receitas e despesas pessoais. Permite criar, listar, atualizar e remover transações, com validação de regras de negócio"
))
public class FinancasApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinancasApplication.class, args);
	}

}
