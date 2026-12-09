<<<<<<< HEAD
# Personal Stock Ledger API

API REST para registrar e consultar operações de compra e venda de ativos. Permite filtrar operações por período e tipo de transação, além de consultar um resumo dos montantes negociados.

## Stack

- Java 21
- Spring Boot 3.5.7
- Maven
- Spring Web, Spring Validation e Spring Data JPA
- Banco de dados H2 (persistido em arquivo local)
- springdoc OpenAPI 2.8.13 / Swagger UI

## Executar

Pré-requisitos: JDK 21 e Maven instalados.

```bash
mvn spring-boot:run
```

A aplicação fica disponível em `http://localhost:8080`. Para executar os testes:

```bash
mvn test
```

O banco H2 é criado em `./data/stock-ledger.mv.db`. A documentação interativa da API está em `http://localhost:8080/swagger-ui.html`; o documento OpenAPI está em `http://localhost:8080/v3/api-docs`.

## Endpoints

### `POST /v1/operacoes`

Registra uma operação e retorna os dados criados (`201 Created`).

Exemplo de corpo:

```json
{
  "nomeAtivo": "PETR4",
  "quantidade": 10,
  "totalMontante": 375.50,
  "dataTransacao": "2026-01-15",
  "tipoTransacao": "COMPRA"
}
```

`tipoTransacao` aceita `COMPRA` ou `VENDA`. Os campos são obrigatórios; `nomeAtivo` não pode ser vazio, `quantidade` deve ser positiva e `totalMontante` deve ser no mínimo `0.01`.

### `GET /v1/operacoes`

Consulta operações em um intervalo de datas, ordenadas por data e identificador.

Parâmetros obrigatórios: `dataInicio` e `dataFim` no formato `YYYY-MM-DD`. Parâmetro opcional: `tipoTransacao` (`COMPRA` ou `VENDA`).

Exemplo: `GET /v1/operacoes?dataInicio=2026-01-01&dataFim=2026-01-31&tipoTransacao=COMPRA`

### `GET /v1/operacoes/resumo`

Retorna os totais de compras e vendas no intervalo informado. Usa os mesmos parâmetros de consulta de operações: `dataInicio`, `dataFim` e, opcionalmente, `tipoTransacao`. Quando o tipo é filtrado, o total do outro tipo é retornado como zero.

Exemplo: `GET /v1/operacoes/resumo?dataInicio=2026-01-01&dataFim=2026-01-31`

As consultas aceitam as datas inicial e final inclusivamente; `dataInicio` não pode ser posterior a `dataFim`.
=======
# personal-stock-ledger-api
Projeto API Rest para gerenciamento de operações de compra e venda 
>>>>>>> origin/main
