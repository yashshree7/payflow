# PayFlow — Digital Wallet and Transaction Management System

## 1. Project Overview

PayFlow is a secure backend REST API application developed using Java and Spring Boot for managing digital wallets and financial transactions.

The application provides authenticated users with the ability to manage their wallet, check their wallet balance, add money, transfer money, and view their transaction history.

The project demonstrates the development of a layered Spring Boot application using REST APIs, Spring Data JPA, Hibernate, Spring Security, JWT authentication, and MySQL.

---

## 2. Project Objective

The main objective of PayFlow is to develop a secure and structured digital wallet backend system that demonstrates real-world backend development concepts.

The project focuses on:

- RESTful API development
- User authentication and authorization
- JWT-based security
- Wallet management
- Transaction processing
- Database persistence
- Input validation
- Business logic implementation
- Error handling
- API testing using Postman

---

## 3. Key Features

### User Management

- User registration
- User login
- Secure password-based authentication
- JWT token generation

### Wallet Management

- Create wallet
- Retrieve wallet balance
- Add money to wallet
- Maintain wallet balance

### Transaction Management

- Transfer money between users
- Validate transaction amount
- Check sufficient wallet balance
- Generate transaction reference
- Store transaction details
- Track transaction status
- Retrieve transaction history

### Security

- JWT-based authentication
- Protected REST APIs
- Authentication through Bearer tokens
- Role-based authorization

---

## 4. Application Workflow

The general workflow of PayFlow is:

```text
User Registration
       ↓
User Login
       ↓
JWT Token Generated
       ↓
Authenticated API Requests
       ↓
Wallet Management
       ↓
Transaction Processing
       ↓
Transaction Stored in Database
       ↓
Transaction History

Transaction Workflow

A transaction follows this process:

Transaction Request
       ↓
Validate JWT
       ↓
Validate Request Data
       ↓
Identify Sender
       ↓
Identify Receiver
       ↓
Check Sender Wallet
       ↓
Check Available Balance
       ↓
Process Transaction
       ↓
Update Wallet Balance
       ↓
Create Transaction Record
       ↓
Generate Transaction Reference
       ↓
Return Transaction Response

If the sender does not have sufficient balance, the transaction is rejected.

Security Workflow

PayFlow uses JWT-based authentication.

Login Request
     ↓
Validate User Credentials
     ↓
Generate JWT
     ↓
Client Receives JWT
     ↓
JWT Sent With Protected Request
     ↓
JWT Authentication Filter
     ↓
Validate JWT
     ↓
Authenticate User
     ↓
Allow Access to Protected API

Protected APIs require the following HTTP header:

Authorization: Bearer <JWT_TOKEN>

Technology Stack

The project is developed using:

Java
Spring Boot
Spring Web
Spring Data JPA
Hibernate
Spring Security
JWT
MySQL
Maven
Postman
IntelliJ IDEA

Database

MySQL is used as the relational database for storing application data.

The database stores information related to:

Users
Wallets
Transactions

Spring Data JPA and Hibernate are used to communicate with the database.

API Testing

The PayFlow REST APIs were tested using Postman.

The testing process covered:

User registration
User login
JWT authentication
Wallet creation
Wallet balance retrieval
Wallet deposit
Successful transactions
Insufficient balance validation
Transaction history

All planned functional tests were successfully completed.

Project Outcome

The completed PayFlow application demonstrates a secure and functional digital wallet backend system.

The project provides hands-on implementation of:

Java backend development
Spring Boot REST APIs
Database integration
JPA/Hibernate
Spring Security
JWT authentication
Business logic
Transaction processing
API testing