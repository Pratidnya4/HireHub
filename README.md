# HireHub – Job Portal & Applicant Tracking System

A backend REST API application built using **Java and Spring Boot** that connects job seekers with recruiters. HireHub provides a centralized platform for managing companies, job postings, candidate profiles, and job applications.

## Overview

HireHub is designed to simplify the recruitment process by providing separate functionalities for candidates, recruiters, and administrators.

Candidates can create profiles, explore job opportunities, and apply for jobs. Recruiters can manage company information, publish job openings, and manage applications. Administrators have access to administrative operations.

## Features

### User Management
- User registration and login.
- Secure password encryption using BCrypt.
- Role-based user management.

### Candidate Management
- Create and update candidate profiles.
- Retrieve candidate information.
- Ownership-based access control.

### Company Management
- Create, retrieve, and update company details.
- Associate recruiters and job postings with companies.

### Recruiter Management
- Create and manage recruiter profiles.
- Associate recruiters with companies.
- Restrict recruiter operations based on company ownership.

### Job Management
- Create, retrieve, update, and delete job postings.
- Search jobs by title and location.
- Filter jobs by status.
- Update job status.
- Pagination and sorting.

### Application Management
- Apply for jobs.
- Retrieve candidate applications.
- View applications for recruiter-managed company jobs.
- Update application status.
- Withdraw applications.
- Prevent unauthorized access to other users' applications.

### Security
- JWT-based authentication.
- Spring Security integration.
- Role-based authorization.
- Ownership-based authorization.
- BCrypt password encoding.
- Restricted administrator operations.

### API Documentation
- Swagger UI integration.
- OpenAPI documentation.
- JWT Bearer token authentication through Swagger.

### Validation and Exception Handling
- Request validation using Jakarta Bean Validation.
- Centralized exception handling.
- Meaningful HTTP status codes and error responses.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.1.1 | Backend framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| Spring Security | Application security |
| JWT | Token-based authentication |
| MySQL 8 | Relational database |
| Maven | Build and dependency management |
| Swagger / OpenAPI | API documentation |
| Postman | API testing |
| Git & GitHub | Version control |

## Project Architecture

HireHub follows a layered architecture to maintain separation of concerns.

```text
Client (Postman / Swagger)
          |
          v
    REST Controllers
          |
          v
      Service Layer
          |
          v
    Repository Layer
          |
          v
      MySQL Database
```

### Package Structure

```text
com.hirehub
|
+-- config
|   +-- JwtConfig
|   +-- OpenApiConfig
|   +-- SecurityConfig
|
+-- controller
|   +-- ApplicationController
|   +-- AuthController
|   +-- CandidateController
|   +-- CompanyController
|   +-- JobController
|   +-- RecruiterController
|   +-- UserController
|
+-- dto
|
+-- entity
|
+-- enums
|
+-- exception
|
+-- repository
|
+-- security
|
+-- service
|
+-- HirehubApplication
```

## Database Entities

The application uses MySQL with JPA and Hibernate.

Main entities:

- User
- Candidate
- Recruiter
- Company
- Job
- Application
- SavedJob

Entity relationships support candidate applications, recruiter-company associations, and company job postings.

## API Documentation

After starting the application, access Swagger UI:

**http://localhost:8083/swagger-ui/index.html**

OpenAPI specification:

**http://localhost:8083/v3/api-docs**

Use the Swagger Authorize option to provide a valid JWT Bearer token when accessing secured endpoints.

## Installation and Setup

### Prerequisites

- Java 25
- Maven
- MySQL 8
- Git
- STS / Eclipse / IntelliJ IDEA

### 1. Clone the repository

```bash
git clone https://github.com/Pratidnya4/HireHub.git
```

### 2. Navigate to the project

```bash
cd HireHub
```

### 3. Create the MySQL database

```sql
CREATE DATABASE hirehub;
```

### 4. Configure environment variables

Configure the following environment variables before starting the application:

| Variable | Description |
|---|---|
| DB_URL | MySQL JDBC connection URL |
| DB_USERNAME | MySQL username |
| DB_PASSWORD | MySQL password |
| JWT_SECRET | Secret key used for JWT signing (at least 32 bytes) |

Example local database URL:

```text
jdbc:mysql://localhost:3306/hirehub
```

### 5. Run the application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Or run `HirehubApplication.java` from your IDE.

The application starts on:

```text
http://localhost:8083
```

## Authentication Flow

1. Register a user with an appropriate role.
2. Log in using the authentication API.
3. Receive a JWT access token.
4. Include the token in secured API requests.

Authorization header:

```text
Authorization: Bearer YOUR_JWT_TOKEN
```

## Testing

The REST APIs can be tested using:

- Postman
- Swagger UI

HTTP responses such as `200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `401 Unauthorized`, `403 Forbidden`, `404 Not Found`, and `409 Conflict` are used according to the API operation and outcome.

## Future Enhancements

- Automated unit and integration testing.
- Saved jobs functionality.
- Advanced job search and filtering.
- Frontend integration.
- Cloud deployment.

## Author

**Pratidnya Humane**

- GitHub: [Pratidnya4](https://github.com/Pratidnya4)
- LinkedIn: [Pratidnya Humane](https://linkedin.com/in/pratidnya-humane-59854823a/)

---

*HireHub – Connecting talent with opportunities.*## API Documentation

After starting the application, access Swagger UI:

[**http://localhost:8083/swagger-ui/index.html**](http://localhost:8083/swagger-ui/index.html)

OpenAPI specification:

[**http://localhost:8083/v3/api-docs**](http://localhost:8083/v3/api-docs)

Use the Swagger Authorize option to provide a valid JWT Bearer token when accessing secured endpoints.

![HireHub Swagger API Documentation](hirehub-swagger.png)# HireHub – Job Portal & Applicant Tracking System

HireHub is a backend-based Job Portal and Applicant Tracking System developed using Java and Spring Boot. It provides a centralized platform where candidates can search and apply for jobs, while recruiters and companies can manage job postings and applications.

The project follows a layered architecture and implements JWT-based authentication, role-based authorization, and ownership-based access control to ensure secure API operations.

## Key Features

### 1. User Management
- User registration and login.
- Password encryption using BCrypt.
- JWT-based authentication.
- Role-based access for Admin, Recruiter, and Candidate.
- Restricted Admin registration.

### 2. Candidate Management
- Create candidate profiles.
- View and update candidate information.
- Manage skills, experience, education, and contact details.
- Ownership-based profile access.

### 3. Company Management
- Register and manage company details.
- View company information.
- Update company profiles.

### 4. Recruiter Management
- Create and manage recruiter profiles.
- Associate recruiters with companies.
- Restrict recruiter operations based on company ownership.

### 5. Job Management
- Create, update, and delete job postings.
- View available jobs.
- Search jobs by title and location.
- Filter jobs by status.
- Update job status.
- Pagination and sorting support.
- Company ownership validation.

### 6. Application Management
- Candidates can apply for jobs.
- View candidate applications.
- Recruiters can view applications for their company's jobs.
- Update application status.
- Candidates can withdraw applications.
- Prevent unauthorized access to applications.

### 7. Security and Authorization
- Spring Security integration.
- JWT authentication.
- BCrypt password encoding.
- Role-based authorization.
- Ownership-based authorization.
- Protected REST API endpoints.

### 8. Exception Handling and Validation
- Global exception handling.
- Custom exceptions.
- DTO-based request validation.
- Meaningful HTTP status codes.
- Duplicate resource handling.

### 9. API Documentation
- Swagger UI integration.
- OpenAPI specification.
- JWT Bearer token authorization through Swagger.

## Technology Stack

| Technology | Usage |
|---|---|
| Java 25 | Programming Language |
| Spring Boot 4.1.1 | Backend Framework |
| Spring Security | Authentication and Authorization |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| MySQL 8 | Database |
| Maven | Build and Dependency Management |
| JWT | Token-Based Authentication |
| BCrypt | Password Encryption |
| Swagger / OpenAPI | API Documentation |
| Postman | API Testing |
| Git & GitHub | Version Control |

## Project Architecture

HireHub follows a layered architecture to maintain separation of concerns and make the application easier to maintain.

```text
Client (Postman / Swagger UI)
             |
             v
       Controller Layer
             |
             v
        Service Layer
             |
             v
      Repository Layer
             |
             v
        MySQL Database
```

### Layer Responsibilities

- **Controller:** Handles incoming HTTP requests and returns responses.
- **Service:** Contains business logic and application rules.
- **Repository:** Performs database operations using Spring Data JPA.
- **Entity:** Represents database tables.
- **DTO:** Transfers request and response data.
- **Security:** Handles JWT authentication and authorization.
- **Exception:** Manages application errors globally.

## Database Entities

The application uses the following main entities:

- User
- Candidate
- Recruiter
- Company
- Job
- Application
- SavedJob

The application uses JPA relationships such as One-to-One, One-to-Many, and Many-to-One to represent relationships between entities.

## API Documentation

After starting the application, access Swagger UI:

[**http://localhost:8083/swagger-ui/index.html**](http://localhost:8083/swagger-ui/index.html)

OpenAPI specification:

[**http://localhost:8083/v3/api-docs**](http://localhost:8083/v3/api-docs)

Use the Swagger Authorize option to provide a valid JWT Bearer token when accessing secured endpoints.

### Swagger UI Screenshot

![HireHub Swagger API Documentation](hirehub-swagger.png)

## Installation and Setup

### Prerequisites

Make sure you have installed:

- Java JDK 25
- MySQL 8
- Maven
- Spring Tool Suite (STS) or another Java IDE
- Postman (optional)

### Step 1: Clone the Repository

```bash
git clone https://github.com/Pratidnya4/HireHub.git
```

### Step 2: Open the Project

Import the cloned project into Spring Tool Suite as an existing Maven project.

### Step 3: Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE hirehub;
```

### Step 4: Configure Environment Variables

The application uses environment variables to keep database credentials and JWT secrets outside the source code.

Configure the following environment variables in your IDE's Run Configurations:

| Variable | Description |
|---|---|
| DB_URL | MySQL database connection URL |
| DB_USERNAME | MySQL username |
| DB_PASSWORD | MySQL password |
| JWT_SECRET | JWT signing secret (at least 32 bytes) |

Example database URL:

```text
jdbc:mysql://localhost:3306/hirehub
```

### Step 5: Run the Application

Run the main Spring Boot application class:

```text
HirehubApplication.java
```

The application starts on:

```text
http://localhost:8083
```

Hibernate automatically updates the database schema based on the entity configuration.

## Authentication Flow

1. A user registers with the required details and role.
2. The user logs in using valid credentials.
3. The application authenticates the user.
4. A JWT token is generated.
5. The client includes the token in the Authorization header for secured API requests.
6. Spring Security validates the token and checks the user's permissions.

Example Authorization header:

```text
Authorization: Bearer <your-jwt-token>
```

## Testing

The REST APIs have been tested using Postman and Swagger UI.

Testing includes:

- User registration and authentication.
- JWT token validation.
- Role-based access restrictions.
- Candidate and recruiter profile operations.
- Job creation and management.
- Job application workflows.
- Ownership-based authorization.
- Request validation.
- Exception handling.
- Pagination and sorting.

## Future Enhancements

- Saved jobs functionality.
- Advanced job search and filtering.
- Automated unit and integration testing.
- Email notifications.
- Frontend integration.
- Cloud deployment.

## Author

**Pratidnya Humane**

- GitHub: [Pratidnya4](https://github.com/Pratidnya4)
- LinkedIn: [Pratidnya Humane](https://linkedin.com/in/pratidnya-humane-59854823a/)

---

If you find this project useful, feel free to explore the repository and its implementation.
