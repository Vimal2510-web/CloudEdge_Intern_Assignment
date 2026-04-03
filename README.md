# CloudEdge_Intern_Assignment
A production-style Order Management System REST API built using Spring Boot, Spring Data JPA, and H2 Database with CRUD operations, validation, exception handling, and layered architecture (Controller → Service → Repository → DTO).

# Order Management System – Spring Boot Project

This project is a real-time backend REST API application developed using Spring Boot.  
It demonstrates how an enterprise-level Order Management System works using layered architecture and best practices followed in production environments.

## Features

- Create Order
- Update Order
- Delete Order
- Get Order by ID
- Get All Orders
- Input Validation using DTO
- Exception Handling
- H2 In-Memory Database Integration
- RESTful API Design
- Clean Layered Architecture

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Lombok
- Maven
- REST APIs

## Project Structure

Controller Layer
Handles HTTP Requests & Responses

Service Layer
Contains Business Logic

Repository Layer
Handles Database Operations

Exception Handler
Handles Global Exceptions

## API Endpoints

POST   /orders        → Create Order  
GET    /orders        → Get All Orders  
GET    /orders/{id}   → Get Order By ID  
PUT    /orders/{id}   → Update Order  
DELETE /orders/{id}   → Delete Order  

## Database

H2 In-Memory Database used for development/testing.

H2 Console:
http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:mem:testdb

Username:
sa

Password:
(empty)

## Validation Implemented

- Customer Name must not be empty
- Product Name must not be empty
- Quantity must be greater than 0
- Price must be positive
- Status must not be empty

## Purpose of Project

This project was developed as part of a backend developer internship assignment to demonstrate real-world REST API development using Spring Boot with industry-standard architecture and validation practices.
