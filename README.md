# Baozi Store API

API REST da **Baozi Store**, uma pequena loja de pão chinês (baozi), desenvolvida para a disciplina **Desenvolvimento Web Back-End** (UNINTER).

Permite cadastrar clientes e produtos e registrar pedidos, em que um cliente compra um único produto em determinada quantidade.

## Tecnologias

- Java 17
- Spring Boot (Spring Web MVC)
- Spring Data JPA
- Banco relacional H2 (em memória)
- Postman (testes)

## Arquitetura (MVC)

```
src/main/java/br/com/diego/baozistore
├── BaoziStoreApiApplication.java
├── model        → entidades JPA (Cliente, Produto, Pedido)
├── repository   → interfaces JpaRepository
└── controller   → endpoints REST (JSON)
```

## Entidades

| Entidade | Campos |
|---|---|
| **Cliente** (`clientes`) | `id` (Long), `nome` (String), `clienteDesde` (LocalDate) |
| **Produto** (`produtos`) | `id` (Long), `nome` (String), `preco` (BigDecimal), `estoque` (Boolean) |
| **Pedido** (`pedidos`) | `id` (Long), `cliente` (Cliente → coluna `cliente_id`), `produto` (Produto → coluna `produto_id`), `quantidade` (Integer) |

## Endpoints

Base URL: `http://localhost:8080`

| Método | Rota | Descrição |
|---|---|---|
| POST | `/api/clientes` | Cadastrar cliente |
| GET | `/api/clientes` | Listar clientes |
| GET | `/api/clientes/{id}` | Consultar cliente por ID |
| DELETE | `/api/clientes/{id}` | Excluir cliente |
| POST | `/api/produtos` | Cadastrar produto |
| GET | `/api/produtos` | Listar produtos |
| GET | `/api/produtos/{id}` | Consultar produto por ID |
| DELETE | `/api/produtos/{id}` | Excluir produto |
| POST | `/api/pedidos` | Registrar pedido |
| GET | `/api/pedidos` | Listar pedidos |
| GET | `/api/pedidos/{id}` | Consultar pedido por ID |
| DELETE | `/api/pedidos/{id}` | Excluir pedido |

### Exemplos de corpo (JSON)

```json
POST /api/clientes
{ "nome": "Eduardo5155416", "clienteDesde": "2026-11-30" }

POST /api/produtos
{ "nome": "Baozi de Porco", "preco": 8.50, "estoque": true }

POST /api/pedidos
{ "cliente": { "id": 1 }, "produto": { "id": 1 }, "quantidade": 6 }
```

## Como executar

```bash
./mvnw spring-boot:run        # Linux/macOS
mvnw.cmd spring-boot:run      # Windows
```

A API sobe em `http://localhost:8080`. O console do H2 fica em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:baozistore`, usuário `sa`, sem senha).

## Testes no Postman

Importe o arquivo `Baozi-Store-API.postman_collection.json`, ajuste a variável `nomeRU` da coleção e execute as pastas na ordem 1 → 4.
