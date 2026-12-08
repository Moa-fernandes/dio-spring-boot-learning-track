# Desafio Spring AI - Entrega

## O que o projeto faz

API de orçamento que recebe comandos de voz, transcreve o áudio em texto, usa IA para identificar a intenção e executa funções reais, como criar e consultar transações financeiras.

## Como executar

1. Suba o banco com `docker compose up -d` dentro da pasta `05-spring-ai`.
2. Configure a chave de API da OpenAI na variável de ambiente indicada no README do módulo.
3. Execute com `.\gradlew.bat bootRun`.

## Melhoria implementada

Validação de regras de negócio no construtor de `Transaction`, que é o ponto de entrada de toda transação nova:

- A descrição não pode ser nula nem vazia.
- O valor deve ser maior que zero (em centavos).
- A categoria é obrigatória.

Assim, uma transação inválida é rejeitada antes de ser persistida, independentemente de ter vindo da API REST ou de uma chamada da IA via Tool Calling. A validação está no domínio, então não depende da camada de infraestrutura.

Arquivos alterados:

- `src/main/java/dio/budgeting/domain/Transaction.java`
- `src/test/java/dio/budgeting/domain/TransactionTest.java` (novo)

## Tecnologias

- Java 21
- Spring Boot
- Spring AI
- Gradle
- JUnit 5

## Como testar o fluxo principal

Execute os testes unitários do domínio:

    .\gradlew.bat test --tests "dio.budgeting.domain.TransactionTest"

## O que aprendi

- Regras de negócio devem ficar no domínio, e não espalhadas pelos controllers ou pelos casos de uso.
- Validar no construtor garante que nenhum caminho do sistema consiga criar uma transação inválida.
- Exceções de domínio com mensagens claras facilitam a leitura de erros tanto para pessoas quanto para a IA.
