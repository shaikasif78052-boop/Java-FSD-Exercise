# Spring Boot User Management – Exercise 01

This project follows the supplied Java FSD Exercise 01 PDF and the uploaded
**Spring Boot User Registration — Build Guide**.

## Technology
- Java 21
- Spring Boot 3.5.7
- Maven
- Jakarta Bean Validation
- BCrypt password hashing
- OpenAPI / Swagger UI
- In-memory `ArrayList` storage (no database in this exercise)

## Run
Install JDK 21 and Maven, then open a terminal in this folder:

```bash
java -version
mvn -version
mvn clean install
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

Swagger UI: http://localhost:8080/swagger-ui/index.html  
OpenAPI JSON: http://localhost:8080/v3/api-docs

## API endpoints

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/users/register` | Register user |
| GET | `/api/users` | List all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update profile (not password) |
| DELETE | `/api/users/{id}` | Delete user |

### Registration JSON
```json
{
  "firstName": "Arun",
  "lastName": "Kumar",
  "email": "arun@example.com",
  "password": "StrongPass123",
  "mobileNumber": "9876543210"
}
```

### Update JSON
```json
{
  "firstName": "Arun Raj",
  "lastName": "Kumar",
  "email": "arun@example.com",
  "mobileNumber": "9876543210"
}
```

## Important scope note
This is the ArrayList edition described in the uploaded guide. Data is lost
when the application stops or restarts. Passwords are BCrypt-hashed and are
never included in `UserResponse`. This exercise is not a complete login or
authentication system and does not use a database.

## Tests
```bash
mvn test
```
