# PayFlow — Database Design

## 1. Overview

PayFlow uses MySQL as the relational database for storing application data.

The database is accessed through Spring Data JPA and Hibernate.

The main entities in the database are:

- User
- Wallet
- Transaction

---

# 2. User Table

The User table stores information about registered users.

| Column | Description |
|---|---|
| id | Unique identifier of the user |
| email | User's email address |
| password | Encrypted user password |
| role | User role used for authorization |

The email address is used as the user's login identity.

---

# 3. Wallet Table

The Wallet table stores wallet information associated with users.

| Column | Description |
|---|---|
| id | Unique identifier of the wallet |
| user_id | User associated with the wallet |
| balance | Current wallet balance |

The wallet balance represents the amount currently available to the user.

---

# 4. Transaction Table

The Transaction table stores money transfer information.

| Column | Description |
|---|---|
| id | Unique transaction identifier |
| sender_wallet_id | Wallet from which money is sent |
| receiver_wallet_id | Wallet receiving the money |
| amount | Amount transferred |
| transaction_date | Date and time of the transaction |
| status | Current status of the transaction |

---

# 5. Entity Relationships

The main relationships are:

```text
User
 |
 | 1 : 1
 |
 v
Wallet
 |
 | 1 : Many
 |
 v
Transaction

A user is associated with a wallet.

A wallet can participate in multiple transactions.

A transaction contains information about the sender wallet and receiver wallet.

6. Database Relationship Example

For example:

User
id = 1
email = freshuser2026@gmail.com
        |
        v
Wallet
id = 1
balance = 5000
        |
        +----------------------+
        |                      |
        v                      v
Transaction 1            Transaction 2
Amount = 500              Amount = 1000

The wallet balance changes when transactions are processed.

7. Wallet Balance Management

The wallet balance is updated during a money transfer.

For a successful transaction:

Sender Balance
       |
       | - Transaction Amount
       v
Updated Sender Balance




Receiver Balance
       |
       | + Transaction Amount
       v
Updated Receiver Balance

The transaction should only be completed when the sender has sufficient balance.

8. Transaction Processing

The transaction service performs the following operations:

Identify the sender.
Identify the receiver.
Find the sender wallet.
Find the receiver wallet.
Check the sender's wallet balance.
Validate the transaction amount.
Deduct the amount from the sender wallet.
Add the amount to the receiver wallet.
Save the transaction record.
9. Data Persistence

Spring Data JPA is responsible for interacting with the database.

The general flow is:

Java Entity
     |
     v
JPA / Hibernate
     |
     v
MySQL

Changes made to entities are persisted in the corresponding database tables.

10. Database Security

Sensitive user information must be handled securely.

Important security practices include:

Passwords should never be stored as plain text.
Passwords should be stored using secure hashing.
Database credentials should not be hard-coded in source code.
Authentication should be handled through Spring Security.
Protected APIs should require valid JWT authentication.
11. Database Validation

Database-related operations should be tested through the application's REST APIs.

Important scenarios include:

Creating a user
Creating a wallet
Checking wallet balance
Transferring money
Updating wallet balances
Saving transactions
Retrieving transaction history
12. Example Database Flow

A typical transaction can be represented as:

Client
   |
   v
Transaction API
   |
   v
Transaction Service
   |
   +----> Sender Wallet
   |
   +----> Receiver Wallet
   |
   +----> Transaction Record
   |
   v
MySQL Database
Conclusion

The PayFlow database design uses a relational structure consisting of users, wallets, and transactions.

Spring Data JPA and Hibernate provide the persistence layer between the Java application and MySQL.

The database design supports secure wallet management, balance updates, transaction processing, and transaction history.