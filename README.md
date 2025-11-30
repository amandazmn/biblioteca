# 📚 Biblioteca – Sistema Web com CRUD e API REST

## Projeto final da disciplina Programação Server-Side.

Este sistema permite gerenciar livros de uma pequena biblioteca, incluindo cadastro, listagem, edição, remoção e busca por título ou autor.
Além disso, o projeto oferece uma API REST documentada em Swagger.

## 🚀 Tecnologias utilizadas

- Java 17
- Spring Boot 3
- Thymeleaf
- JPA / Hibernate
- H2 Database
- Spring Validation
- Swagger/OpenAPI

## 📌 Funcionalidades
### ✔ CRUD de Livros

- Cadastrar livros
- Editar livros
- Excluir livros
- Listar todos os livros
- Buscar por título ou autor

Cada livro possui:
- id
- título
- autor
- ano
- gênero
- disponibilidade

### ✔ API REST

GET /api/livros – lista livros

GET /api/livros/{id} – busca por ID

GET /api/livros/buscar?q= – busca por título ou autor

POST /api/livros – cria

PUT /api/livros/{id} – atualiza

DELETE /api/livros/{id} – remove


## 📦 Como rodar o projeto
1. Clonar o repositório
   git clone <url-do-projeto>
   cd biblioteca

2. Rodar o projeto
   mvn spring-boot:run

3. Acessar no navegador

Sistema Web (CRUD):
http://localhost:8080/livros

Swagger UI:
http://localhost:8080/swagger-ui/index.html

H2 Console:
http://localhost:8080/h2-console

JDBC: jdbc:h2:~/biblioteca

user: sa


## 🔎 Regras de Negócio

- Todo livro deve ter título, autor e ano obrigatórios
- Ano deve ser positivo
- É possível procurar por parte do nome do livro ou autor

#### Regra de disponibilidade:
"Sim" = disponível para uso\
"Não" = indisponível / emprestado

## 👨‍🏫 Autores
- Amanda Zimmermann
- Camila Lorenzetti
- Camila Teixeira
- Laura Donath
- Luana Melchioretto
