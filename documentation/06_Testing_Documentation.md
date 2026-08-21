# PayFlow — Testing Documentation

## 1. Overview

The PayFlow application was tested using Postman to verify authentication, wallet management, money transfer, transaction history, validation, and JWT security.

---

# 2. User Registration Testing

## Test Case 1 — Register New User

**Method**

```text
POST
```

**Endpoint**

```text
http://localhost:8080/api/auth/register
```

**Expected Result**

A new user should be created successfully.

---

# 3. User Login Testing

## Test Case 2 — Login User

**Method**

```text
POST
```

**Endpoint**

```text
http://localhost:8080/api/auth/login
```

**Expected Result**

The API should authenticate the user and return a valid JWT token.

The JWT token is required for accessing protected APIs.

---

# 4. Wallet Testing

## Test Case 3 — Get Wallet Balance

**Method**

```text
GET
```

**Endpoint**

```text
http://localhost:8080/api/wallets
```

**Authentication**

```text
Bearer JWT Token
```

**Expected Result**

The authenticated user's wallet details and current balance should be returned.

---

# 5. Transaction Testing

## Test Case 4 — Transfer Money

**Method**

```text
POST
```

**Endpoint**

```text
http://localhost:8080/api/transactions
```

**Authentication**

```text
Bearer JWT Token
```

**Expected Result**

Money should be transferred successfully when the sender has sufficient wallet balance.

---

## Test Case 5 — Insufficient Balance

**Method**

```text
POST
```

**Endpoint**

```text
http://localhost:8080/api/transactions
```

**Expected Result**

The transaction should be rejected when the sender's wallet does not have sufficient balance.

---

# 6. Transaction History Testing

## Test Case 6 — Get Transaction History

**Method**

```text
GET
```

**Endpoint**

```text
http://localhost:8080/api/transactions/history
```

**Authentication**

```text
Bearer JWT Token
```

**Expected Result**

The authenticated user's transaction history should be displayed.

---

# 7. JWT Security Testing

## Test Case 7 — Access Protected API Without Token

A protected API was accessed without providing a JWT token.

**Expected Result**

The request should be rejected because authentication is required.

---

## Test Case 8 — Access Protected API With Invalid Token

A protected API was accessed using an invalid JWT token.

**Expected Result**

The request should be rejected as unauthorized.

---

# 8. Validation Testing

## Test Case 9 — Invalid Transaction Amount

A transaction request was tested with an invalid amount such as zero or a negative value.

**Expected Result**

The request should be rejected by validation.

---

# 9. Testing Summary

| Test Case | Functionality        | Expected Result           |
| --------- | -------------------- | ------------------------- |
| TC01      | User Registration    | User created successfully |
| TC02      | User Login           | JWT token generated       |
| TC03      | Wallet Balance       | Wallet details returned   |
| TC04      | Money Transfer       | Transaction successful    |
| TC05      | Insufficient Balance | Transaction rejected      |
| TC06      | Transaction History  | History returned          |
| TC07      | Missing JWT          | Request rejected          |
| TC08      | Invalid JWT          | Request rejected          |
| TC09      | Invalid Amount       | Validation error returned |

---

# 10. Conclusion

The PayFlow application was tested for its major functional and security requirements.

The testing confirms that user authentication, JWT authorization, wallet operations, money transfers, transaction history, insufficient balance handling, and request validation are implemented and working as expected.
