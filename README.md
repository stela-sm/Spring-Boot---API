# 🛒 Produto API — Spring Boot

API RESTful para gerenciamento de produtos, desenvolvida com **Spring Boot 4**, persistência via **SQLite** e validação de dados integrada.

---

## 🚀 Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 22 |
| Spring Boot | 4.0.3 |
| Spring Data JPA | — |
| Spring Validation | — |
| SQLite (sqlite-jdbc) | — |
| Hibernate Community Dialects | — |
| Maven | — |

---

## 📁 Estrutura do Projeto

```
Spring-Boot---API/
├── src/
│   └── main/
│       ├── java/com/produtoapi/
│       └── resources/
├── meu_banco_de_dados.db   # Banco de dados SQLite
├── pom.xml
├── mvnw / mvnw.cmd
└── .gitignore
```

---

## ⚙️ Como Executar

### Pré-requisitos

- Java 22+
- Maven (ou use o wrapper `./mvnw` incluso no projeto)

### Passos

```bash
# Clone o repositório
git clone https://github.com/stela-sm/Spring-Boot---API.git

# Acesse o diretório
cd Spring-Boot---API

# Execute a aplicação
./mvnw spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

---

## 📦 Banco de Dados

O projeto utiliza **SQLite** como banco de dados embutido. O arquivo `meu_banco_de_dados.db` é gerado automaticamente na raiz do projeto na primeira execução, sem necessidade de configuração externa.

---

## 🔗 Endpoints

> A API segue o padrão REST. Abaixo estão os endpoints esperados para o recurso **Produto**:

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca produto por ID |
| `POST` | `/produtos` | Cadastra um novo produto |
| `PUT` | `/produtos/{id}` | Atualiza um produto |
| `DELETE` | `/produtos/{id}` | Remove um produto |

---

## ✅ Funcionalidades

- CRUD completo de produtos
- Validação de dados com `spring-boot-starter-validation`
- Persistência com Spring Data JPA + SQLite
- Hot reload com Spring DevTools durante o desenvolvimento

---

## 🧪 Testes

```bash
./mvnw test
```

---

## 📄 Licença

Este projeto está sob uso livre para fins de estudo e aprendizado.

---

> Desenvolvido por [stela-sm](https://github.com/stela-sm) 🌟
