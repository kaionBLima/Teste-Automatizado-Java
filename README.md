# 📝 Todo API
 
API REST simples de lista de tarefas, feita com Java 21 e Spring Boot.
 
---
 
## 🚀 Tecnologias
 
- **Java 21**
- **Spring Boot 4.0.6**
- **Maven**
---
 
## ▶️ Como rodar
 
1. Clone ou abra o projeto no **IntelliJ**
2. Certifique que a porta `8081` está livre (ou ajuste em `application.properties`)
3. Rode a aplicação — aguarde a mensagem no console:
```
Started TodoApiApplication in X seconds
```
 
A API estará disponível em `http://localhost:8081`
 
---
 
## 📌 Endpoints
 
| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| `GET` | `/tarefas` | Lista todas as tarefas | 200 OK |
| `GET` | `/tarefas/{id}` | Busca uma tarefa por ID | 200 OK / 404 |
| `POST` | `/tarefas` | Cria uma nova tarefa | 201 Created |
| `DELETE` | `/tarefas/{id}` | Remove uma tarefa | 204 No Content |
 
---
 
## 📨 Exemplos de uso
 
### Listar todas as tarefas
```http
GET http://localhost:8081/tarefas
```
```json
[
  { "id": 1, "titulo": "Estudar Spring Boot", "concluida": false },
  { "id": 2, "titulo": "Fazer exercício do Postman", "concluida": false }
]
```
 
### Buscar por ID
```http
GET http://localhost:8081/tarefas/1
```
```json
{ "id": 1, "titulo": "Estudar Spring Boot", "concluida": false }
```
 
### Criar nova tarefa
```http
POST http://localhost:8081/tarefas
Content-Type: application/json
 
{ "titulo": "Aprender Postman", "concluida": false }
```
```json
{ "id": 3, "titulo": "Aprender Postman", "concluida": false }
```
 
### Deletar uma tarefa
```http
DELETE http://localhost:8081/tarefas/1
```
```
204 No Content
```
 
---
 
## 🧪 Testes no Postman
 
Os testes foram criados na aba **Scripts > Post-response** de cada request.
 
| Request | Testes | Resultado |
|---------|--------|-----------|
| Listar Tarefas | 3/3 | ✅ PASSED |
| Buscar Tarefa por ID | 3/3 | ✅ PASSED |
| Criar Tarefa | 4/4 | ✅ PASSED |
| Deletar Tarefa | 3/3 | ✅ PASSED |
 
**Total: 13 testes — todos passando ✅**
 
---
 
## 📁 Estrutura do Projeto
 
```
src/
└── main/
    └── java/com/projeto/todoapi/
        ├── TodoApiApplication.java   # Inicializa a aplicação
        ├── Tarefa.java               # Modelo de dados
        └── TarefaController.java     # Endpoints da API
```
 
---
 
> Projeto desenvolvido como atividade prática de Teste de API — Kaion
