# PayFlow — Project Structure

## 1. Overview

The PayFlow application follows a layered Spring Boot architecture.

The project is organized into separate packages for controllers, services, repositories, entities, DTOs, security, and configuration.

---

# 2. Project Structure

The main project structure is:

```text
src
└── main
    ├── java
    │   └── com.yashshree.payflow
    │       ├── controller
    │       ├── service
    │       ├── repository
    │       ├── entity
    │       ├── dto
    │       ├── security
    │       ├── config
    │       └── PayflowApplication.java
    │
    └── resources
        ├── application.properties
        └── static
```

---

# 3. Controller Layer

The controller layer handles incoming HTTP requests.

Controllers expose REST API endpoints for:

* User authentication
* Wallet operations
* Money transfers
* Transaction history

Controllers receive requests and delegate business operations to the service layer.

---

# 4. Service Layer

The service layer contains the main business logic of the application.

Responsibilities include:

* User registration
* User authentication
* Wallet management
* Balance verification
* Money transfer processing
* Transaction processing
* Transaction history retrieval

---

# 5. Repository Layer

The repository layer communicates with the database through Spring Data JPA.

Repositories are responsible for operations such as:

* Finding users
* Saving users
* Finding wallets
* Updating wallet information
* Saving transactions
* Retrieving transaction history

---

# 6. Entity Layer

The entity layer contains classes that represent database tables.

Examples include:

```text
User
Wallet
Transaction
```

These classes are mapped to database tables using JPA annotations.

---

# 7. DTO Layer

DTOs (Data Transfer Objects) are used to transfer data between the client and the application.

They help separate API request and response data from database entities.

Examples include:

```text
LoginRequestDTO
TransactionRequestDTO
TransactionResponseDTO
```

---

# 8. Security Layer

The security package contains components responsible for authentication and JWT security.

Responsibilities include:

* JWT token generation
* JWT token validation
* Authentication filtering
* Loading user details
* Setting authenticated users in the security context

---

# 9. Configuration Layer

The configuration package contains application security and other configuration classes.

The security configuration defines:

* Public APIs
* Protected APIs
* Authentication requirements
* Password encoding
* JWT filter integration

---

# 10. Resources

The resources directory contains application configuration files.

The main configuration file is:

```text
application.properties
```

It contains configuration for:

* Database connection
* JPA and Hibernate
* Server configuration
* Other application properties

---

# 11. Application Flow

The general application flow is:

```text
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

For protected APIs, JWT authentication is processed before the request reaches the controller.

```text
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

# 12. Architectural Benefits

The layered architecture provides:

* Separation of concerns
* Easier maintenance
* Better code organization
* Reusable business logic
* Easier testing
* Improved scalability
* Clear responsibility for each component

---

# 13. Conclusion

The PayFlow project follows a structured layered architecture using Spring Boot, Spring Security, Spring Data JPA, Hibernate, and MySQL.

The separation of controllers, services, repositories, entities, DTOs, and security components makes the application easier to understand, maintain, test, and extend.
