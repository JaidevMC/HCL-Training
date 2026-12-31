# Day-38: JWT Authentication & Authorization

## Project Overview

This project implements JWT (JSON Web Token) based authentication and authorization in the Books API using Spring Boot and Spring Security.

It provides secure user login, access-token validation, refresh-token rotation, logout, and protection against unauthorized access.

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- Flyway Migration
- JSON Web Token (JWT)
- JJWT 0.12.6
- Maven
- Swagger / OpenAPI
- Postman

## Features Implemented

### 1. User Authentication
- User registration and login.
- Password encryption using BCrypt.
- Username and password validation.
- JWT-based authentication.

### 2. Access Token
- Generates JWT access tokens after successful login.
- Access token expiration: 5 minutes.
- Validates tokens using a JWT authentication filter.
- Rejects expired and tampered tokens.

### 3. Refresh Token
- Refresh token expiration: 7 days.
- Generates new access and refresh tokens.
- Implements refresh-token rotation.
- Stores hashed refresh tokens in the database.
- Revokes previous refresh tokens during rotation.

### 4. Logout
- Provides a logout endpoint.
- Revokes the supplied refresh token.
- Prevents reuse of revoked refresh tokens.

### 5. Spring Security
- Stateless authentication.
- Custom JWT authentication filter using `OncePerRequestFilter`.
- BCrypt password encoding.
- Protected API endpoints.
- Role-based authorization.

## Authentication Flow

1. User submits username and password.
2. Backend verifies user credentials.
3. Backend generates an access token and refresh token.
4. Refresh-token hash is stored in MySQL.
5. Client sends the access token in the Authorization header.
6. JWT filter validates the token.
7. When the access token expires, the client requests a new token using the refresh token.
8. The old refresh token is revoked and replaced.
9. During logout, the refresh token is revoked.

## API Endpoints

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/auth/register` | Register a new user | Public |
| POST | `/api/auth/login` | Authenticate user | Public |
| GET | `/api/auth/me` | Get current authenticated user | Authenticated |
| POST | `/api/auth/refresh` | Generate new tokens | Public with valid refresh token |
| POST | `/api/auth/logout` | Revoke refresh token | Public with refresh token |

## Token Configuration

| Token | Expiration | Purpose |
|---|---|---|
| Access Token | 5 minutes | Access protected APIs |
| Refresh Token | 7 days | Generate new access tokens |

JWT configuration is maintained in `application.properties`.

**Security note:** Configure a strong JWT secret through an environment variable. Do not commit production secrets to Git.

## Database Changes

A new database table is created using Flyway migration.

### refresh_tokens

| Column | Description |
|---|---|
| id | Primary key |
| token_hash | Hashed refresh token |
| expiry_date | Refresh token expiration |
| revoked | Revocation status |
| user_id | Associated user ID |

Migration file:

`src/main/resources/db/migration/V5__create_refresh_tokens_table.sql`

## Project Structure

```text
booksapi/
├── src/
│   ├── main/
│   │   ├── java/com/example/booksapi/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── db/migration/
│   │       └── application.properties
│   └── test/
├── docs/
│   └── jwt-auth-flow.md
├── screenshots/
├── pom.xml
└── README.md
```

## Running the Application

### Prerequisites

- Java 21
- MySQL
- Maven
- Postman

### Step 1: Configure Database

Update `application.properties` with your MySQL database configuration.

### Step 2: Configure JWT Secret

Set the `JWT_SECRET` environment variable with a secure secret.

### Step 3: Build the Project

```bash
./mvnw clean compile
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean compile
```

### Step 4: Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

Application URL:

`http://localhost:8080`

## Postman Testing

The following scenarios are used to verify JWT authentication:

1. Successful login.
2. Access protected endpoint using a valid access token.
3. Refresh access token.
4. Reject previously rotated refresh token.
5. Successful logout.
6. Reject revoked refresh token.
7. Reject tampered access token.
8. Reject expired access token.
9. Reject requests without an access token.
10. Verify role-based authorization.

## Screenshots

All project screenshots are stored in:

`screenshots/`

Screenshots cover project configuration, JWT implementation, authentication API testing, token rotation, logout, authorization, and build results.

## Learning Outcomes

- Understanding authentication and authorization.
- Implementing JWT authentication in Spring Security.
- Creating and validating JWT access tokens.
- Implementing refresh-token rotation and revocation.
- Understanding stateless security.
- Protecting REST APIs.
- Testing authentication scenarios using Postman.
- Understanding common JWT security risks.

## Conclusion

Day-38 demonstrates JWT-based authentication and authorization in a Spring Boot REST API, including secure token validation, refresh-token rotation, logout, and protected API access.