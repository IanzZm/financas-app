# Finanças App

Gerenciador de finanças pessoais para registrar receitas e despesas, organizar por categoria e acompanhar para onde o dinheiro vai.

> Projeto de estudo, em desenvolvimento. Está sendo construído aos poucos, uma versão de cada vez, para praticar desenvolvimento back-end com Java.

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- Maven

## Como rodar

1. Crie um banco MySQL chamado `financas` com a tabela `transacao`.
2. Defina as variáveis de ambiente de conexão (os valores reais ficam só na sua máquina, nunca no código):

   | Variável      | Exemplo                                  |
   |---------------|------------------------------------------|
   | `DB_URL`      | `jdbc:mysql://localhost:3306/financas`   |
   | `DB_USER`     | usuário do seu banco                     |
   | `DB_PASSWORD` | senha do seu banco                       |

3. Execute a classe `FinancasApplication`.

## Status

Em construção. As próximas etapas incluem a API REST e a interface web.
