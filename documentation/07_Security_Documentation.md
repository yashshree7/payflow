# PayFlow — Security Documentation

## 1. Overview

PayFlow uses Spring Security and JWT-based authentication to protect wallet and transaction APIs.

Only authenticated users can access protected resources.

---

# 2. Authentication

Users authenticate using their registered email address and password.

The login API validates the credentials and generates a JWT token after successful authentication.

**Login Endpoint**

```text
POST /api/auth/login
```

---

# 3. JWT Authentication

PayFlow uses JSON Web Tokens (JWT) to maintain authentication between the client and server.

After login, the generated JWT token is sent with requests to protected APIs.

```text
Authorization: Bearer <JWT_TOKEN>
```

---

# 4. JWT Filter

A JWT authentication filter intercepts incoming requests.

The filter:

1. Reads the Authorization header.
2. Extracts the JWT token.
3. Validates the token.
4. Extracts the user identity from the token.
5. Loads the user details.
6. Sets the authenticated user in the Spring Security context.

This allows protected controllers to identify the currently authenticated user.

---

# 5. Protected APIs

The following APIs require authentication:

```text
GET  /api/wallets
POST /api/transactions
GET  /api/transactions/history
```

Authentication APIs such as registration and login can be accessed without an existing JWT token.

---

# 6. Password Security

User passwords are not stored as plain text.

Passwords are securely encoded before being stored in the database.

During login, the provided password is compared with the stored encoded password.

---

# 7. Authorization

Spring Security ensures that protected APIs can only be accessed by authenticated users.

The application also uses the authenticated user's identity when performing wallet and transaction operations.

This helps prevent unauthorized access to another user's wallet or transaction information.

---

# 8. Token Validation

JWT tokens contain authentication information and an expiration time.

The application validates the token before allowing access to protected APIs.

An expired or invalid token is rejected.

---

# 9. Security Error Handling

Unauthorized requests are rejected by the security configuration.

Examples include:

* Missing JWT token
* Invalid JWT token
* Expired JWT token
* Invalid authentication credentials

---

# 10. Security Flow

The PayFlow authentication flow is:

```text
User
  ↓
Login API
  ↓
Validate Email & Password
  ↓
Generate JWT
  ↓
Client Receives JWT
  ↓
Client Sends JWT with Protected Request
  ↓
JWT Filter
  ↓
Validate JWT
  ↓
Spring Security Context
  ↓
Protected API
```

---

# 11. Security Testing

Security testing was performed to verify:

* Login authentication
* JWT token generation
* JWT token validation
* Protected API access
* Missing token handling
* Invalid token handling
* User authorization

---

# 12. Conclusion

The PayFlow application implements JWT-based authentication and Spring Security to protect sensitive wallet and transaction operations.

The security implementation ensures that protected APIs are accessible only to authenticated users and that invalid authentication requests are rejected.
