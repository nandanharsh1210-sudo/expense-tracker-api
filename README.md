# Expense Tracker API

A Spring Boot REST API for managing personal expenses with JWT Authentication.

## Features

- User Registration
- User Login
- JWT Authentication
- Spring Security
- Expense CRUD Operations
- Search Expenses
- Filter by Category
- Filter by Date Range
- Dashboard Statistics
- Pagination and Sorting
- Validation Handling
- Global Exception Handling
- Swagger API Documentation

## Tech Stack

- Java 21
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger OpenAPI

## API Endpoints

### Authentication

POST /api/auth/register

POST /api/auth/login

### Expenses

POST /api/expenses

GET /api/expenses

PUT /api/expenses/{id}

DELETE /api/expenses/{id}

GET /api/expenses/search

GET /api/expenses/category/{category}

GET /api/expenses/date-range

GET /api/expenses/total

GET /api/expenses/dashboard

GET /api/expenses/paged

### User

GET /api/users/profile

## Author

Harsh Nandan Singh
