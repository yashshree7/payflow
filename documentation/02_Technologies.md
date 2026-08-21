# PayFlow — Technologies Used

## 1. Programming Language

### Java

PayFlow is developed using Java as the primary programming language.

Java is used for:

- Backend application development
- Business logic implementation
- Object-Oriented Programming
- Exception handling
- Data processing
- Security implementation

---

# 2. Framework

## Spring Boot

Spring Boot is used to develop the backend application and REST APIs.

Spring Boot provides:

- REST API development
- Dependency Injection
- Application configuration
- Web application support
- Integration with Spring Security
- Integration with JPA/Hibernate

---

# 3. REST API

PayFlow exposes RESTful APIs for communication between clients and the backend.

The APIs support operations such as:

- User registration
- User login
- Wallet creation
- Wallet balance checking
- Money transfer
- Transaction history

---

# 4. Spring Data JPA

Spring Data JPA is used for database access and persistence.

It provides:

- Repository-based database operations
- CRUD operations
- Entity management
- Query support
- Integration with Hibernate

---

# 5. Hibernate

Hibernate is used as the JPA implementation for Object-Relational Mapping (ORM).

It maps Java entities to database tables and simplifies database operations.

---

# 6. MySQL

MySQL is used as the relational database for storing application data.

The database stores information related to:

- Users
- Wallets
- Transactions

---

# 7. Spring Security

Spring Security is used to secure the PayFlow application.

It provides:

- Authentication
- Authorization
- Protected API endpoints
- Security filters
- User authentication management

---

# 8. JWT Authentication

JSON Web Token (JWT) is used for stateless authentication.

After successful login:

1. The user provides valid credentials.
2. The backend authenticates the user.
3. A JWT token is generated.
4. The client sends the token with protected API requests.
5. The JWT filter validates the token.
6. The request is allowed to access protected resources.

---

# 9. Maven

Maven is used as the project build and dependency management tool.

It manages:

- Project dependencies
- Build configuration
- Plugins
- Application packaging

The project configuration is maintained in:

`pom.xml`

---

# 10. IntelliJ IDEA

IntelliJ IDEA is used as the primary development environment.

It is used for:

- Writing Java code
- Managing the Spring Boot project
- Running the application
- Debugging
- Managing project files
- Testing APIs

---

# 11. API Testing

The PayFlow REST APIs are tested using an API testing client.

API testing is used to verify:

- User registration
- User login
- JWT authentication
- Wallet operations
- Money transfers
- Transaction history
- Validation and error responses

---

# 12. Git

Git is used for source code version control.

It helps to:

- Track code changes
- Maintain project history
- Create commits
- Manage source code versions

---

# 13. Technology Summary

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend application framework |
| REST API | Client-server communication |
| Spring Data JPA | Database access |
| Hibernate | ORM |
| MySQL | Relational database |
| Spring Security | Application security |
| JWT | Authentication |
| Maven | Build and dependency management |
| IntelliJ IDEA | Development environment |
| API Testing Client | REST API testing |
| Git | Version control |

---

# Conclusion

The PayFlow project combines Java, Spring Boot, REST APIs, JPA/Hibernate, MySQL, Spring Security, and JWT to implement a secure digital wallet backend.

These technologies provide the foundation for developing a scalable and maintainable backend application.