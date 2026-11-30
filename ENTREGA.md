# Documento da entrega — Baozi Store

## 1. Situação fictícia

A Baozi Store é uma pequena loja de pão chinês. Para organizar suas vendas, foi criada uma API REST para cadastrar clientes, produtos e pedidos. O cliente **Eric5265762** realizou seu cadastro em 30/11/2026. O produto vendido é o **Baozi Tradicional**, vendido por unidade pelo preço de R$ 8,50. Em determinado momento, Eric5265762 realizou um pedido de **4 unidades** do produto.

## 2. Diagrama de caso de uso

```mermaid
flowchart LR
  U[Usuário da API]
  C((Cadastrar/consultar/listar/excluir Cliente))
  P((Cadastrar/consultar/listar/excluir Produto))
  O((Cadastrar/consultar/listar/excluir Pedido))
  U --> C
  U --> P
  U --> O
```

Esse diagrama pode ser recriado em uma ferramenta UML (draw.io, Lucidchart ou similar) usando o ator “Usuário da API” e os três casos de uso.

## 3. Especificação

| Entidade | Campos | Endpoints |
|---|---|---|
| Cliente | id, nome, clienteDesde | POST/GET/GET por ID/DELETE em `/clientes` |
| Produto | id, nome, preco, estoque | POST/GET/GET por ID/DELETE em `/produtos` |
| Pedido | id, clienteId, produtoId, quantidade | POST/GET/GET por ID/DELETE em `/pedidos` |

## 4. Prints do Postman

Executar os exemplos do README e capturar as respostas do Postman para: POST de cada entidade, GET geral, GET por ID e DELETE. Os dados dos exemplos devem aparecer nas capturas.

## 5. Repositório

Depois de publicar o projeto no GitHub, inserir aqui o link do repositório.
