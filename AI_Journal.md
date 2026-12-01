# AI Development Journal

## Overview

This journal documents the use of Artificial Intelligence (AI) tools throughout the development of the Claims Management System.

Microsoft Copilot and GitHub Copilot were used to assist with solution planning, architecture design, backend implementation, frontend development, debugging, testing and documentation activities. All recommendations were reviewed, validated and adapted before implementation.

---

## Entry 1

### Task
Business case analysis and project planning.

### AI Tool
Microsoft Copilot

### Objective
Understand the assignment requirements and establish a structured development roadmap.

### AI Recommendations

- Analyse claimant and claims staff workflows.
- Identify core business requirements.
- Separate development into backend, frontend, database and documentation phases.
- Establish a phased implementation strategy.

### Decision Taken

Reviewed the business case and adopted a phased development approach to manage project scope effectively.

### Outcome

Defined an eight-phase development roadmap:

1. Business & Domain Design
2. Database Design
3. Backend Setup
4. Core Claim APIs
5. Staff Workflow APIs
6. Dashboard APIs
7. Angular Frontend
8. Documentation

---

## Entry 2

### Task
Domain modelling and business rule definition.

### AI Tool
Microsoft Copilot

### Objective
Identify core entities and relationships for the claims management system.

### AI Recommendations

- Create Claim entity as the central business object.
- Create Staff entity for claims officers.
- Create ClaimDocument entity for supporting documents.
- Create ClaimStatus enum for workflow management.
- Define relationships between entities.

### Decision Taken

Accepted recommendations and simplified the domain model to a manageable scope for the assessment.

### Outcome

Completed core domain modelling and business rule definition.

---

## Entry 3

### Task
Database design preparation.

### AI Tool
Microsoft Copilot

### Objective
Define the initial relational database structure.

### AI Recommendations

- Identify core tables.
- Create an ERD before implementation.
- Define entity relationships before writing SQL.

### Decision Taken

Designed the relational data model before backend implementation.

### Outcome

Prepared database schema planning and ERD documentation.

---

## Entry 4

### Task
Backend project initialization.

### AI Tool
Microsoft Copilot

### Objective
Establish the Spring Boot backend foundation.

### AI Recommendations

- Use Java 17.
- Use Maven.
- Use YAML configuration.
- Include Spring Web.
- Include Spring Data JPA.
- Include PostgreSQL Driver.
- Include Validation support.

### Decision Taken

Generated the backend project using Spring Initializr.

### Outcome

Successfully established the Spring Boot backend structure.

---

## Entry 5

### Task
Application status lifecycle modelling.

### AI Tool
Microsoft Copilot

### Objective
Create a standard claim lifecycle.

### AI Recommendations

Create ClaimStatus values:

- SUBMITTED
- UNDER_REVIEW
- APPROVED
- REJECTED

### Decision Taken

Implemented ClaimStatus enum.

### Outcome

Established a consistent workflow lifecycle across the application.

---

## Entry 6

### Task
Claim entity implementation.

### AI Tool
Microsoft Copilot

### Objective
Create the primary business entity.

### AI Recommendations

- Use JPA annotations.
- Include claimant details.
- Include claim status.
- Include audit information.

### Decision Taken

Implemented the Claim entity.

### Outcome

Established the core business model for claims processing.

---

## Entry 7

### Task
Entity relationship implementation.

### AI Tool
Microsoft Copilot

### Objective
Create relationships between claims, staff and supporting documents.

### AI Recommendations

- Implement Claim to Staff relationships.
- Implement ClaimDocument to Claim relationships.
- Use appropriate JPA mappings.

### Decision Taken

Implemented entity relationships using JPA annotations.

### Outcome

Completed the application's relational data model.

---

## Entry 8

### Task
Repository layer implementation.

### AI Tool
Microsoft Copilot

### Objective
Provide persistence layer functionality.

### AI Recommendations

- Create repositories for all entities.
- Extend JpaRepository.
- Implement custom lookup methods where required.

### Decision Taken

Created repository interfaces using Spring Data JPA.

### Outcome

Established data access capabilities.

---

## Entry 9

### Task
Database schema and sample data creation.

### AI Tool
Microsoft Copilot

### Objective
Prepare reusable database setup scripts.

### AI Recommendations

- Create schema.sql.
- Create seed-data.sql.
- Separate database assets from source code.

### Decision Taken

Created database initialization scripts.

### Outcome

Prepared reusable schema and testing data for application startup.

---

## Entry 10

### Task
Database connectivity configuration.

### AI Tool
Microsoft Copilot

### Objective
Connect Spring Boot to PostgreSQL.

### AI Recommendations

- Configure datasource settings.
- Connect to claims_db.
- Enable SQL logging.

### Decision Taken

Configured application.yml for PostgreSQL.

### Outcome

Successfully established database connectivity.

---

## Entry 11

### Task
Service layer implementation.

### AI Tool
Microsoft Copilot

### Objective
Implement business logic operations.

### AI Recommendations

- Create ClaimService.
- Use dependency injection.
- Separate business logic from controllers.

### Decision Taken

Created service-layer architecture.

### Outcome

Established a dedicated business logic layer.

---

## Entry 12

### Task
REST controller implementation.

### AI Tool
Microsoft Copilot

### Objective
Expose claim management APIs.

### AI Recommendations

- Create ClaimController.
- Use REST endpoints.
- Connect controllers to service methods.

### Decision Taken

Implemented REST controller endpoints.

### Outcome

Enabled CRUD-style API interactions.

---

## Entry 13

### Task
Claim creation API testing.

### AI Tool
Microsoft Copilot

### Objective
Verify end-to-end API functionality.

### AI Recommendations

- Test APIs using Postman.
- Submit sample payloads.
- Verify persistence.

### Decision Taken

Executed manual API testing.

### Outcome

Confirmed successful claim creation and database persistence.

---

## Entry 14

### Task
Staff management implementation.

### AI Tool
Microsoft Copilot

### Objective
Support claims staff workflows.

### AI Recommendations

- Create StaffService.
- Create StaffController.
- Support staff retrieval and creation.

### Decision Taken

Implemented staff management functionality.

### Outcome

Prepared the foundation for claim assignment workflows.

---

## Entry 15

### Task
Claim assignment workflow implementation.

### AI Tool
Microsoft Copilot

### Objective
Assign claims to claims officers.

### AI Recommendations

- Implement assignment service methods.
- Update status during assignment.
- Create assignment REST endpoint.

### Decision Taken

Implemented claim assignment functionality.

### Outcome

Enabled ownership and tracking of claims.

---

## Entry 16

### Task
Claim decision workflow implementation.

### AI Tool
Microsoft Copilot

### Objective
Enable approval and rejection actions.

### AI Recommendations

- Implement approve operation.
- Implement reject operation.
- Expose workflow APIs.

### Decision Taken

Implemented approval and rejection processes.

### Outcome

Completed the core claims decision workflow.

---

## Entry 17

### Task
Dashboard statistics implementation.

### AI Tool
Microsoft Copilot

### Objective
Provide claim workload visibility.

### AI Recommendations

- Aggregate claims by status.
- Create dashboard service.
- Create dashboard APIs.

### Decision Taken

Implemented statistical reporting endpoints.

### Outcome

Provided dashboard metrics for claims monitoring.

---

## Entry 18

### Task
Request DTO and validation implementation.

### AI Tool
Microsoft Copilot

### Objective
Improve API validation and structure.

### AI Recommendations

- Create request DTOs.
- Use Jakarta Validation.
- Separate API contracts from entities.

### Decision Taken

Implemented CreateClaimRequest DTO.

### Outcome

Improved API robustness and maintainability.

---

## Entry 19

### Task
Global exception handling implementation.

### AI Tool
Microsoft Copilot

### Objective
Standardize API error handling.

### AI Recommendations

- Create centralized exception handling.
- Return meaningful error responses.
- Improve reliability.

### Decision Taken

Implemented global exception handling using RestControllerAdvice.

### Outcome

Improved API usability and error management.

---

## Entry 20

### Task
Frontend project initialization.

### AI Tool
Microsoft Copilot

### Objective
Create the Angular frontend foundation.

### AI Recommendations

- Generate Angular application.
- Enable routing.
- Use CSS styling.
- Create lightweight project structure.

### Decision Taken

Initialized Angular application.

### Outcome

Successfully established frontend project structure.

---

## Entry 21

### Task
Frontend claim submission integration.

### AI Tool
Microsoft Copilot

### Objective
Connect Angular claim submission to Spring Boot APIs.

### AI Recommendations

1. Create claim submission form.
2. Configure HttpClient.
3. Integrate createClaim API.
4. Validate successful persistence.

### Decision Taken

Implemented Angular claim submission workflow.

### Outcome

Successfully stored claims in PostgreSQL through Angular frontend interactions.

---

## Entry 22

### Task
Claim tracking feature implementation.

### AI Tool
Microsoft Copilot

### Objective
Allow users to search for claims.

### AI Recommendations

1. Create tracker page.
2. Capture claim ID input.
3. Connect to claim retrieval API.
4. Display claim information.
5. Handle unsuccessful lookups.

### Decision Taken

Implemented Claim Tracker functionality.

### Outcome

Users can retrieve claim details and claim status through the Angular frontend.

---

## Entry 23

### Task
Dashboard enhancement and statistics visualization.

### AI Tool
Microsoft Copilot

### Objective
Display claim metrics and operational reporting information.

### AI Recommendations

1. Retrieve claim data from backend APIs.
2. Calculate summary statistics.
3. Replace raw JSON views.
4. Display dashboard cards and claim tables.

### Decision Taken

Implemented dashboard statistics cards and data visualization components.

### Outcome

Dashboard successfully displays live claim metrics and claim records.

---

## Entry 24

### Task
Role-based workflow simulation.

### AI Tool
Microsoft Copilot

### Objective
Demonstrate claimant and claims staff workflows within a single Angular application.

### AI Recommendations

1. Introduce role selector.
2. Display different navigation options.
3. Simulate user personas without authentication.

### Decision Taken

Implemented a role selector allowing users to switch between Claimant and Claims Staff workflows.

### Outcome

Successfully demonstrated multiple user perspectives using a shared Angular application.

---

## Entry 25

### Task
Claim approval and rejection workflow integration.

### AI Tool
Microsoft Copilot

### Objective
Allow claims staff to process submitted claims.

### AI Recommendations

1. Connect approval API endpoint.
2. Connect rejection API endpoint.
3. Refresh dashboard after updates.
4. Display workflow status clearly.

### Decision Taken

Integrated Approve and Reject actions into the dashboard.

### Outcome

Claims staff can process claims, and decisions are immediately reflected throughout the application.

---

## Entry 26

### Task
Frontend UI refinement.

### AI Tool
Microsoft Copilot

### Objective
Improve overall usability and visual presentation.

### AI Recommendations

1. Use card-based layouts.
2. Improve navigation.
3. Introduce visual hierarchy.
4. Improve dashboard presentation.
5. Improve form styling.

### Decision Taken

Applied a consistent visual theme and improved frontend user experience.

### Outcome

The application evolved from a functional prototype into a professional-looking claims management system suitable for assessment submission.

---

## Entry 27

### Task
Final system testing and validation.

### AI Tool
Microsoft Copilot

### Objective
Verify end-to-end functionality across all workflows.

### AI Recommendations

1. Test claim submission.
2. Test claim tracking.
3. Test dashboard integration.
4. Test approval and rejection workflows.
5. Validate PostgreSQL persistence.

### Decision Taken

Executed end-to-end testing across claimant and claims staff workflows.

### Outcome

Confirmed successful integration between Angular, Spring Boot and PostgreSQL. All major user workflows operate as expected and satisfy assignment requirements.

---