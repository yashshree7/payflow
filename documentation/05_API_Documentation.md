# PayFlow — API Documentation

## 1. Overview

PayFlow provides REST APIs for user authentication, wallet management, money transfers, and transaction history.

The APIs use JSON for request and response data.

Protected APIs require a valid JWT token.

---

# 2. Base URL

```text
http://localhost:8080
```

---

# 3. Authentication API

## 3.1 Register User

**Endpoint**

```text
POST /api/auth/register
```

**Purpose**

Creates a new PayFlow user account.

**Request Body**

```json
{
  "name": "Fresh User",
  "email": "freshuser2026@gmail.com",
  "password": "Password@123"
}
```

**Response**

```json
{
  "message": "User registered successfully"
}
```

---

## 3.2 Login User

**Endpoint**

```text
POST /api/auth/login
```

**Purpose**

Authenticates the user and returns a JWT token.

**Request Body**

```json
{
  "email": "freshuser2026@gmail.com",
  "password": "Password@123"
}
```

**Response**

```json
{
  "token": "JWT_TOKEN"
}
```

The returned JWT token must be used for protected APIs.

---

# 4. Wallet API

## 4.1 Get Wallet Balance

**Endpoint**

```text
GET /api/wallets
```

**Authentication**

```text
Bearer JWT Token
```

**Purpose**

Returns the authenticated user's wallet details and current balance.

**Example Response**

```json
{
  "id": 1,
  "userEmail": "freshuser2026@gmail.com",
  "balance": 0
}
```

---

# 5. Transaction API

## 5.1 Transfer Money

**Endpoint**

```text
POST /api/transactions
```

**Authentication**

```text
Bearer JWT Token
```

**Purpose**

Transfers money from the authenticated user's wallet to another user's wallet.

**Request Body**

```json
{
  "receiverEmail": "receiver@gmail.com",
  "amount": 100
}
```

**Example Response**

```json
{
  "message": "Transaction successful"
}
```

---

## 5.2 Get Transaction History

**Endpoint**

```text
GET /api/transactions/history
```

**Authentication**

```text
Bearer JWT Token
```

**Purpose**

Returns the transaction history of the authenticated user.

**Example Response**

```json
[
  {
    "id": 1,
    "senderEmail": "freshuser2026@gmail.com",
    "receiverEmail": "receiver@gmail.com",
    "amount": 100,
    "status": "SUCCESS"
  }
]
```

---

# 6. Authorization Header

Protected APIs require the JWT token in the Authorization header.

```text
Authorization: Bearer <JWT_TOKEN>
```

Example:

```text
Authorization: Bearer eyJhbGciOiJIUzM4NCJ9...
```

---

# 7. Common HTTP Status Codes

| Status Code | Meaning                       |
| ----------- | ----------------------------- |
| 200         | Request successful            |
| 201         | Resource created successfully |
| 400         | Invalid request               |
| 401         | Unauthorized / Invalid JWT    |
| 403         | Access denied                 |
| 404         | Resource not found            |
| 500         | Internal server error         |

---

# 8. API Summary

| Method | Endpoint                    | Authentication | Purpose                  |
| ------ | --------------------------- | -------------- | ------------------------ |
| POST   | `/api/auth/register`        | No             | Register user            |
| POST   | `/api/auth/login`           | No             | Login and generate JWT   |
| GET    | `/api/wallets`              | Yes            | Get wallet balance       |
| POST   | `/api/transactions`         | Yes            | Transfer money           |
| GET    | `/api/transactions/history` | Yes            | View transaction history |

---

# 9. Testing

The APIs can be tested using Postman.

For protected APIs, first call the login API and copy the JWT token from the response.

Then select:

```text
Authorization → Bearer Token
```

and paste the JWT token.

---

# 10. Security

PayFlow uses JWT-based authentication to secure protected APIs.

The JWT token identifies the authenticated user and allows access to authorized wallet and transaction operations.

---

# 11. Conclusion

The PayFlow REST API provides secure endpoints for authentication, wallet management, money transfers, and transaction history.

The API design follows REST principles and uses JWT authentication for protected operations.
