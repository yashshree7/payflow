# PayFlow — Secure Digital Wallet Backend

## 1. Project Overview

PayFlow is a secure digital wallet backend application developed using Java and Spring Boot.

The application provides REST APIs for user authentication, wallet management, money transfers, and transaction history.

JWT-based authentication is used to secure protected APIs.

---

# 2. Features

The PayFlow application provides:

* User registration
* User login
* JWT authentication
* Secure password handling
* Wallet management
* Wallet balance checking
* Money transfer
* Insufficient balance validation
* Transaction history
* REST APIs
* Request validation
* Database persistence
* Spring Security

---

# 3. Technology Stack

| Technology      | Purpose                         |
| --------------- | ------------------------------- |
| Java            | Backend programming             |
| Spring Boot     | Application framework           |
| Spring Security | Application security            |
| JWT             | Authentication                  |
| Spring Data JPA | Database access                 |
| Hibernate       | ORM                             |
| MySQL           | Database                        |
| Maven           | Build and dependency management |
| Postman         | API testing                     |
| IntelliJ IDEA   | Development environment         |
| Git/GitHub      | Version control                 |

---

# 4. Architecture

PayFlow follows a layered architecture:

```text id="i0dz9m"
Client
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
MySQL Database
```

For protected APIs:

```text id="v6v3di"
Client
   ↓
JWT Filter
   ↓
Spring Security
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
Database
```

---

# 5. Main APIs

| Method | Endpoint                    | Description              |
| ------ | --------------------------- | ------------------------ |
| POST   | `/api/auth/register`        | Register a user          |
| POST   | `/api/auth/login`           | Login and generate JWT   |
| GET    | `/api/wallets`              | Get wallet balance       |
| POST   | `/api/transactions`         | Transfer money           |
| GET    | `/api/transactions/history` | View transaction history |

---

# 6. Authentication

The application uses JWT-based authentication.

After successful login, the server generates a JWT token.

The token must be included in the Authorization header when accessing protected APIs.

```text id="0ak9ml"
Authorization: Bearer <JWT_TOKEN>
```

---

# 7. Wallet Management

Each user has a wallet associated with their account.

The wallet API allows an authenticated user to retrieve their wallet information and current balance.

---

# 8. Money Transfer

Authenticated users can transfer money to another user.

Before completing a transaction, the application verifies the sender's wallet balance.

Transactions with insufficient balance are rejected.

Successful transactions are recorded in the database.

---

# 9. Transaction History

Users can retrieve their transaction history through:

```text id="tqu1r7"
GET /api/transactions/history
```

The API returns transaction information associated with the authenticated user.

---

# 10. API Testing

The PayFlow APIs were tested using Postman.

The testing covers:

* Registration
* Login
* JWT authentication
* Wallet balance
* Money transfer
* Insufficient balance
* Transaction history
* Invalid authentication
* Request validation

---

# 11. Security

PayFlow uses Spring Security and JWT to protect sensitive operations.

Security features include:

* JWT authentication
* JWT validation
* Password encoding
* Protected REST endpoints
* Authentication filtering
* Unauthorized request handling

---

# 12. Project Documentation

Additional project documentation is available in the `documentation` folder.

The documentation covers:

* API documentation
* Testing
* Security
* Database
* Project structure
* Project outcome
* GitHub
* Screenshots

---

# 13. Future Enhancements

Possible future improvements include:

* Swagger/OpenAPI documentation
* Admin dashboard
* Role-based access control
* Transaction pagination
* Advanced transaction filtering
* Email notifications
* Automated testing
* Docker deployment
* Cloud deployment
* Frontend application

---

# 14. Conclusion

PayFlow demonstrates the development of a secure and functional digital wallet backend using Java and Spring Boot.

The project combines REST API development, JWT authentication, Spring Security, database persistence, wallet management, financial transactions, validation, and API testing into a complete backend application.
