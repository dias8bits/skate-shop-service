# Skate Shop Service

API REST desenvolvida para gerenciamento de uma loja de skate, utilizando Java 21 e Spring Boot 4.

## Tecnologias

- Java 21
- Spring Boot 4
- PostgreSQL
- Spring Data JPA / Hibernate
- MapStruct
- Flyway
- Maven
- JUnit
- RestAssured
- Testcontainers
- Docker

## Funcionalidades

- Gerenciamento de usuários e endereços.
- Cadastro, consulta, atualização e remoção de produtos.
- Organização de produtos por marca, tamanho, cor e categoria.
- Integração com API externa para consulta de CEP e preenchimento automático de endereços.
- Persistência de dados utilizando Spring Data JPA.
- Mapeamento de objetos com MapStruct.
- Versionamento do banco de dados com Flyway.

## Testes

- Testes de integração dos endpoints utilizando RestAssured.
- Testes com banco de dados PostgreSQL em containers utilizando Testcontainers.
- Testes automatizados com JUnit.

## Executando o projeto

### Pré-requisitos

- Java 21+
- Docker e Docker Compose

### Clone o repositório

```bash
git clone https://github.com/dias8bits/skate-shop-service.git
cd skate-shop-service
```

### Configure o banco de dados

Configure as variáveis de ambiente necessárias no arquivo `.env`.

### Inicie o PostgreSQL

```bash
docker compose up -d
```

### Execute a aplicação

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

## Documentação

Após iniciar a aplicação, acesse:

`http://localhost:8080/swagger-ui/index.html`

## Sobre

Projeto desenvolvido para praticar desenvolvimento Back-end com Java e Spring Boot, explorando persistência de dados, integração com serviços externos e testes de integração.