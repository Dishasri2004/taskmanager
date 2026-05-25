# Task Management REST API

A production-ready backend REST API built with **Java 21**, **Spring Boot 3**, and **PostgreSQL**.  
Demonstrates clean layered architecture, OOP principles, exception handling, and REST API design.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.2 |
| Database | PostgreSQL (prod) / H2 (local dev) |
| ORM | Spring Data JPA / Hibernate |
| Build Tool | Maven |
| Deployment | Render |

---

## Architecture

```
com.disha.taskmanager
├── controller/       ← HTTP layer: routes requests, returns responses
│   └── TaskController.java
├── service/          ← Business logic layer
│   └── TaskService.java
├── repository/       ← Data access layer (Spring Data JPA)
│   └── TaskRepository.java
├── model/            ← JPA entities and enums
│   ├── Task.java
│   ├── Status.java   (TODO | IN_PROGRESS | DONE)
│   └── Priority.java (LOW | MEDIUM | HIGH)
├── dto/              ← Request/Response Data Transfer Objects
│   ├── TaskRequest.java
│   └── TaskResponse.java
└── exception/        ← Custom exceptions + global handler
    ├── TaskNotFoundException.java
    └── GlobalExceptionHandler.java
```

**Flow:** `HTTP Request → Controller → Service → Repository → Database → DTO Response`

---

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/tasks` | Get all tasks |
| `GET` | `/api/tasks/{id}` | Get task by ID |
| `GET` | `/api/tasks?status=TODO` | Filter by status |
| `GET` | `/api/tasks?priority=HIGH` | Filter by priority |
| `GET` | `/api/tasks?assignee=Disha` | Filter by assignee |
| `POST` | `/api/tasks` | Create a new task |
| `PUT` | `/api/tasks/{id}` | Update an existing task |
| `DELETE` | `/api/tasks/{id}` | Delete a task |

---

## Sample Requests

### Create a Task
```bash
curl -X POST https://your-app.onrender.com/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Set up CI/CD pipeline",
    "description": "Configure GitHub Actions for automated deployment",
    "status": "TODO",
    "priority": "HIGH",
    "assignee": "Disha",
    "dueDate": "2026-06-15"
  }'
```

### Get All HIGH Priority Tasks
```bash
curl https://your-app.onrender.com/api/tasks?priority=HIGH
```

### Update Task Status
```bash
curl -X PUT https://your-app.onrender.com/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Set up CI/CD pipeline",
    "status": "IN_PROGRESS",
    "priority": "HIGH"
  }'
```

---

## Sample Response

```json
{
  "id": 1,
  "title": "Set up CI/CD pipeline",
  "description": "Configure GitHub Actions for automated deployment",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "assignee": "Disha",
  "dueDate": "2026-06-15",
  "createdAt": "2026-05-26T10:30:00",
  "updatedAt": "2026-05-26T11:00:00"
}
```

---

## Error Handling

All errors return a consistent JSON format:

```json
{
  "timestamp": "2026-05-26T10:30:00",
  "status": 404,
  "error": "Task Not Found",
  "messages": ["Task not found with ID: 99"]
}
```

| Status Code | Scenario |
|---|---|
| `201 Created` | Task successfully created |
| `204 No Content` | Task successfully deleted |
| `400 Bad Request` | Validation failure (missing required fields) |
| `404 Not Found` | Task ID does not exist |
| `500 Internal Server Error` | Unexpected server error |

---

## Running Locally

### Prerequisites
- Java 21+
- Maven

### Steps

```bash
# Clone the repository
git clone https://github.com/Dishasri2004/task-manager-api.git
cd task-manager-api

# Run (uses H2 in-memory DB automatically — no DB setup needed)
mvn spring-boot:run

# API is available at:
http://localhost:8080/api/tasks

# H2 Database Console (local only):
http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:taskdb  |  User: sa  |  Password: (blank)
```

---

## Deployment (Render)

1. Push code to GitHub
2. Go to [render.com](https://render.com) → New → Blueprint
3. Connect your GitHub repo — Render reads `render.yaml` automatically
4. It creates the web service + PostgreSQL database and links them
5. Done — live URL provided by Render

---

## Key Design Decisions

- **DTO pattern** — separates API contract from database schema; prevents over-posting
- **Global exception handler** — centralised error responses instead of try-catch blocks everywhere
- **Enum for Status/Priority** — type-safe, no invalid string values possible
- **@PrePersist / @PreUpdate** — auto-managed timestamps without manual calls
- **Interface-based repository** — Spring Data JPA auto-implements query methods from names
