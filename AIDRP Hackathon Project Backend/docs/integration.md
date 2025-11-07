# Integration Guide

## Authentication
1. Register user
```
POST /api/auth/register
{
  "username": "admin",
  "password": "pass",
  "role": "ADMIN"
}
```
2. Login to get JWT token
```
POST /api/auth/login
{
  "username": "admin",
  "password": "pass"
}
```
Use `Authorization: Bearer <token>` for secured routes.

## Alerts
- Create
```
POST /api/alerts
{
  "title": "Flood Warning",
  "description": "River level rising",
  "severity": "HIGH"
}
```
- List: `GET /api/alerts`

## Resources
- Add resource
```
POST /api/resources
{
  "name": "Bottled Water",
  "type": "WATER",
  "quantity": 1000,
  "location": "Warehouse A"
}
```
- Allocate
```
POST /api/resources/allocate
{
  "resourceId": 1,
  "quantity": 200,
  "assignedTo": "Team Alpha"
}
```

## Data Ingestion
- Submit payloads from external systems
```
POST /api/ingestion
{
  "source": "SAP",
  "payload": "{...}"
}
```

## Swagger
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`




