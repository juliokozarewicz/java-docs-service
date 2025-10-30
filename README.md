# Java Docs Service

Lightweight Java 21 microservice for serving API documentation.  
Supports Elements, Swagger UI, Redocly, and generates OpenAPI JSON.

## Features

- Serve API docs in multiple formats: Swagger, Redocly, Elements.
- Generate OpenAPI JSON automatically.
- JWT authentication support for secure endpoints.
- Standardized error responses (400, 401, 422, 429, 500, 503).

## Environment Variables

```properties
APPLICATION_TITLE=title
PUBLIC_DOMAIN=www.domain.com
PRIVATE_DOMAIN=192.147.0.85
DOCUMENTATION_PORT=8080
DOCUMENTATION_BASE_URL=api/v1/documentation