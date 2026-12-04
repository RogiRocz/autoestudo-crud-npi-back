# autoestudo-crud-npi-back

Back-end de estudo em **Java + Spring Boot**: um CRUD de produtos com autenticação, validação e persistência em PostgreSQL.

## Por que este repositório existe

Quando entrei no Estágio 1, no Núcleo de Práticas e Informática (NPI) da UFC Quixadá, eu precisava aprender a stack do estágio — **Java com Spring Boot no back-end e Vue.js no front-end** — antes de mexer no sistema real. Criei este repositório (junto com o repositório irmão [`autoestudo-crud-npi-front`](https://github.com/RogiRocz/autoestudo-crud-npi-front)) para praticar essa stack em um projeto pequeno e completo: um CRUD de produtos, do zero, com as mesmas peças que o estágio pedia.

O que eu pratiquei aqui:

- API REST com **Spring Boot 3.2.1** e **Java 17**
- Persistência com **Spring Data JPA** e **Hibernate** em **PostgreSQL**
- Validação de dados com **Bean Validation**
- **Spring Security** (há configuração de segurança e filtro de CORS no projeto)
- Testes com **Spring Boot Test** e **MockMvc**
- Organização em camadas: controller → service → repository → model

## Estrutura

```
autoestudo-crud-npi-back/
├── src/main/java/com/example/app/
│   ├── controller/   # ProductController — endpoints REST
│   ├── service/      # ProductService — regras de negócio
│   ├── model/        # Product — entidade JPA
│   ├── repository/   # ProductRepo — Spring Data JPA
│   └── config/       # Segurança, CORS, seed de dados e WebConfig
├── src/main/resources/
│   └── application.properties  # Configuração da aplicação
├── src/test/         # Testes do controller
└── pom.xml           # Dependências Maven
```

## Pré-requisitos

- **Java 17**
- **Maven**
- **PostgreSQL** rodando localmente (o projeto usa o driver PostgreSQL e JPA com `ddl-auto=update`, ou seja, ele cria/atualiza as tabelas sozinho na primeira execução)
- **Git**

> O repositório traz apenas o `application.properties` genérico (perfil `local` ativo, logs de CORS e segurança). A configuração do banco (URL, usuário e senha) não está versionada — configure no seu ambiente antes de rodar, como no passo 2 abaixo.

## Como rodar

### 1. Clonar o repositório

```bash
git clone https://github.com/RogiRocz/autoestudo-crud-npi-back.git
cd autoestudo-crud-npi-back
```

### 2. Configurar o banco de dados

Crie um banco PostgreSQL local (por exemplo, `crud_npi`) e informe a conexão. Uma forma é criar um arquivo `src/main/resources/application-local.properties` com:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/crud_npi
spring.datasource.username=postgres
spring.datasource.password=postgres
```

> Ajuste host, porta, banco, usuário e senha para o seu PostgreSQL local. O `application.properties` já deixa o perfil `local` ativo por padrão.

### 3. Rodar a API

```bash
mvn spring-boot:run
```

A API sobe em **http://localhost:8080** (porta padrão do Spring Boot).

### 4. Testar os endpoints

O recurso principal é o de produtos, em `/api/products`:

```bash
# Listar produtos (paginado)
curl http://localhost:8080/api/products

# Buscar um produto por id
curl http://localhost:8080/api/products/1

# Criar um produto
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Teclado mecânico", "price": 299.90}'

# Atualizar um produto
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name": "Teclado mecânico ABNT2", "price": 349.90}'

# Remover um produto
curl -X DELETE http://localhost:8080/api/products/1
```

> Os campos do produto são os definidos em `src/main/java/com/example/app/model/Product.java` — confira os nomes exatos lá antes de enviar o `POST`, porque a validação rejeita dados fora do esperado.

### 5. Rodar os testes

```bash
mvn test
```

### 6. Rodar com o front-end (opcional)

O front-end deste estudo está no repositório [`autoestudo-crud-npi-front`](https://github.com/RogiRocz/autoestudo-crud-npi-front) (Vue 3 + TypeScript + Vite). Para rodar os dois juntos:

```bash
# Em outro terminal, na pasta do front-end
npm install
npm run dev
```

## Tecnologias

Java 17 · Spring Boot · Spring Data JPA · Spring Security · PostgreSQL · Maven · JUnit
