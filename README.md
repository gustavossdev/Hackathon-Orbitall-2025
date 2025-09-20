# API de Clientes - Hackaton Orbitall 2025

Uma API REST simples para gerenciar Clientes e suas Transações. Construída com Java 21 e Spring Boot, utilizando o banco em memória H2. Este documento explica como executar o projeto, quais endpoints existem, as regras de negócio e traz exemplos de requisições/respostas.

- Módulo do projeto: channels
- Java: 21
- Build: Maven
- Banco de dados: H2 (em memória)


## Conteúdo
- Descrição
- Visão da Arquitetura
- Tecnologias e Dependências
- Regras de Negócio
- Endpoints
- Exemplos de Requisição/Resposta
- Como Executar (Maven)
- Console do H2
- Tratamento de Erros
- Observações


## Descrição
A API expõe endpoints de CRUD para Clientes e criação/listagem de Transações vinculadas a um Cliente. As validações são aplicadas com Spring Validation. O tratamento global de erros é feito via @ControllerAdvice.


## Visão da Arquitetura
- Ponto de entrada da aplicação Spring Boot: channels/src/main/java/br/com/orbitall/channels/ChannelsApplication.java
- Camadas
  - Controller: endpoints REST (CustomerController, TransactionController)
  - Service: regras de negócio (CustomerService, TransactionService)
  - Repository: repositórios Spring Data JPA (CustomerRepository, TransactionRepository)
  - Model: entidades JPA com anotações de validação (Customer, Transaction)
- Banco: H2 em memória, tabelas criadas automaticamente pelas entidades JPA


## Tecnologias e Dependências
- Spring Boot Web
- Spring Data JPA
- H2 Database
- Jakarta Validation (Spring Validation)
- Lombok

Veja channels/pom.xml para a lista completa de dependências.


## Regras de Negócio
Cliente
- fullName é obrigatório e deve ter até 255 caracteres.
- email é obrigatório, formato válido, até 100 caracteres.
- phone é obrigatório.

Transação
- Só pode ser criada para um cliente existente.
- amount deve ser maior que zero.
- cardType deve ser DEBIT ou CREDIT.


## Endpoints
Base URL: http://localhost:8080

Clientes
- POST /customers → cadastrar um novo cliente
- GET /customers/{id} → buscar cliente por id
- PUT /customers/{id} → atualizar um cliente existente
- DELETE /customers/{id} → excluir/desativar (soft-delete) um cliente
- GET /customers → listar todos os clientes ativos

Transações
- POST /transactions → criar uma transação para um cliente
- GET /transactions?customerId={uuid} → listar todas as transações de um cliente


## Modelos
Customer
- id: UUID
- fullName: String
- email: String
- phone: String
- createdAt: LocalDateTime
- updatedAt: LocalDateTime
- active: boolean

Transaction
- id: UUID
- customerId: UUID
- amount: BigDecimal
- cardType: String (DEBIT ou CREDIT)
- createdAt: LocalDateTime
- active: boolean


## Exemplos de Requisição/Resposta

Criar Cliente
Request
POST /customers
Content-Type: application/json
{
  "fullName": "Jane Doe",
  "email": "jane.doe@example.com",
  "phone": "+55 11 99999-9999"
}

Response 200 OK
{
  "id": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
  "fullName": "Jane Doe",
  "email": "jane.doe@example.com",
  "phone": "+55 11 99999-9999",
  "createdAt": "2025-09-20T12:40:00",
  "updatedAt": "2025-09-20T12:40:00",
  "active": true
}

Buscar Cliente por ID
Request
GET /customers/3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11

Response 200 OK
{
  "id": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
  "fullName": "Jane Doe",
  "email": "jane.doe@example.com",
  "phone": "+55 11 99999-9999",
  "createdAt": "2025-09-20T12:40:00",
  "updatedAt": "2025-09-20T12:40:00",
  "active": true
}

Atualizar Cliente
Request
PUT /customers/3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11
Content-Type: application/json
{
  "fullName": "Jane A. Doe",
  "email": "jane.doe@example.com",
  "phone": "+55 11 98888-7777"
}

Response 200 OK
{
  "id": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
  "fullName": "Jane A. Doe",
  "email": "jane.doe@example.com",
  "phone": "+55 11 98888-7777",
  "createdAt": "2025-09-20T12:40:00",
  "updatedAt": "2025-09-20T12:45:00",
  "active": true
}

Excluir Cliente
Request
DELETE /customers/3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11

Response 200 OK
{
  "id": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
  "fullName": "Jane A. Doe",
  "email": "jane.doe@example.com",
  "phone": "+55 11 98888-7777",
  "createdAt": "2025-09-20T12:40:00",
  "updatedAt": "2025-09-20T12:45:00",
  "active": false
}

Listar Clientes Ativos
Request
GET /customers

Response 200 OK
[
  {
    "id": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
    "fullName": "Jane A. Doe",
    "email": "jane.doe@example.com",
    "phone": "+55 11 98888-7777",
    "createdAt": "2025-09-20T12:40:00",
    "updatedAt": "2025-09-20T12:45:00",
    "active": true
  }
]

Criar Transação
Request
POST /transactions
Content-Type: application/json
{
  "customerId": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
  "amount": 125.50,
  "cardType": "DEBIT"
}

Response 200 OK
{
  "id": "b0be0d94-0c9c-4c6c-9e58-0a6e9dcb4f90",
  "customerId": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
  "amount": 125.50,
  "cardType": "DEBIT",
  "createdAt": "2025-09-20T12:50:00",
  "active": true
}

Listar Transações por Cliente
Request
GET /transactions?customerId=3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11

Response 200 OK
[
  {
    "id": "b0be0d94-0c9c-4c6c-9e58-0a6e9dcb4f90",
    "customerId": "3b7d0a7b-8d1e-4a5b-9e7c-0c3c8a0f8a11",
    "amount": 125.50,
    "cardType": "DEBIT",
    "createdAt": "2025-09-20T12:50:00",
    "active": true
  }
]


## Tratamento de Erros
O projeto utiliza um GlobalExceptionHandler (@ControllerAdvice) para padronizar respostas de erro, incluindo erros de validação (400) e não encontrado (404). Exemplo típico para erros de validação:

Response 400 Bad Request
{
  "status": 400,
  "error": "Validação falhou",
  "details": [
    "fullName: Campo obrigatório",
    "email: Deve ser um e-mail válido"
  ],
  "path": "/customers"
}

Exemplo de não encontrado:
Response 404 Not Found
{
  "status": 404,
  "error": "Recurso não encontrado",
  "message": "Customer 00000000-0000-0000-0000-000000000000 não encontrado",
  "path": "/customers/00000000-0000-0000-0000-000000000000"
}


## Como Executar (Maven)
Pré-requisitos
- Java 21 instalado (JAVA_HOME configurado)
- Maven instalado

Passos
1. Abra um terminal na raiz do projeto.
2. Navegue até o módulo channels.
   Windows
   cd channels
3. Faça o build do projeto.
   mvn clean install
4. Rode a aplicação.
   mvn spring-boot:run

A API iniciará em http://localhost:8080.


## Console do H2
- O console do H2 está habilitado por padrão em application.properties.
- URL padrão: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb
- Usuário: sa
- Senha: (vazia)


## Observações
- Habilite o Lombok no seu IDE.
- As validações são aplicadas com as anotações do Jakarta Validation nas entidades.
- O soft-delete de clientes é implementado usando o campo active e filtrando apenas ativos em GET /customers.
- Para mais detalhes, veja o código em channels/src/main/java/br/com/orbitall/channels.
