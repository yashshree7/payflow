# PayFlow — Project Demo

## 1. Demo Overview

This document describes the recommended demonstration flow for the PayFlow application.

The demonstration shows the complete flow from user registration and authentication to wallet management, money transfer, and transaction history.

---

# 2. Start the Application

Run the PayFlow Spring Boot application from IntelliJ IDEA.

Verify that the application starts successfully without errors.

The application runs on:

```text
http://localhost:8080
```

---

# 3. Register a User

Open Postman and send a registration request.

**Method**

```text
POST
```

**Endpoint**

```text
http://localhost:8080/api/auth/register
```

Provide the required user information in the request body.

**Expected Result**

The user should be registered successfully.

---

# 4. Login

Send a login request using the registered user's credentials.

**Method**

```text
POST
```

**Endpoint**

```text
http://localhost:8080/api/auth/login
```

**Expected Result**

The API should return a JWT token.

Copy the JWT token for the next steps.

---

# 5. Check Wallet Balance

Open the wallet API in Postman.

**Method**

```text
GET
```

**Endpoint**

```text
http://localhost:8080/api/wallets
```

Add the JWT token as a Bearer token.

**Expected Result**

The user's wallet details and current balance should be displayed.

---

# 6. Transfer Money

Send a transaction request using an authenticated user.

**Method**

```text
POST
```

**Endpoint**

```text
http://localhost:8080/api/transactions
```

Provide the receiver email and transaction amount.

**Expected Result**

The money transfer should be completed when the sender has sufficient balance.

---

# 7. Verify Wallet Balance

Call the wallet API again after the transaction.

**Expected Result**

The wallet balance should reflect the transaction.

The sender's balance should decrease by the transferred amount.

The receiver's balance should increase by the transferred amount.

---

# 8. View Transaction History

Call the transaction history API.

**Method**

```text
GET
```

**Endpoint**

```text
http://localhost:8080/api/transactions/history
```

Use the JWT token for authentication.

**Expected Result**

The completed transaction should appear in the transaction history.

---

# 9. Demonstrate Insufficient Balance

Attempt a transaction with an amount greater than the sender's available wallet balance.

**Expected Result**

The transaction should be rejected and an appropriate error response should be returned.

---

# 10. Demonstrate JWT Security

Try accessing a protected API without a JWT token.

**Expected Result**

The request should be rejected because authentication is required.

Then try using an invalid JWT token.

**Expected Result**

The request should also be rejected.

---

# 11. Recommended Demo Flow

The complete demonstration sequence is:

```text
Start Application
       ↓
Register User
       ↓
Login
       ↓
Receive JWT
       ↓
Check Wallet Balance
       ↓
Transfer Money
       ↓
Verify Updated Balance
       ↓
View Transaction History
       ↓
Test Insufficient Balance
       ↓
Test JWT Security
```

---

# 12. Demo Evidence

The following screenshots can be captured during the demonstration:

* IntelliJ application running
* Successful user registration
* Successful login
* JWT token response
* Wallet balance
* Successful money transfer
* Updated wallet balance
* Transaction history
* Insufficient balance response
* Unauthorized request response

---

# 13. Conclusion

The PayFlow demonstration provides a complete walkthrough of the application's main functionality.

It shows how authentication, JWT security, wallet management, money transfers, transaction history, validation, and database operations work together in the application.
