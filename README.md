# Baozi Store — API REST

Projeto da atividade de Desenvolvimento Web Back-End. Cliente de exemplo: `Eric5265762`.

## Executar

Pré-requisitos: Java 17+ e Maven 3.9+. Na pasta do projeto:

```bash
mvn spring-boot:run
```

A API fica em `http://localhost:8080`. O banco H2 é criado em memória.

## Exemplos para o Postman

`POST /clientes`
```json
{"nome":"Eric5265762","clienteDesde":"2026-11-30"}
```

`POST /produtos`
```json
{"nome":"Baozi Tradicional","preco":8.50,"estoque":true}
```

`POST /pedidos`
```json
{"clienteId":1,"produtoId":1,"quantidade":4}
```

Também testar `GET /clientes`, `GET /clientes/1`, `DELETE /clientes/1` e os equivalentes de produtos e pedidos.

## Entidades e endpoints

As entidades são `Cliente`, `Produto` e `Pedido`. Cada uma possui `POST`, `GET` geral, `GET /{id}` e `DELETE /{id}`. A estrutura segue `model`, `repository` e `controller`.
