# 📚 Library Management System

A backend Library Management System built using **Java**, **Spring Boot**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, and **MySQL**.

This project provides REST APIs for managing books, members, borrowing records, fines, and secure authentication with role-based access control.

---

## 🚀 Features

- 🔐 JWT Authentication
- 👥 Role-Based Authorization (ADMIN & USER)
- 📖 Book Management (CRUD)
- 👤 Member Management
- 📚 Borrow & Return Books
- 💰 Fine Management
- 🔍 Search Books by Title or Author
- ✅ Input Validation
- ⚠️ Global Exception Handling
- 📄 Swagger API Documentation

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Swagger / OpenAPI
- Postman
- Git & GitHub

---

## 📂 Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── config
 ├── filter
 ├── exception
 ├── util
 └── resources
```

---

## 🔑 Authentication

The application uses **JWT (JSON Web Token)** authentication.

### Register

```
POST /auth/register
```

### Login

```
POST /auth/login
```

Returns a JWT token.

Use the token in the Authorization header:

```
Bearer YOUR_JWT_TOKEN
```

---

## 📚 Book APIs

| Method | Endpoint |
|---------|----------|
| GET | /books |
| GET | /books/{id} |
| POST | /books |
| PUT | /books/{id} |
| DELETE | /books/{id} |
| GET | /books/search?keyword=java |

---

## 👤 Member APIs

| Method | Endpoint |
|---------|----------|
| GET | /members |
| GET | /members/{id} |
| POST | /members |
| PUT | /members/{id} |
| DELETE | /members/{id} |

---

## 📖 Borrow APIs

| Method | Endpoint |
|---------|----------|
| POST | /borrow |
| PUT | /borrow/return/{id} |
| GET | /borrow |

---

## 💰 Fine APIs

| Method | Endpoint |
|---------|----------|
| GET | /fines |
| PUT | /fines/pay/{id} |

---

## 📄 Swagger Documentation

After running the project:

```
http://localhost:8081/swagger-ui/index.html
```

---

## ⚙️ Installation

Clone the repository

```bash
git clone https://github.com/YOUR_GITHUB_USERNAME/library-management-system.git
```

Open the project

```bash
cd library-management-system
```

Configure MySQL in

```
application.properties
```

Run

```bash
mvn spring-boot:run
```

---

## 📸 Screenshots

- Swagger UI
- Login API
- Book APIs
- JWT Authentication

(Add screenshots here)

---

## 🔮 Future Enhancements

- Email Notifications
- Book Reservation
- Dashboard
- Reports
- Docker Support
- Unit Testing
- CI/CD Pipeline

---

## 👨‍💻 Author

**Rahul Maurya**

GitHub:
https://github.com/rahulmaurya563

LinkedIn:
https://www.linkedin.com/in/rahul-maurya-726005256