# Baozi Store - API REST

API REST simples em **Java + Spring Boot + Spring Data JPA** para o trabalho de
Desenvolvimento Web Back-End (estudo de caso Baozi Store).

## Tecnologias
- Java 17
- Spring Boot 3.3.4
- Spring Data JPA
- Banco H2 em memória (pronto pra rodar sem instalar nada; instruções para trocar por MySQL no `application.properties` e `pom.xml`)

## Como rodar

1. Abra a pasta do projeto na sua IDE (IntelliJ, VS Code, Eclipse) **ou** use o terminal:
   ```bash
   mvn spring-boot:run
   ```
2. A API sobe em `http://localhost:8080`
3. Console do banco H2 (opcional, pra ver os dados): `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:baozistore`
   - Usuário: `sa` | Senha: (em branco)
4. Documentação interativa da API (Swagger UI): `http://localhost:8080/swagger-ui/index.html`
   - Especificação OpenAPI em JSON: `http://localhost:8080/v3/api-docs`

## Endpoints

### Cliente `/clientes`
| Método | Rota | Descrição |
|---|---|---|
| POST | /clientes | Criar cliente |
| GET | /clientes | Listar todos |
| GET | /clientes/{id} | Buscar por id |
| PUT | /clientes/{id} | Atualizar (opcional) |
| DELETE | /clientes/{id} | Apagar |

Corpo JSON (POST):
```json
{
  "nome": "SeuNome123456",
  "clienteDesde": "2026-08-24"
}
```

### Produto `/produtos`
| Método | Rota | Descrição |
|---|---|---|
| POST | /produtos | Criar produto |
| GET | /produtos | Listar todos |
| GET | /produtos/{id} | Buscar por id |
| PUT | /produtos/{id} | Atualizar (opcional) |
| DELETE | /produtos/{id} | Apagar |

Corpo JSON (POST):
```json
{
  "nome": "Baozi de Carne",
  "preco": 8.50,
  "estoque": true
}
```

### Pedido `/pedidos`
| Método | Rota | Descrição |
|---|---|---|
| POST | /pedidos | Criar pedido |
| GET | /pedidos | Listar todos |
| GET | /pedidos/{id} | Buscar por id |
| PUT | /pedidos/{id} | Atualizar (opcional) |
| DELETE | /pedidos/{id} | Apagar |

Corpo JSON (POST) — use os IDs retornados ao criar o cliente e o produto:
```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```

## Roteiro sugerido para os prints do Postman (na ordem do enunciado)

1. **POST /clientes** → criar seu cliente (nome = SeuNome + RU)
2. **POST /produtos** → criar o produto "Baozi de Carne" (ou nome escolhido)
3. **POST /pedidos** → criar o pedido usando os ids do cliente e produto criados
4. **GET /clientes**, **GET /produtos**, **GET /pedidos** → listagem geral de cada entidade
5. **GET /clientes/{id}**, **GET /produtos/{id}**, **GET /pedidos/{id}** → consulta por id
6. **DELETE /pedidos/{id}** (ou de outra entidade) → apagar

Print cada resposta mostrando o corpo JSON retornado — assim as informações da
descrição (nome+RU, produto, quantidade) aparecem nos prints, como o
enunciado exige.

## Estrutura do projeto (arquitetura MVC exigida)
```
src/main/java/com/baozistore/
├── BaoziStoreApplication.java
├── model/
│   ├── Cliente.java
│   ├── Produto.java
│   └── Pedido.java
├── repository/
│   ├── ClienteRepository.java
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
└── controller/
    ├── ClienteController.java
    ├── ProdutoController.java
    └── PedidoController.java
```
