# Task Management System

## Overview

A backend Task Management System developed using Java and Spring Boot. The application provides secure user authentication using JWT and allows authenticated users to manage their tasks.

## Features

- User Registration
- User Login
- JWT Authentication
- Spring Security
- BCrypt Password Encryption
- Create Tasks
- View Tasks
- Update Tasks
- Delete Tasks
- Search Tasks by Title
- Pagination
- Input Validation
- Global Exception Handling
- Logging
- MySQL Database Integration
- User-specific Task Management

## Technologies Used

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Postman

## Authentication

The application uses JWT authentication.

1. Register a user.
2. Login using username and password.
3. Receive a JWT token.
4. Use the token in the Authorization header.

```text
Authorization: Bearer <JWT_TOKEN>