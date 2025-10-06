# Sistema de Gerenciamento de Treinos

## 📋 Descrição do Projeto
Este projeto é uma API REST desenvolvida em Spring Boot para gerenciamento de treinos físicos. Permite cadastrar, consultar, atualizar e deletar informações sobre treinos, incluindo descrição, duração e tipo de exercício.

---

## 🚀 Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Swagger/OpenAPI
---

## 📦 Pré-requisitos

Antes de começar, você precisa ter instalado:

- JDK 21 
- Maven ou usar o Maven Wrapper incluído no projeto
---

## ⚙️ Como Rodar o Projeto
### 1. Execute a aplicação
```bash
mvn spring-boot:run
```

ou usando o Maven Wrapper:
```bash
./mvnw spring-boot:run
```

### 5. Acesse a aplicação

- **API Base URL:** `http://localhost:8080`
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **H2 Console** `http://localhost:8080/h2-console`
---

## 🧪 Testes dos Endpoints (Swagger)

### 📋 Treino Controller

#### POST - Cadastrar Treino
**Endpoint:** `POST /api/v2/treino`

**Request:**
```json
{
  "nome": "Treino A",
  "descricao": "Treino de Peito e Tríceps",
  "nivelTreino": "INTERMEDIARIO"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "nome": "Treino A",
  "descricao": "Treino de Peito e Tríceps",
  "nivelTreino": "INTERMEDIARIO"
}
```

![POST Treino](prints/post-treino.png)

---

#### GET - Listar Todos os Treinos
**Endpoint:** `GET /api/v2/treino`

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "descricao": "Treino de Peito e Tríceps",
    "duracao": 60,
    "tipo": "Musculação"
  },
  {
    "id": 2,
    "descricao": "Treino de Cardio",
    "duracao": 30,
    "tipo": "Aeróbico"
  }
]
```

![GET Treinos](prints/get-treinos.png)

---

#### GET - Buscar Treino por ID
**Endpoint:** `GET /api/v2/treino/{id}`

**Response (200 OK):**
```json
{
  "id": 1,
  "descricao": "Treino de Peito e Tríceps",
  "duracao": 60,
  "tipo": "Musculação"
}
```
![img.png](prints/get-treino-id.png)
![GET Treino ID](prints/get-treino-id.png)

---

#### PUT - Atualizar Treino
**Endpoint:** `PUT /api/v2/treino`

**Request:**
```json
{
  "id": 1,
  "descricao": "Treino de Peito, Tríceps e Ombro",
  "duracao": 75,
  "tipo": "Musculação"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "descricao": "Treino de Peito, Tríceps e Ombro",
  "duracao": 75,
  "tipo": "Musculação"
}
```

![PUT Treino](prints/put-treino.png)

---

#### DELETE - Deletar Treino
**Endpoint:** `DELETE /api/v2/treino/deletar/{id}`

**Response (204 No Content)**

![DELETE Treino](prints/delete-treino.png)

---

### 📊 Plano Controller

#### POST - Cadastrar Plano
**Endpoint:** `POST /api/v2/plano`

**Request:**
```json
{
  "nome": "Plano Mensal",
  "valor": 150.00,
  "duracao": 30
}
```

![POST Plano](prints/post-plano.png)

---

#### GET - Listar Todos os Planos
**Endpoint:** `GET /api/v2/plano`

![GET Planos](prints/get-planos.png)

---

#### GET - Buscar Plano por ID
**Endpoint:** `GET /api/v2/plano/{id}`

![GET Plano ID](prints/get-plano-id.png)

---

#### PUT - Atualizar Plano
**Endpoint:** `PUT /api/v2/plano`

![PUT Plano](prints/put-plano.png)

---

#### DELETE - Deletar Plano
**Endpoint:** `DELETE /api/v2/plano/deletar/{id}`

![DELETE Plano](prints/delete-plano.png)

---

### 👤 Aluno Controller

#### POST - Registrar Aluno
**Endpoint:** `POST /api/v2/aluno`

**Request:**
```json
{
  "nome": "João Silva",
  "email": "joao@email.com",
  "cpf": "12345678900",
  "telefone": "(11) 98765-4321",
  "idPlano": 1
}
```

![POST Aluno](prints/post-aluno.png)

---

#### GET - Listar Todos os Alunos
**Endpoint:** `GET /api/v2/aluno`

![GET Alunos](prints/get-alunos.png)

---

#### GET - Buscar Aluno por ID
**Endpoint:** `GET /api/v2/aluno/{id}`

![GET Aluno ID](prints/get-aluno-id.png)

---

#### PUT - Atualizar Registro do Aluno
**Endpoint:** `PUT /api/v2/aluno`

![PUT Aluno](prints/put-aluno.png)

---

### 💳 Pagamento Controller

#### POST - Registrar Pagamento
**Endpoint:** `POST /api/v2/pagamento`

**Request:**
```json
{
  "idAluno": 1,
  "valor": 150.00,
  "dataPagamento": "2025-10-06",
  "metodoPagamento": "PIX"
}
```

![POST Pagamento](prints/post-pagamento.png)
---