# Employee Management API

A simple **Employee Management REST API** built using **Spring Boot**, following the **Layered Architecture** design pattern. This project demonstrates CRUD operations, DTO mapping, RESTful API design, and in-memory database integration using H2.


## Live Demo

- **Swagger UI:** https://employee-management-system-qyu3.onrender.com/swagger-ui/index.html
- **OpenAPI Specification:** https://employee-management-system-qyu3.onrender.com/v3/api-docs


## Features

- Create a new employee
- Retrieve all employees
- Retrieve an employee by ID
- Update employee details
- Delete an employee
- Interactive API documentation using Swagger UI
- H2 in-memory database
- Layered architecture implementation

---

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Swagger / OpenAPI (springdoc-openapi)

---

## Project Structure

```
Client
   │
   ▼
Controller
   │
   ▼
Service
   │
   ├── Mapper (DTO ↔ Entity)
   ▼
Repository
   │
   ▼
H2 Database
```

### Layer Responsibilities

- **Controller** → Handles incoming HTTP requests and responses.
- **Service** → Contains business logic.
- **Mapper** → Converts Entity ↔ DTO.
- **Repository** → Communicates with the database using Spring Data JPA.
- **H2 Database** → Stores employee data in memory.

---

## Project Structure

```
src
└── main
    ├── java
    │   └── com.cognizant.EmpManagement
    │       ├── config
    │       ├── controller
    │       ├── dto
    │       ├── entity
    │       ├── mapper
    │       ├── repository
    │       ├── service
    │       └── EmpManagementApplication.java
    │
    └── resources
        └── application.properties
```

---

## REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employee` | Get all employees |
| GET | `/employee/{id}` | Get employee by ID |
| POST | `/employee` | Create a new employee |
| PUT | `/employee/{id}` | Update an existing employee |
| DELETE | `/employee/{id}` | Delete an employee |

---

## Swagger Documentation

Once the application is running:

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI Specification:

```
http://localhost:8080/v3/api-docs
```

---

## H2 Database Console

```
http://localhost:8080/h2-console
```

Example Configuration:

```
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password:
```

---

## Getting Started

### Clone the repository

```bash
git clone https://github.com/AdwaitPatel/simple_emp_management_crud_spring_boot.git
```

### Navigate to the project

```bash
cd EmpManagement
```

### Run the application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

## Sample Employee JSON

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "age": 21,
  "salary": 60000
}
```

---

## Learning Outcomes

This project helped me understand:

- Spring Boot fundamentals
- REST API development
- Spring Data JPA
- DTO Pattern
- Entity-DTO Mapping
- Layered Architecture
- Dependency Injection
- CRUD Operations
- H2 Database integration
- Swagger/OpenAPI documentation

---

## Future Improvements

- MySQL/PostgreSQL support
- Global Exception Handling
- Bean Validation
- Pagination & Sorting
- Search APIs
- Authentication & Authorization (Spring Security + JWT)
- Docker support
- Unit & Integration Testing

---
