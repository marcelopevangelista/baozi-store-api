# API REST – Baozi Store

Trabalho da disciplina **Desenvolvimento Web Back-End** (UNINTER – ADS).
Aluno: Marcelo Pereira Evangelista – RU 5403284

API REST simples para a Baozi Store, uma pequena loja de pãozinho chinês, com cadastro de **clientes**, **produtos** e **pedidos**.

## Tecnologias
- Java 17
- Spring Boot 3 (Spring Web + Spring Data JPA)
- Banco relacional H2 (em arquivo, `./data/baozistore`)
- JSON nos endpoints
- Testes com Postman

## Estrutura (padrão MVC do Spring)
```
src/main/java/com/example/baozistore
├── BaozistoreApplication.java
├── model        -> Cliente, Produto, Pedido (entidades JPA)
├── repository   -> ClienteRepository, ProdutoRepository, PedidoRepository (JpaRepository)
└── controller   -> ClienteController, ProdutoController, PedidoController (@RestController)
```

## Entidades
| Entidade | Campos |
|---|---|
| Cliente | id (Long), nome (String), clienteDesde (LocalDate) |
| Produto | id (Long), nome (String), preco (BigDecimal), estoque (Boolean) |
| Pedido | id (Long), clienteId (Long), produtoId (Long), quantidade (Integer) |

## Endpoints
Base: `http://localhost:8080`

| Método | Rota | Descrição |
|---|---|---|
| POST | /clientes | Cria um cliente |
| GET | /clientes | Lista todos os clientes |
| GET | /clientes/{id} | Consulta cliente por ID |
| PUT | /clientes/{id} | Atualiza cliente (opcional) |
| DELETE | /clientes/{id} | Apaga cliente |
| POST | /produtos | Cria um produto |
| GET | /produtos | Lista todos os produtos |
| GET | /produtos/{id} | Consulta produto por ID |
| PUT | /produtos/{id} | Atualiza produto (opcional) |
| DELETE | /produtos/{id} | Apaga produto |
| POST | /pedidos | Registra um pedido |
| GET | /pedidos | Lista todos os pedidos |
| GET | /pedidos/{id} | Consulta pedido por ID |
| PUT | /pedidos/{id} | Atualiza pedido (opcional) |
| DELETE | /pedidos/{id} | Apaga pedido |

Ao registrar um pedido, a API confere se o cliente e o produto existem e se a quantidade é maior que zero (senão responde `400 Bad Request`).

## Exemplos de JSON
```json
POST /clientes
{ "nome": "Marcelo5403284", "clienteDesde": "2026-11-30" }

POST /produtos
{ "nome": "Baozi Tradicional", "preco": 8.50, "estoque": true }

POST /pedidos
{ "clienteId": 1, "produtoId": 1, "quantidade": 6 }
```

## Como executar
```bash
./mvnw spring-boot:run      # Linux/Mac
mvnw.cmd spring-boot:run    # Windows
```
A API sobe em `http://localhost:8080`. Console do banco H2: `http://localhost:8080/h2-console`
(JDBC URL `jdbc:h2:file:./data/baozistore`, usuário `sa`, senha `senha123`).
