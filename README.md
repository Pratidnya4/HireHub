# HireHub – Job Portal & Applicant Tracking System

HireHub is a backend-based Job Portal and Applicant Tracking System developed using Java and Spring Boot. It provides a centralized platform where candidates can search and apply for jobs, while recruiters and companies can manage job postings and applications.

## Overview

The project follows a layered architecture and implements JWT-based authentication, role-based authorization, and ownership-based access control to ensure secure API operations.

HireHub is designed to simplify the recruitment process by providing separate functionalities for candidates, recruiters, and administrators.

Candidates can create profiles, explore job opportunities, and apply for jobs. Recruiters can manage company information, publish job openings, and manage applications. Administrators have access to administrative operations.

## Features

### User Management
- User registration and login.
-Password encryption using BCrypt.
-JWT-based authentication.
-Role-based access for Admin, Recruiter, and Candidate.
-Restricted Admin registration.

### Candidate Management
- Create candidate profiles.
-View and update candidate information.
-Manage skills, experience, education, and contact details.
-Ownership-based profile access.

### Company Management
- Create, retrieve, and update company details.
- Associate recruiters and job postings with companies.

### Recruiter Management
- Create and manage recruiter profiles.
- Associate recruiters with companies.
- Restrict recruiter operations based on company ownership.

### Job Management
- Create, retrieve, update, and delete job postings.
- View available jobs.
- Search jobs by title and location.
- Filter jobs by status.
- Update job status.
- Pagination and sorting.
- Company ownership validation.

### Application Management
- Candidates can apply for jobs.
- Retrieve candidate applications.
- View applications for recruiter-managed company jobs.
- Update application status.
- Candidates can withdraw applications.
- Prevent unauthorized access to other users' applications.

### Security
- JWT-based authentication.
- Spring Security integration.
- Role-based authorization.
- Ownership-based authorization.
- BCrypt password encoding.
- Restricted administrator operations.
- Protected REST API endpoints.

### API Documentation
- Swagger UI integration.
- OpenAPI documentation.
- JWT Bearer token authentication through Swagger.

### Validation and Exception Handling
- Request validation using Jakarta Bean Validation.
- Centralized exception handling.
- Meaningful HTTP status codes and error responses.
- Global exception handling.
-Custom exceptions.
-DTO-based request validation.
-Duplicate resource handling.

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

Entity relationships support candidate applications, recruiter-company associations, and company job postings.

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
