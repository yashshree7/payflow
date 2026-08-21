# PayFlow – Digital Wallet Backend System

## 📌 Project Overview

**PayFlow** is a secure digital wallet backend application developed using **Java and Spring Boot**. The application provides REST APIs for user authentication, wallet management, money transfers, and transaction history.

The project demonstrates the implementation of a real-world backend system with **JWT-based authentication, Spring Security, Spring Data JPA, MySQL, REST APIs, validation, and exception handling**.

---

## 🚀 Features

* User registration
* User login with JWT authentication
* Secure API access using Spring Security
* Automatic wallet creation for users
* Wallet balance management
* Add money to wallet
* Transfer money between wallets
* Insufficient balance validation
* Transaction history
* Transaction status tracking
* Input validation
* Global exception handling
* Password encryption
* Database persistence using MySQL
* RESTful API architecture

---

## 🛠️ Technology Stack

| Technology         | Purpose                        |
| ------------------ | ------------------------------ |
| Java 17            | Programming Language           |
| Spring Boot        | Backend Framework              |
| Spring Security    | Authentication & Authorization |
| JWT                | Token-Based Authentication     |
| Spring Data JPA    | Database Access                |
| Hibernate          | ORM                            |
| MySQL              | Relational Database            |
| Maven              | Build & Dependency Management  |
| REST API           | Client-Server Communication    |
| Jakarta Validation | Input Validation               |
| IntelliJ IDEA      | Development Environment        |
| Postman            | API Testing                    |
| Git & GitHub       | Version Control                |

---

## 🏗️ Project Architecture

PayFlow follows a layered backend architecture:

```text
Client / Postman
       │
       ▼
REST Controller
       │
       ▼
Service Layer
       │
       ▼
Repository Layer
       │
       ▼
MySQL Database
```

### Main Layers

**Controller Layer**

* Handles HTTP requests and responses.
* Provides REST API endpoints.

**Service Layer**

* Contains business logic.
* Handles wallet operations and transactions.

**Repository Layer**

* Communicates with the database using Spring Data JPA.

**Entity Layer**

* Represents database tables.

**DTO Layer**

* Transfers request and response data between the client and application.

**Security Layer**

* Handles JWT authentication and authorization.

---

## 🔐 Authentication & Security

PayFlow uses **Spring Security and JSON Web Tokens (JWT)** to secure protected APIs.

### Authentication Flow

```text
User
 │
 │ Register
 ▼
User Account Created
 │
 │ Login
 ▼
Credentials Verified
 │
 ▼
JWT Token Generated
 │
 ▼
Client Sends JWT with Requests
 │
 ▼
JWT Filter Validates Token
 │
 ▼
Protected API Access Granted
```

Protected APIs require the JWT token in the request header:

```text
Authorization: Bearer <JWT_TOKEN>
```

Passwords are securely stored using password encryption rather than plain text.

---

## 💰 Wallet Management

Each registered user can have a wallet associated with their account.

Wallet functionality includes:

* Viewing wallet balance
* Adding money
* Sending money
* Checking available balance
* Preventing transactions when the wallet has insufficient funds

---

## 💸 Money Transfer

Users can transfer money from their wallet to another user's wallet.

The transfer process validates:

1. Sender authentication
2. Receiver availability
3. Transfer amount
4. Sender wallet balance
5. Transaction creation
6. Wallet balance updates

If the sender does not have sufficient balance, the transaction is rejected.

---

## 📜 Transaction History

PayFlow maintains transaction records for wallet operations.

Transaction information can include:

* Transaction ID
* Sender
* Receiver
* Amount
* Transaction type
* Transaction status
* Transaction date/time

Users can retrieve their transaction history through the transaction API.

---

## 🔗 API Endpoints

### Authentication

| Method | Endpoint             | Description                        |
| ------ | -------------------- | ---------------------------------- |
| POST   | `/api/auth/register` | Register a new user                |
| POST   | `/api/auth/login`    | Authenticate user and generate JWT |

### Wallet

| Method | Endpoint                 | Description         |
| ------ | ------------------------ | ------------------- |
| GET    | `/api/wallets/balance`   | View wallet balance |
| POST   | `/api/wallets/add-money` | Add money to wallet |

### Transactions

| Method | Endpoint                    | Description              |
| ------ | --------------------------- | ------------------------ |
| POST   | `/api/transactions`         | Transfer money           |
| GET    | `/api/transactions/history` | View transaction history |

> Note: Endpoint details may vary according to the final controller implementation in the project.

---

## 🗄️ Database

PayFlow uses **MySQL** for persistent data storage.

The database stores information related to:

* Users
* Wallets
* Transactions

The application uses:

* Spring Data JPA
* Hibernate
* MySQL
* Entity relationships

to manage database operations.

---

## ⚙️ Configuration

The application uses Spring Boot configuration files.

Sensitive configuration such as database credentials should be kept in local configuration and should **not be committed to GitHub**.

An example configuration file can be provided as:

```text
application-example.properties
```

Developers can create their own local:

```text
application.properties
```

and provide their local database credentials.

---

## ▶️ How to Run the Project

### Prerequisites

Make sure the following are installed:

* Java 17
* MySQL
* Git
* IntelliJ IDEA or another Java IDE

Maven Wrapper is included with the project, so Maven does not need to be installed separately.

---

### Step 1: Clone the Repository

```bash
git clone https://github.com/yashshree7/payflow.git
```

---

### Step 2: Open the Project

Open the repository in IntelliJ IDEA.

Navigate to:

```text
payflow/payflow/
```

and open the Spring Boot project.

---

### Step 3: Configure MySQL

Create the required MySQL database.

Then configure your local database connection in:

```text
application.properties
```

Do not commit credentials or other sensitive information to GitHub.

---

### Step 4: Run the Application

Using Maven Wrapper:

### Windows

```bash
mvnw.cmd spring-boot:run
```

or run the main Spring Boot application class directly from IntelliJ IDEA.

---

### Step 5: Test the APIs

Use **Postman** to test the REST APIs.

Typical flow:

```text
Register User
      ↓
Login
      ↓
Copy JWT Token
      ↓
Authorize Protected APIs
      ↓
Check Wallet
      ↓
Add Money
      ↓
Transfer Money
      ↓
View Transaction History
```

---

## 🧪 API Testing

The PayFlow APIs were tested using **Postman**.

Testing includes:

* Successful user registration
* Successful login
* JWT authentication
* Wallet balance retrieval
* Adding money
* Successful money transfer
* Insufficient wallet balance handling
* Transaction history retrieval
* Validation and error responses

---

## 📁 Project Structure

```text
payflow/
│
├── documentation/
│
├── payflow/
│   │
│   ├── .mvn/
│   │   └── wrapper/
│   │
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── yashshree/
│   │   │   │           └── payflow/
│   │   │   │
│   │   │   └── resources/
│   │   │
│   │   └── test/
│   │
│   ├── .gitignore
│   ├── .gitattributes
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
│
└── .gitignore
```

---

## 🔒 Security Considerations

The project follows basic security practices including:

* JWT-based authentication
* Password encryption
* Protected REST endpoints
* Authentication filtering
* Input validation
* Exception handling
* Sensitive configuration excluded from Git

Sensitive files such as local application configuration should not be uploaded to the public repository.

---

## 📈 Future Enhancements

Possible future improvements include:

* Refresh token implementation
* Email verification
* Password reset functionality
* Role-based administration
* Transaction pagination
* Wallet-to-bank transfers
* Transaction notifications
* API documentation using Swagger/OpenAPI
* Docker support
* Cloud deployment
* Automated unit and integration testing
* CI/CD pipeline

---

## 🎯 Project Outcome

PayFlow demonstrates the development of a secure and functional **digital wallet backend system** using modern Java backend technologies.

The project provides practical experience in:

* Java
* Spring Boot
* Spring Security
* JWT Authentication
* REST API development
* Spring Data JPA
* Hibernate
* MySQL
* DTO-based architecture
* Validation
* Exception handling
* Git and GitHub
* API testing with Postman

---

## 👩‍💻 Author

**Yashshree Shah**

Computer Engineering Graduate

GitHub: [yashshree7](https://github.com/yashshree7)

---

## ⭐ Project

If you find this project useful, consider giving the repository a ⭐ on GitHub.
