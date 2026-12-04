# Finanças App — API de Finanças Pessoais

API REST para registrar e consultar receitas e despesas pessoais, organizadas por tipo e categoria.

> Projeto de estudo, em desenvolvimento. Está sendo construído aos poucos, uma versão de cada vez, para praticar desenvolvimento back-end com Java: começou como um CRUD em memória, passou por JDBC puro e Hibernate/JPA, e hoje é uma API REST com Spring Boot.

## Tecnologias

- Java 17
- Spring Boot 4 (Spring Web MVC + Spring Data JPA / Hibernate)
- MySQL 8
- Maven
- JUnit 5
- Swagger / OpenAPI (springdoc-openapi)

## Arquitetura

O código é organizado em camadas, cada uma com uma responsabilidade:

| Pacote        | Responsabilidade                                                        |
|---------------|-------------------------------------------------------------------------|
| `controller`  | Recebe as requisições HTTP e devolve as respostas em JSON               |
| `service`     | Regras de negócio (ex.: o valor de uma transação não pode ser negativo) |
| `repository`  | Acesso ao banco de dados com Spring Data JPA                            |
| `model`       | Entidade `Transacao` e os enums `TipoTransacao` e `CategoriaTransacao`  |
| `exception`   | Erros próprios e tratamento centralizado de erros da API                |

As dependências são recebidas pelo construtor (injeção de dependência).

## Endpoints

| Método | Endpoint            | Descrição                    | Sucesso          |
|--------|---------------------|------------------------------|------------------|
| GET    | `/transacoes`       | Lista todas as transações    | `200 OK`         |
| POST   | `/transacoes`       | Cria uma transação           | `201 Created`    |
| PUT    | `/transacoes/{id}`  | Atualiza uma transação       | `200 OK`         |
| DELETE | `/transacoes/{id}`  | Remove uma transação         | `204 No Content` |

Erros tratados:

- `400 Bad Request`: dados inválidos (ex.: valor negativo, tipo ou categoria inexistente)
- `404 Not Found`: transação não encontrada

Exemplo de corpo para criar ou atualizar uma transação:

```json
{
  "nome": "Mercado",
  "valor": 150.00,
  "tipo": "DESPESA",
  "data": "2026-12-01",
  "categoria": "ALIMENTACAO"
}
```

- `tipo`: `RECEITA` ou `DESPESA`
- `categoria`: `ALIMENTACAO`, `ESPORTE`, `SAUDE` ou `TRANSPORTE`

## Documentação interativa (Swagger)

Com a aplicação rodando, a documentação fica em:

```
http://localhost:8080/swagger-ui/index.html
```

Nela dá para ver todos os endpoints e testar cada um direto pelo navegador.

## Como rodar

1. Crie um banco MySQL chamado `financas` com a tabela `transacao` (colunas: `id` auto incremento, `nome`, `valor`, `tipo`, `data_transacao` e `categoria`).
2. Defina as variáveis de ambiente de conexão (os valores reais ficam só na sua máquina, nunca no código):

   | Variável      | Exemplo                                  |
   |---------------|------------------------------------------|
   | `DB_URL`      | `jdbc:mysql://localhost:3306/financas`   |
   | `DB_USER`     | usuário do seu banco                     |
   | `DB_PASSWORD` | senha do seu banco                       |

3. Execute a classe `FinancasApplication`. A API sobe em `http://localhost:8080`.

## Testes

Os testes usam `@SpringBootTest` com o banco real e `@Transactional`: cada teste cria os próprios dados e, no final, tudo é desfeito (rollback), sem deixar sujeira no banco.

Cobrem listagem, criação, validação de valor negativo, busca por id, id inexistente e remoção.

## Status

Em desenvolvimento.

- [x] CRUD em memória → JDBC → Hibernate/JPA → Spring Boot
- [x] API REST com status HTTP e tratamento de erros
- [x] Documentação com Swagger
- [ ] Interface web (front-end)
- [ ] Orçamentos por categoria
- [ ] Usuários e login
