# PayFlow — Database Documentation

## 1. Overview

PayFlow uses a relational database to store user, wallet, and transaction information.

The application uses Spring Data JPA and Hibernate for database interaction.

---

# 2. Database Technology

The PayFlow application uses:

* MySQL
* Spring Data JPA
* Hibernate
* Jakarta Persistence (JPA)

---

# 3. User Table

The user table stores registered PayFlow user information.

Typical information includes:

* User ID
* Name
* Email
* Password
* Role

The email address is used to identify the user during authentication.

---

# 4. Wallet Table

The wallet table stores wallet information associated with users.

Typical information includes:

* Wallet ID
* User email
* Wallet balance

Each user has a wallet that is used for money transactions.

---

# 5. Transaction Table

The transaction table stores money transfer information.

Typical information includes:

* Transaction ID
* Sender
* Receiver
* Amount
* Transaction status
* Transaction date

This information is used to display transaction history.

---

# 6. Entity Relationships

The main entities in the PayFlow application are:

```text
User
  |
  |
  └── Wallet

User
  |
  |
  └── Transactions
        |
        ├── Sender
        |
        └── Receiver
```

The wallet is associated with a user, while transactions contain information about money transfers between users.

---

# 7. JPA and Hibernate

The application uses JPA annotations to map Java entities to database tables.

Hibernate acts as the JPA implementation and manages the communication between Java objects and database records.

This reduces the need to write SQL queries manually for common database operations.

---

# 8. Repository Layer

Spring Data JPA repositories are used to perform database operations.

Repositories provide methods for:

* Saving records
* Finding users
* Finding wallets
* Updating wallet balances
* Retrieving transactions
* Searching transaction history

---

# 9. Database Configuration

The database connection is configured in the Spring Boot application configuration.

The configuration contains information such as:

```text
Database URL
Database username
Database password
JPA configuration
Hibernate configuration
```

Sensitive database credentials should not be exposed in public repositories.

---

# 10. Transaction Data Integrity

Money transfer operations must maintain data consistency.

During a transaction:

1. The sender's wallet balance is checked.
2. The receiver's wallet is identified.
3. The required amount is deducted from the sender.
4. The amount is added to the receiver.
5. The transaction record is saved.

If a transaction cannot be completed successfully, the operation should not leave the wallets in an inconsistent state.

---

# 11. Database Validation

The database-related functionality was tested through the application APIs.

The testing verifies:

* User records
* Wallet records
* Wallet balance updates
* Transaction records
* Transaction history
* User and wallet relationships

---

# 12. Conclusion

The PayFlow database provides persistent storage for authentication, wallet management, and transaction operations.

Spring Data JPA and Hibernate simplify database access while maintaining a structured relationship between application entities and database tables.
