# Loan Marketplace API

A backend application built using Spring Boot that simulates a Loan Marketplace platform where users can request loans, banks provide loan offers, and offers are ranked based on approval probability and interest rates.

## Features

* User Registration and Login
* JWT Authentication and Authorization
* BCrypt Password Encryption
* Role-based User Model
* Bank Management APIs
* Loan Request APIs
* Loan Offer Generation
* Loan Matching Engine
* Eligibility Engine
* Ranking Engine for Loan Offers
* Global Exception Handling
* Swagger/OpenAPI Documentation
* DTO-based API Design

## Tech Stack

* Java 21
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA (Hibernate)
* MySQL
* Maven
* Swagger/OpenAPI
* Lombok

## Architecture

Controller → Service → Engine → Repository → Database

### Major Modules

#### Security

* JWT Authentication Filter
* Custom User Details Service
* BCrypt Password Encoding

#### Engines

* Eligibility Engine
* Loan Matching Service
* Offer Generation Engine
* Ranking Engine

## Entities

* User
* Bank
* LoanRequest
* LoanOffer
* Loan
* CreditScoreHistory
* LoanDecisionLog
* OfferScore

## API Endpoints

### Authentication

* POST `/auth/login`

### User

* POST `/users`

### Bank

* POST `/banks`
* GET `/banks`

### Loan Request

* POST `/loan/{userId}`

### Loan Offers

* GET `/offers/{requestId}`

## JWT Flow

1. Register a user.
2. Login using email and password.
3. Receive JWT token.
4. Pass token in Authorization header.

Example:

Authorization: Bearer <JWT_TOKEN>

## Swagger

Open Swagger UI:

http://localhost:8080/swagger-ui/index.html

## How to Run

1. Clone repository
2. Configure MySQL in `application.properties`
3. Run:

```bash
mvn spring-boot:run
```

4. Open Swagger UI.

## Future Improvements

* Redis Caching
* Docker Deployment
* Unit Testing using JUnit and Mockito
* Role-Based Authorization
* Microservices Architecture

## Author

Muskan Pandey
