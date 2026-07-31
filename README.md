# 📋 Task Manager API (Spring Boot 3 + Java 21)

> API RESTful robusta e moderna para Gerenciamento de Tarefas desenvolvida com **Java 21**, **Spring Boot 3**, **Spring Data JPA**, **H2 Database**, **Swagger UI** e **Testes Automatizados (JUnit 5 & MockMvc)**.

---

## 🚀 Tecnologias Utilizadas

- **Java 21 (LTS)**
- **Spring Boot 3.3.4**
- **Spring Data JPA** (Persistência de Dados)
- **H2 Database** (Banco de Dados relacional em memória)
- **Bean Validation** (Validação de DTOs e requisições HTTP)
- **Springdoc OpenAPI / Swagger UI** (Documentação interativa)
- **Lombok** (Produtividade e redução de código boilerplate)
- **JUnit 5 & MockMvc** (Testes unitários e de integração)
- **Apache Maven** (Gerenciador de dependências e build)

---

## 🏛️ Arquitetura do Projeto

O projeto segue a **Arquitetura em Camadas (Layered Architecture)** para garantir separação clara de responsabilidades, facilidade de manutenção e testabilidade:

```
src/main/java/com/portfolio/taskmanager/
├── config/        # Configurações do Spring (OpenAPI/Swagger)
├── controller/    # Camada de Apresentação REST API
├── dto/           # Data Transfer Objects com anotações de validação
├── exception/     # Tratamento Global de Exceções (Custom Exception Handling)
├── model/         # Entidades de Domínio JPA (Task, Status, Priority)
├── repository/    # Interfaces de Persistência (Spring Data JPA)
└── service/       # Camada de Serviços e Regras de Negócio
```

---

## 🔗 Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/v1/tasks` | Cria uma nova tarefa |
| `GET` | `/api/v1/tasks` | Lista todas as tarefas (suporta filtros `status` e `priority`) |
| `GET` | `/api/v1/tasks/{id}` | Busca os detalhes de uma tarefa pelo ID |
| `PUT` | `/api/v1/tasks/{id}` | Atualização completa dos dados da tarefa |
| `PATCH` | `/api/v1/tasks/{id}/status` | Atualização parcial apenas do status |
| `DELETE` | `/api/v1/tasks/{id}` | Remove uma tarefa pelo ID |

---

## 📚 Documentação Interativa (Swagger UI) & Console H2

Quando a aplicação estiver em execução:

- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **Console H2**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  - **JDBC URL**: `jdbc:h2:mem:taskdb`
  - **Username**: `sa`
  - **Password**: *(em branco)*

---

## 🛠️ Como Executar Localmente

### Pré-requisitos
- JDK 21+ instalado
- Apache Maven 3.9+ instalado

### 1. Clonar o repositório
```bash
git clone https://github.com/SEU-USUARIO/task-manager-api.git
cd task-manager-api
```

### 2. Executar os Testes Automatizados
```bash
mvn test
```

### 3. Compilar e Gerar o Pacote JAR
```bash
mvn clean package
```

### 4. Executar a Aplicação
```bash
mvn spring-boot:run
```
Ou executando diretamente o `.jar` gerado:
```bash
java -jar target/task-manager-api-1.0.0.jar
```

---

## 🧪 Exemplos de Requisições (cURL)

### Criar uma nova Tarefa
```bash
curl -X POST http://localhost:8080/api/v1/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Criar Portfólio no GitHub",
    "description": "Publicar a API REST Task Manager com documentação Swagger",
    "status": "PENDING",
    "priority": "HIGH"
  }'
```

### Listar Tarefas com Filtro por Status
```bash
curl -X GET "http://localhost:8080/api/v1/tasks?status=PENDING"
```

### Atualizar Status para COMPLETED
```bash
curl -X PATCH http://localhost:8080/api/v1/tasks/1/status \
  -H "Content-Type: application/json" \
  -d '{ "status": "COMPLETED" }'
```

---

## 📤 Passos para Publicar este Projeto no GitHub

Para subir este projeto para a sua conta do GitHub, siga os comandos abaixo no terminal:

```bash
# 1. Inicializar o repositório Git local
git init

# 2. Adicionar todos os arquivos ao controle de versão
git add .

# 3. Fazer o primeiro commit
git commit -m "feat: initial commit for Task Manager REST API with Spring Boot 3 & Java 21"

# 4. Alterar o nome da branch principal para main
git branch -M main

# 5. Adicionar o seu repositório remoto do GitHub (substitua a URL pela do seu repositório)
git remote add origin https://github.com/SEU_USUARIO/task-manager-api.git

# 6. Enviar o código para o GitHub
git push -u origin main
```

---

## 📄 Licença

Este projeto está sob a licença MIT - consulte o arquivo `LICENSE` para mais detalhes.
