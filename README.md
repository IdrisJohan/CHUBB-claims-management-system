# Claims Management System

## Overview

This project is a Claims Management System developed as part of a take-home assignment.

The application enables two types of users to interact with the same Angular frontend:

### Claimants
- Submit new claims
- Track claim status
- View claim decisions

### Claims Staff
- View submitted claims
- Monitor claim statistics
- Approve claims
- Reject claims

The solution follows a full-stack architecture using Angular, Spring Boot and PostgreSQL.

---

## Technology Stack

### Frontend
- Angular
- TypeScript
- HTML
- CSS

### Backend
- Spring Boot
- Spring Web
- Spring Data JPA
- Jakarta Validation

### Database
- PostgreSQL

### Development Tools
- IntelliJ IDEA
- Visual Studio Code
- Postman
- GitHub
- Microsoft Copilot
- GitHub Copilot

---

## System Features

### Claimant Features

#### Submit Claim
Users can create a new claim by providing:

- Claim Number
- Claimant Name
- Claimant Email
- Description

Claims are stored in PostgreSQL through the Spring Boot backend.

---

#### Track Claim

Users can search for an existing claim using its Claim ID and view:

- Claim Number
- Claimant Information
- Description
- Claim Status
- Assigned Staff

---

### Claims Staff Features

#### Dashboard

Claims staff can:

- View all claims
- Monitor claim statistics
- View claim status distribution

Displayed statistics include:

- Total Claims
- Submitted Claims
- Approved Claims
- Rejected Claims

---

#### Claim Review

Claims staff can:

- Approve submitted claims
- Reject submitted claims

Status updates are immediately reflected within the dashboard and claim tracker.

---

### Role Simulation

Both claimant and claims staff workflows are demonstrated through a role selector implemented within the Angular application.

Available roles:

- Claimant
- Claims Staff

This allows the application to demonstrate separate workflow views without implementing a full authentication module.

---

## System Architecture

```text
Angular Frontend
       |
       ▼
Spring Boot REST API
       |
       ▼
PostgreSQL Database
```
---

## Prerequisites

Ensure the following software is installed before running the application:

### Backend
- Java 17
- Maven 3.9+

### Frontend
- Node.js 20+
- Angular CLI

### Database
- PostgreSQL

---

## Project Structure

```text
claims-management-system
│
├── backend
│
├── frontend
│
├── database
│   ├── schema.sql
│   └── seed-data.sql
│
├── docs
│
└── architecture
```

---

## Running The Application Locally

### Step 1: Clone Repository

```bash
git clone <repository-url>
```

Navigate into the project directory:

```bash
cd claims-management-system
```

---

### Step 2: Configure PostgreSQL

Create a PostgreSQL database:

```sql
CREATE DATABASE claims_db;
```

Update the PostgreSQL connection details in:

```text
backend/src/main/resources/application.yml
```

Example:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/claims_db
    username: postgres
    password: your_password
```

---

### Step 3: Start Backend

Navigate to backend directory:

```bash
cd backend
```

Run Spring Boot:

```bash
./mvnw spring-boot:run
```

Or on Windows:

```bash
mvn spring-boot:run
```

Backend will be available at:

```text
http://localhost:8080
```

---

### Step 4: Start Frontend

Open a new terminal.

Navigate to frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start Angular:

```bash
ng serve
```

Frontend will be available at:

```text
http://localhost:4200
```

---

## Using The Application

### Claimant Workflow

1. Select **Claimant** role.
2. Open **Submit Claim**.
3. Enter:
   - Claim Number
   - Claimant Name
   - Claimant Email
   - Description
4. Submit the claim.
5. Open **Claim Tracker**.
6. Search using the Claim ID.
7. View claim details and claim status.

---

### Claims Staff Workflow

1. Select **Claims Staff** role.
2. Open **Dashboard**.
3. View claim statistics.
4. Review submitted claims.
5. Approve or Reject claims.
6. Verify status updates within the dashboard.

---

## Database Configuration

The application uses PostgreSQL as its persistence layer.

Database interactions are handled through Spring Data JPA and Hibernate ORM.

Tables are generated automatically from the JPA entity classes during application startup using:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update
```
Tables include:

- Claims
- Staff
- Claim Documents

### seed-data.sql

Contains sample records used during development and testing.

The script inserts:

- Sample claims staff
- Sample claims records

This allows the application to be demonstrated immediately after startup.

---

## Assumptions

The application demonstrates both claimant and claims staff workflows through a role selector within the Angular application.

Authentication and authorization were not implemented because they were outside the scope of the assignment requirements. The focus was placed on delivering the core claim submission, tracking, review and decision workflows.

---

## Future Enhancements

Potential future improvements include:

- Spring Security authentication
- JWT authorization
- Role-based access control
- Claim document upload capability
- Email notifications
- Advanced dashboard analytics
- Search by claim number
- Audit logging
- Claims history tracking

---

## Author

Muhammad Idris Bin Johan Ariff

Developed as part of the CHUBB Take-Home Assignment.
