# AIDRP Backend (Spring Boot)

Java Spring Boot backend for Disaster Response and Prediction Platform.

## Architecture

- **Main Application**: Microservice on port 8080

## Stack
- Spring Boot 3 (Web, Security, Data JPA)
- PostgreSQL + Flyway
- JWT Authentication
- springdoc-openapi (Swagger UI)

## Run


### 1. Start Main Application
```bash
mvn spring-boot:run
```
Access: http://localhost:8080

### 2. Swagger UI
http://localhost:8080/swagger-ui/index.html

## Auth
- Register: `POST /api/auth/register`
- Login: `POST /api/auth/login` -> returns JWT token
- Use `Authorization: Bearer <token>` header for secured endpoints.

## Modules
- Alerts: `/api/alerts`
- Resources & Allocation: `/api/resources`
- Data Ingestion: `/api/ingestion`

## Service Discovery
The main application registers itself with Eureka server automatically. View all registered services at http://localhost:8761

## Notes
- Default JPA ddl-auto is `update` for convenience. Prefer Flyway migrations for prod.
