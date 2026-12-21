# Assignment 7 – Spring Security and JWT Authentication

## Project Overview

This project demonstrates authentication and role-based authorization using Spring Boot, Spring Security, and JSON Web Tokens (JWT).

The application supports two roles:
- ADMIN
- STUDENT

It provides public and protected REST API endpoints.

## Technologies Used

- Java 21
- Spring Boot 4.2.1
- Spring Security
- Spring Data JPA
- MySQL
- JWT (JSON Web Token)
- Maven
- Postman

## Project Structure

src/main/java/com/example/jwtsecurity/
│
├── config/
│   ├── SecurityConfig.java
│   └── DataInitializer.java
│
├── controller/
│   ├── AuthController.java
│   └── TestController.java
│
├── dto/
│   ├── LoginRequest.java
│   └── LoginResponse.java
│
├── entity/
│   └── User.java
│
├── repository/
│   └── UserRepository.java
│
├── security/
│   ├── JwtService.java
│   └── JwtAuthenticationFilter.java
│
└── service/
    ├── AuthService.java
    └── CustomUserDetailsService.java

## Features

1. User authentication using username and password.
2. JWT token generation after successful login.
3. BCrypt password encryption.
4. Stateless session management.
5. JWT signature validation.
6. Token expiration.
7. Role-based authorization for ADMIN and STUDENT.
8. Public and protected REST API endpoints.

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE jwt_security_db;
```

Configure the following environment variables in IntelliJ Run Configuration:

- `DB_PASSWORD` – Your MySQL password.
- `JWT_SECRET` – A Base64-encoded JWT secret.

The application reads these values from `application.properties`.

**Never commit actual passwords or JWT secrets to GitHub.**

## Test Credentials

For local testing only:

| Role | Username | Password |
|---|---|---|
| ADMIN | admin | admin123 |
| STUDENT | student | student123 |

## API Endpoints

### Authentication

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/login` | Public |

### Public Endpoint

| Method | Endpoint | Access |
|---|---|---|
| GET | `/api/test/public` | Public |

### Protected Endpoints

| Method | Endpoint | Required Role |
|---|---|---|
| GET | `/api/test/admin` | ADMIN |
| GET | `/api/test/student` | STUDENT |
| GET | `/api/test/user` | ADMIN or STUDENT |

## How to Test

1. Start the Spring Boot application.
2. Open Postman.
3. Send a POST request to `/api/auth/login`.
4. Provide the username and password in JSON format.
5. Copy the generated JWT token.
6. Select Bearer Token authorization for protected endpoints.
7. Paste the token and send the request.
8. Verify the response and HTTP status code.

Example login request:

{
  "username": "admin",
  "password": "admin123"
}

## JWT Security Concepts

### Token Expiration

The access token expires after 15 minutes (900000 milliseconds).

### Signature Validation

The server validates the JWT signature using a secret key to detect token modification.

### Refresh Token Risks

A stolen refresh token can allow attackers to generate new access tokens. Refresh-token rotation, expiration, secure storage, and revocation help reduce these risks.

## Testing Results

The following scenarios were tested using Postman:

- Successful ADMIN login.
- Successful STUDENT login.
- Public endpoint access without a token.
- ADMIN access to the ADMIN endpoint.
- STUDENT access to the STUDENT endpoint.
- STUDENT denied access to the ADMIN endpoint.
- Both roles accessing the common endpoint.
- Invalid token rejected by the application.

## Conclusion

This project demonstrates JWT-based authentication, stateless security, and role-based authorization using Spring Security. It helps understand how to protect REST APIs and restrict access based on user roles.