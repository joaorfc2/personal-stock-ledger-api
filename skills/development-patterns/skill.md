## Objetivo

Você é deverá desenvolver uma API Java utilizando o Spring Boot que permita que o usuário faça o gerenciamento de compra e venda de ações.

O usuário poderá informar o nome da ação, a quantidade de ações compradas ou vendidas, o montante total de compra e venda e a data da transação. A API deverá permitir que o usuário registre novas transações e consulte o histórico de transações.

## Desenvolvimento

- A API deve ser desenvolvida em Java utilizando o framework Spring Boot.
- A API deve expor endpoints RESTful para permitir que o usuário registre novas transações e consulte o histórico de transações.
- A API deve possuir uma documentação Swagger acessível.

## Regras de Negócio

  - Um endpoint POST `v1/operacoes` para registrar uma nova transação. O corpo da requisição deve conter:
    - `nomeAtivo`: Nome da ação (String)
    - `quantidade`: Quantidade de ações (Integer)
    - `totalMontante`: Montante total da transação (Double)
    - `dataTransacao`: Data da transação (Date)
    - `tipoTransacao`: Tipo da transação (String) - "COMPRA" ou "VENDA"
    
  - Um endpoint GET `v1/operacoes` para consultar o histórico de transações dentro de um período de forma detalhada. Utilize uma lista para trazer todas as transações registradas, incluindo o nome da ação, quantidade, montante total, data e tipo de transação. Nesse endoint os dados de entrada devem ser:
    - `dataInicio`: Data de início do período (Date) - Obrigatório
    - `dataFim`: Data de fim do período (Date) - Obrigatório
    - 'tipoTransacao': Tipo da transação (String) - "COMPRA" ou "VENDA" se não informado essa informação, o endpoint deverá trazer todas as transações registradas no período.

  - Um endoint GET `v1/operacoes/resumo` que irá trazer de forma consolidada (somada) o total de compras e vendas realizadas dentro de um período. Nesse endoint os dados de entrada devem ser:
    - `dataInicio`: Data de início do período (Date) - Obrigatório
    - `dataFim`: Data de fim do período (Date) - Obrigatório
    - 'tipoTransacao': Tipo da transação (String) - "COMPRA" ou "VENDA" se não informado essa informação, o endpoint deverá trazer todas as transações registradas no período.

# Regras de Desenvolvimento

- utilize um gitignore para não versionar arquivos desnecessários como: .idea, target, .mvn, .settings, .classpath, .project, .factorypath, .vscode, .DS_Store
- use o banco H2 DataBase para persistência de dados. Faça configuração e todos os imports de dependências no (pom, application.properties) necessários para que a aplicação funcione corretamente.
- Evite comentários no código, a não ser que seja extremamente necessário.
- Faça o desenvolvimento utilizando essa esttrutura:
  ├── controller
  │       ├── service
  │       ├── repository
  │       ├── entity
  │       ├── dto
  │       ├── config
  │       └── exception