# Event Microservice

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge\&logo=openjdk\&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge\&logo=springboot\&logoColor=white)
![H2](https://img.shields.io/badge/H2-000000?style=for-the-badge\&logo=h2\&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge\&logo=apachemaven\&logoColor=white)

API REST desenvolvida com **Java e Spring Boot**, utilizando **H2 Database**, com o objetivo de estudar e praticar a construção de **microsserviços** e a comunicação entre serviços.

Este projeto foi desenvolvido como parte dos meus estudos de desenvolvimento backend com Java e Spring Boot, tendo como referência uma videoaula sobre a construção de uma arquitetura de microsserviços.

## Tecnologias

* Java 25
* Spring Boot
* Spring Data JPA
* Spring Cloud OpenFeign
* H2 Database
* Maven
* REST API

## Funcionalidades

* Cadastro de eventos
* Consulta de eventos
* Consulta dos próximos eventos, em ordem de data
* Inscrição de participantes em eventos
* Limite de vagas por evento
* Pedido de confirmação por e-mail, feito a outro microsserviço
* Persistência dos dados utilizando H2

## Serviço de e-mail

A cada inscrição, este serviço chama o [serviço de e-mail](https://github.com/anibaljuniorpg/email-microservice-java), que envia a confirmação pela AWS SES. A chamada usa o OpenFeign e vai para `http://localhost:8090/api/email/send`.

Para testar as inscrições, deixe o serviço de e-mail rodando. As outras rotas funcionam sem ele.

## Instalação

### 1. Clone o repositório

```bash
git clone https://github.com/anibaljuniorpg/microservice-java.git
```

### 2. Entre na pasta do projeto

```bash
cd microservice-java
```

### 3. Execute a aplicação

Utilizando o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

## Endpoints

### GET /events

Retorna todos os eventos cadastrados.

```http
GET /events
```

Exemplo de resposta:

```json
[
  {
    "id": "ae413540-515d-4add-8cd1-1702c7d280d7",
    "maxParticipants": 20,
    "registeredParticipants": 0,
    "date": "28/11/2023",
    "title": "Frontin Floripa",
    "description": "Evento Tech em Floripa!!"
  }
]
```

### GET /events/upcoming

Retorna os eventos de hoje em diante, do mais próximo ao mais distante.

```http
GET /events/upcoming
```

### POST /events

Cadastra um novo evento. A data usa o formato `dd/MM/yyyy`.

```http
POST /events
```

Exemplo:

```json
{
  "maxParticipants": 20,
  "registeredParticipants": 0,
  "date": "28/11/2023",
  "title": "Frontin Floripa",
  "description": "Evento Tech em Floripa!!"
}
```

### POST /events/{id}/register

Realiza a inscrição de um participante em um evento. Se não houver mais vagas, responde `409 Conflict`.

```http
POST /events/{id}/register
```

Exemplo:

```json
{
  "participantEmail": "usuario@email.com"
}
```

## Testes

```bash
./mvnw test
```

## Banco de Dados

O projeto utiliza o **H2 Database** para persistência dos dados durante o desenvolvimento.

O H2 é um banco de dados relacional em memória, permitindo executar o projeto sem a necessidade de configurar um banco externo.

## Objetivo do Projeto

O principal objetivo deste projeto é colocar em prática conceitos relacionados ao desenvolvimento backend utilizando Java e Spring Boot, especialmente:

* Desenvolvimento de APIs REST;
* Arquitetura de microsserviços;
* Spring Data JPA;
* Persistência de dados;
* Comunicação entre serviços;
* Integração entre diferentes microsserviços;
* Organização e estruturação de uma aplicação backend.

## Status

🚧 Projeto em desenvolvimento e utilizado para fins de estudo.
