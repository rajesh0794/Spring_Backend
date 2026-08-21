# Production-Level Spring Boot Authentication System

A complete, production-ready full-stack authentication system with a **Spring Boot 3 + Spring Security 6 + JWT + MySQL** backend and modern **HTML5/CSS3/JavaScript (Fetch API)** frontend.

---

## Architecture Overview

```text
Spring_Login/
│
├── frontend/                     # Frontend UI & Client Scripts
│   ├── index.html                # Entry portal
│   ├── login.html                # Sign-in page
│   ├── signup.html               # Registration page
│   ├── forgot-password.html      # Password reset request
│   ├── reset-password.html       # Set new password
│   ├── dashboard.html            # Protected user profile dashboard
│   ├── css/
│   │   └── style.css             # Glassmorphism dark/light design system
│   └── js/
│       ├── api.js                # Centralized fetch client & JWT manager
│       └── auth.js               # Form handlers & UI feedback
│
├── backend/                      # Spring Boot Application
│   ├── pom.xml                   # Maven dependencies
│   └── src/
│       └── main/
│           ├── java/com/example/app/
│           │   ├── AuthApplication.java
│           │   ├── config/       # SecurityConfig, CorsConfig, PasswordEncoderConfig
│           │   ├── controller/   # AuthController, UserController
│           │   ├── dto/          # Request/Response data transfer objects
│           │   ├── entity/       # User, Role, PasswordResetToken
│           │   ├── repository/   # UserRepository, PasswordResetTokenRepository
│           │   ├── security/     # JwtService, JwtAuthenticationFilter, CustomUserDetailsService
│           │   ├── service/      # AuthService, EmailService, UserService
│           │   └── exception/    # GlobalExceptionHandler, Custom Exceptions
│           └── resources/
│               └── application.properties
│
└── README.md
```

---

## 1. Database Setup (XAMPP MySQL)

1. Open **XAMPP Control Panel**.
2. Start the **MySQL** module (and Apache if needed for phpMyAdmin).
3. The application connects to:
   - **Host**: `localhost:3306`
   - **Database**: `spring_login`
   - **User**: `root`
   - **Password**: *(empty by default)*
   - Tables (`users`, `password_reset_tokens`) are automatically created and updated by Hibernate (`ddl-auto=update`).

---

## 2. Running the Spring Boot Backend

Open PowerShell or Command Prompt in the `backend/` directory:

```bash
cd backend
mvn spring-boot:run
```

Or build and run the jar:

```bash
mvn clean package -DskipTests
java -jar target/spring-login-backend-1.0.0.jar
```

The server will start on: **`http://localhost:8080`**

---

## 3. Running the Frontend

You can open `frontend/index.html` directly in your browser or serve it with VS Code Live Server / any static file server:

- **Login**: `frontend/login.html`
- **Signup**: `frontend/signup.html`
- **Forgot Password**: `frontend/forgot-password.html`
- **Dashboard**: `frontend/dashboard.html`

---

## 4. REST API Documentation

### Public Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/auth/register` | Register new user with name, email, password, role |
| `POST` | `/api/auth/login` | Authenticate with email & password; returns JWT |
| `POST` | `/api/auth/forgot-password` | Request password reset token |
| `POST` | `/api/auth/reset-password` | Reset password using valid token |
| `GET` | `/api/auth/verify-token?token=...` | Verify validity of a reset token |

### Protected Endpoints (Requires `Authorization: Bearer <token>`)

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/users/me` | Fetch authenticated user's profile |
| `GET` | `/api/admin/dashboard-stats` | Accessible by `ROLE_ADMIN` only |

---

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds passwo- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds passwo- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.
## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights
## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.
## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.


- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights


- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.


- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.


- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.


- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.


- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

## 5. Security Highlights

- **BCrypt Hashing**: 12 rounds password hashing.
- **Stateless Sessions**: JWT tokens signed using HMAC-SHA256 with user roles and expiration.
- **Anti-Enumeration**: Forgot password endpoint returns generic messages to prevent user enumeration.
- **One-Time Reset Tokens**: Expire in 15 minutes and cannot be reused.
- **CORS Configured**: Allows smooth cross-origin communication between frontend and backend during development.

