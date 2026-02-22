# Workflow API - Backend

## Descrição

Workflow API é uma aplicação backend desenvolvida com Spring Boot para
gerenciamento de usuários, projetos e tarefas.

O sistema permite organizar projetos por usuário e tarefas por projeto,
com controle de prioridade e status. A API segue arquitetura em camadas,
boas práticas REST e utiliza JPA para persistência de dados em banco
relacional.

------------------------------------------------------------------------

## Arquitetura

O projeto segue o padrão de arquitetura em camadas:

Controller → Service → Repository → Database

Organização de pacotes:

-   config
-   controller
-   dto
-   exception
-   model
-   repository
-   service

### Responsabilidades

Controller\
Responsável por receber requisições HTTP e retornar respostas REST.

Service\
Responsável pelas regras de negócio, validações e conversão de entidades
para DTO.

Repository\
Responsável pelo acesso ao banco de dados utilizando Spring Data JPA.

DTO\
Utilizado para controlar os dados expostos pela API e evitar exposição
direta das entidades.

------------------------------------------------------------------------

## Modelagem do Domínio

Relacionamentos:

Usuario (1) → (N) Projeto\
Projeto (1) → (N) Tarefa

### Usuario

-   id
-   nome
-   email
-   lista de projetos

### Projeto

-   id
-   nome
-   descricao
-   dataCriacao
-   usuario

### Tarefa

-   id
-   titulo
-   descricao
-   prioridade
-   status
-   dataCriacao
-   projeto

Enums utilizados:

Prioridade: - BAIXA - MEDIA - ALTA - CRITICA

Status: - PENDENTE - EM_ANDAMENTO - BLOQUEADA - CONCLUIDA - CANCELADA

------------------------------------------------------------------------

## Tecnologias Utilizadas

-   Java 17
-   Spring Boot
-   Spring Data JPA
-   Hibernate
-   MySQL
-   Maven

------------------------------------------------------------------------

## Funcionalidades

### Usuários

-   Criar usuário
-   Listar usuários
-   Buscar usuário por id
-   Buscar usuário por nome
-   Atualizar usuário
-   Deletar usuário

### Projetos

-   Criar projeto vinculado a um usuário
-   Listar projetos por usuário
-   Buscar projeto por nome
-   Atualizar projeto
-   Deletar projeto

### Tarefas

-   Criar tarefa vinculada a um projeto
-   Listar tarefas por projeto
-   Buscar tarefa por id
-   Buscar tarefa por título
-   Atualizar tarefa
-   Deletar tarefa

------------------------------------------------------------------------

## Endpoints

### Usuários

GET /usuarios\
GET /usuarios/{id}\
GET /usuarios/buscar?nome=\
POST /usuarios\
PUT /usuarios/{id}\
DELETE /usuarios/{id}

### Projetos

GET /Project/usuario/{usuarioId}\
POST /Project/{usuarioId}\
PUT /Project/{projetoId}/usuarios/{usuarioId}\
DELETE /Project/{projetoId}/usuario/{usuarioId}

### Tarefas

GET /tarefa/projeto/{projetoId}\
GET /tarefa/{projetoId}/{tarefaId}\
GET /tarefa/{projetoId}/buscar?titulo=\
POST /tarefa/{projetoId}\
PUT /tarefa/{projetoId}/{tarefaId}\
DELETE /tarefa/{projetoId}/{tarefaId}

------------------------------------------------------------------------

## Como Executar

1.  Clonar o repositório
2.  Configurar o banco de dados MySQL no arquivo application.yml:

spring: datasource: url: jdbc:mysql://localhost:3306/seu_banco username:
root password: sua_senha

3.  Executar a aplicação:

mvn spring-boot:run

ou executar pela sua IDE.

A API estará disponível em:

http://localhost:8080

------------------------------------------------------------------------

## Configuração de CORS

A aplicação possui configuração de CORS permitindo requisições do
frontend em:

http://localhost:3000

------------------------------------------------------------------------

## Autor

Rian Arruda Costa
