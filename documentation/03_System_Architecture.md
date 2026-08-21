# PayFlow — System Architecture

## 1. Overview

PayFlow follows a layered backend architecture based on Spring Boot.

The application separates responsibilities into different layers so that the code is easier to maintain, test, and extend.

The main layers are:

- Controller Layer
- Service Layer
- Repository Layer
- Entity Layer
- Security Layer
- Database Layer

---

# 2. High-Level Architecture

```text
                Client / API Testing Tool
                         |
                         |
                         v
                +------------------+
                |   REST API       |
                |   Controllers    |
                +------------------+
                         |
                         v
                +------------------+
                |   Service Layer  |
                | Business Logic   |
                +------------------+
                         |
                         v
                +------------------+
                | Repository Layer |
                | Spring Data JPA  |
                +------------------+
                         |
                         v
                +------------------+
                |     MySQL        |
                |    Database      |
                +------------------+


3. Controller Layer

The Controller layer handles incoming HTTP requests.

Responsibilities include:

Receiving API requests
Validating request data
Calling service methods
Returning HTTP responses
Mapping API endpoints

Examples of controllers include:

Authentication Controller
Wallet Controller
Transaction Controller
4. Service Layer

The Service layer contains the main business logic of the application.

Responsibilities include:

Processing business operations
Validating business rules
Managing wallet operations
Processing transactions
Checking wallet balance
Coordinating database operations

The service layer acts as the main bridge between controllers and repositories.

5. Repository Layer

The Repository layer communicates with the database.

Spring Data JPA repositories are used to perform database operations.

Responsibilities include:

Creating records
Reading records
Updating records
Deleting records
Searching database records

Repositories reduce the amount of SQL code required by the application.

6. Entity Layer

The Entity layer represents database tables as Java objects.

Entities are mapped using JPA annotations.

Examples include:

User
Wallet
Transaction

Each entity represents a corresponding database structure.

7. Security Layer

The Security layer protects the application from unauthorized access.

Spring Security and JWT are used to implement authentication.

The security flow is:

Client
   |
   | Login credentials
   v
Authentication API
   |
   v
User Authentication
   |
   v
JWT Token Generated
   |
   v
Client stores token
   |
   | Bearer Token
   v
JWT Security Filter
   |
   v
Token Validation
   |
   v
Protected Controller
8. JWT Filter

The JWT filter intercepts incoming requests to protected endpoints.

The filter:

Reads the Authorization header.
Extracts the Bearer token.
Validates the JWT.
Extracts the user identity.
Loads the user details.
Creates the authenticated security context.
Allows the request to continue.

If the token is invalid or missing for a protected endpoint, access is denied.

9. Database Architecture

MySQL is used as the persistent storage layer.

The main data relationships are:

User
 |
 | 1
 |
 | 1
 v
Wallet
 |
 | 1
 |
 | Many
 v
Transaction

A user owns a wallet, and the wallet can be associated with multiple transactions.

10. Transaction Flow

A typical money transfer request follows this flow:

Client
   |
   v
Transaction Controller
   |
   v
Transaction Service
   |
   |-- Check Sender
   |
   |-- Check Receiver
   |
   |-- Check Wallet Balance
   |
   |-- Deduct Amount
   |
   |-- Add Amount
   |
   |-- Create Transaction
   |
   v
Repository
   |
   v
MySQL Database
11. Error Handling

The application handles invalid requests and business errors.

Examples include:

Invalid authentication
Invalid JWT token
User not found
Wallet not found
Insufficient wallet balance
Invalid transaction amount
Validation errors

Appropriate HTTP responses are returned to the client.

12. Architecture Benefits

The layered architecture provides several advantages:

Separation of concerns
Easier maintenance
Better code organization
Reusable business logic
Easier testing
Improved scalability
Easier debugging
Clear responsibility for each component
Conclusion

The PayFlow application uses a layered Spring Boot architecture with REST controllers, service classes, repositories, JPA entities, Spring Security, JWT authentication, and MySQL.

This architecture provides a clean separation between API handling, business logic, security, data access, and persistent storage.