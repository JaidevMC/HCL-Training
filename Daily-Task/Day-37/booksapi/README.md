# Day-37: Authentication and Authorization

## 1. Objective

Implement authentication and role-based authorization in the Books API using Spring Security.

## 2. Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- Flyway
- BCrypt Password Encoder
- Maven
- Postman

## 3. Features Implemented

1. Database-based user authentication.
2. User registration with BCrypt password encryption.
3. USER and ADMIN roles.
4. HTTP Basic authentication.
5. URL-based authorization.
6. Method-level authorization using `@PreAuthorize`.
7. Custom JSON responses for 401 Unauthorized and 403 Forbidden.
8. Public user registration.
9. Admin account initialization.

## 4. Authorization Rules

| Operation | USER | ADMIN |
|---|---|---|
| View authors | Allowed | Allowed |
| Create author | Denied | Allowed |
| Update author | Denied | Allowed |
| Delete author | Denied | Allowed |
| View books by author | Allowed | Allowed |

## 5. Security Implementation

- `SecurityConfig.java` – Security filter chain and authorization configuration.
- `CustomUserDetailsService.java` – Loads users from MySQL.
- `AuthService.java` – Handles user registration.
- `AuthController.java` – Provides registration and current-user endpoints.
- `PasswordEncoder` – Encrypts passwords using BCrypt.
- `CustomAuthenticationEntryPoint.java` – Handles unauthorized requests.
- `CustomAccessDeniedHandler.java` – Handles forbidden requests.

## 6. Testing

Postman was used to verify registration, authentication, and role-based authorization.

| Test | Expected Status |
|---|---|
| User registration | 201 Created |
| Current user | 200 OK |
| USER views authors | 200 OK |
| USER creates author | 403 Forbidden |
| ADMIN creates author | 201 Created |
| ADMIN updates author | 200 OK |
| ADMIN deletes author | 204 No Content |
| Unauthenticated access | 401 Unauthorized |

## 7. Conclusion

Successfully implemented Spring Security authentication and role-based authorization in the Books API. User passwords are stored using BCrypt hashing, and access to author management operations is restricted according to user roles.