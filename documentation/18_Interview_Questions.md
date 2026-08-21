# PayFlow — Interview Questions

## 1. What is PayFlow?

PayFlow is a secure digital wallet backend application developed using Java and Spring Boot.

It provides APIs for user authentication, wallet management, money transfers, and transaction history.

---

## 2. Why did you use Spring Boot?

Spring Boot simplifies the development of Java backend applications by providing auto-configuration, dependency management, embedded server support, and easy integration with other Spring technologies.

---

## 3. Why did you use REST APIs?

REST APIs provide a standard way for clients to communicate with the backend using HTTP methods such as GET and POST.

PayFlow uses REST APIs to expose authentication, wallet, and transaction functionality.

---

## 4. How does authentication work in PayFlow?

The authentication flow is:

```text id="psr7lr"
User Login
    ↓
Validate Credentials
    ↓
Generate JWT
    ↓
Return JWT to Client
    ↓
Client Sends JWT
    ↓
JWT Filter Validates Token
    ↓
Protected API Access
```

---

## 5. Why did you use JWT?

JWT provides a stateless way to authenticate users.

The client sends the JWT with protected API requests, and the server validates the token before allowing access.

---

## 6. What is the purpose of the JWT filter?

The JWT filter intercepts incoming requests and checks whether a valid JWT token is present.

It extracts the token, validates it, identifies the user, and sets the authentication in the Spring Security context.

---

## 7. How are passwords stored?

Passwords should not be stored as plain text.

The application uses password encoding before storing passwords in the database.

During login, the entered password is compared with the encoded password.

---

## 8. What happens when a user transfers money?

The transaction flow is:

```text id="3b2tbb"
Authenticated User
       ↓
Validate Receiver
       ↓
Check Sender Balance
       ↓
Deduct Amount
       ↓
Credit Receiver
       ↓
Save Transaction
```

If the sender does not have enough balance, the transaction is rejected.

---

## 9. How do you handle insufficient balance?

Before transferring money, the application checks the sender's wallet balance.

If the requested amount is greater than the available balance, the transaction is rejected.

---

## 10. Why did you use BigDecimal for money?

`BigDecimal` is preferred for financial calculations because it provides accurate decimal arithmetic.

Using floating-point types such as `double` can introduce precision problems when handling monetary values.

---

## 11. What is JPA?

JPA stands for Java Persistence API.

It provides a standard way to map Java objects to relational database tables and perform database operations.

---

## 12. What is Hibernate?

Hibernate is an ORM framework and a popular implementation of JPA.

It maps Java entities to database tables and handles database persistence.

---

## 13. Why did you use DTOs?

DTOs, or Data Transfer Objects, are used to transfer data between the client and application.

They help separate API request and response models from database entities.

---

## 14. What is layered architecture?

The application follows a layered architecture:

```text id="2wq8fs"
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Each layer has a specific responsibility.

This improves maintainability, organization, and testability.

---

## 15. What is the role of the controller?

The controller handles HTTP requests and sends appropriate responses.

It receives client requests and delegates business logic to the service layer.

---

## 16. What is the role of the service layer?

The service layer contains the application's business logic.

For PayFlow, it handles operations such as wallet balance checks, money transfers, and transaction processing.

---

## 17. What is the role of the repository?

The repository layer communicates with the database.

Spring Data JPA repositories provide methods for saving, finding, updating, and retrieving application data.

---

## 18. How did you test the application?

Postman was used to test the REST APIs.

The application was tested for successful operations as well as error and security scenarios.

---

## 19. What security scenarios did you test?

The following scenarios were tested:

* Valid JWT token
* Missing JWT token
* Invalid JWT token
* Login with valid credentials
* Login with invalid credentials
* Access to protected APIs

---

## 20. What challenges did you face?

Some of the important development challenges included debugging authentication, validating JWT tokens, handling wallet balances, testing protected APIs, and ensuring that transaction operations behaved correctly.

These challenges helped improve practical debugging and backend development skills.

---

## 21. What would you improve in the project?

Future improvements could include:

* Swagger/OpenAPI
* Automated unit testing
* Integration testing
* Refresh tokens
* Role-based access control
* Admin dashboard
* Transaction pagination
* Docker deployment
* Cloud deployment
* Frontend integration

---

## 22. What did you learn from this project?

The project provided practical experience with:

* Java
* Spring Boot
* REST APIs
* Spring Security
* JWT
* JPA
* Hibernate
* MySQL
* Postman
* Git
* Layered architecture
* Debugging
* Backend development

---

## 23. How would you explain the project in an interview?

A concise explanation would be:

> PayFlow is a Java Spring Boot based digital wallet backend. I developed REST APIs for user registration, login, wallet management, money transfers, and transaction history. I implemented JWT-based authentication using Spring Security to protect the APIs. The application uses Spring Data JPA, Hibernate, and MySQL for persistence, and I tested the APIs using Postman.

---

## 24. Final Interview Tip

When explaining PayFlow in an interview, focus on:

1. The problem the application solves.
2. The technologies used.
3. The architecture.
4. JWT authentication and security.
5. Wallet and transaction business logic.
6. Database integration.
7. Testing and debugging.
8. Challenges faced and how they were solved.
