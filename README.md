# Employee Management REST API with Validation

## Project Overview
A REST API developed using Spring Boot to register employees with input validation and duplicate email prevention.

## Technologies
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Jakarta Bean Validation
- H2 Database
- Maven

## Features
- Employee registration
- Name validation
- Email validation
- Duplicate email detection
- Centralized exception handling
- HTTP status code management

## API Endpoint

POST /api/employees

### Request

{
  "name": "Meghana",
  "email": "meghana@gmail.com"
}

### HTTP Responses

| Status | Description |
|---|---|
| 201 | Employee created |
| 400 | Invalid input |
| 409 | Duplicate email |

## Run the Application

Windows:

.\mvnw.cmd spring-boot:run

## Database
H2 in-memory database.

## Developer
Meghana