# Campus Lost and Found Management System Backend


- **Student Name:** BISUBIZO Daniel Jospin
- **Student ID:** 26695
- **Project Name:** Campus Lost and Found Management System Backend
- **Course:** INSY 8322 — Web Technology and Internet Group B
- **Academic Year:** 2026–2027

## Project Description

The Campus Lost and Found Management System Backend is a REST API developed using Spring Boot and Java. It manages campus members, item categories, custodians, help desks, item reports, and handover records.

The API provides CRUD operations, search functionality, report statistics, status management, and validation of business rules related to item reporting and handovers.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Maven
- REST API
- Postman for API testing

## Prerequisites

Before running the project, install:

1. Java Development Kit (JDK) 21 or compatible Java 21 distribution.
2. PostgreSQL.
3. Git.
4. An IDE such as Visual Studio Code or IntelliJ IDEA.
5. Postman or another REST API client (optional, for testing).

## Database Configuration

Create a PostgreSQL database for the application, for example:

```sql
CREATE Campus_Lost_and_Found_Management_System_DB;
```

Configure the database connection in:

`src/main/resources/application.properties`

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/Campus_Lost_and_Found_Management_System_DB
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set the `DB_USERNAME` and `DB_PASSWORD` environment variables to your PostgreSQL credentials before starting the application. If your project already uses a different configuration, follow the existing settings instead.


## How to Run the API

### 1. Clone the repository

```bash
git clone https://github.com/Danieljospin1/campus-lostand-found-management-system-backend.git
```

### 2. Open the project directory

```bash
cd campus-lostand-found-management-system-backend
```

If `pom.xml` is inside a nested project directory, enter that directory before running Maven.

### 3. Configure the database

Ensure PostgreSQL is running, create the database, and configure the connection settings in `application.properties` or through the environment variables used by your application.

### 4. Run the application

If the Maven wrapper is available and works on your system:

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

Alternatively, if Maven is installed:

```bash
mvn spring-boot:run
```

### 5. Verify the application

When the application starts successfully, the API should be available at:

```text
http://localhost:8082
```

Use Postman to send HTTP requests to the API endpoints.

## API Endpoints

The API is organized under the `/api` path.

| Resource | Base path |
|---|---|
| Item categories | `/api/item-categories` |
| Help desks | `/api/help-desks` |
| Custodians | `/api/custodians` |
| Campus members | `/api/campus-members` |
| Item reports | `/api/item-reports` |
| Handovers | `/api/handovers` |

Examples of additional endpoints include:

- `GET /api/help-desks/free` — retrieve unoccupied help desks.
- `GET /api/item-categories/unused` — retrieve categories without custodians.
- `GET /api/item-reports/stats/by-status` — retrieve report counts grouped by status.
- `GET /api/handovers/campus-member/{campusId}` — retrieve a campus member's handover history.

Use the relevant controller mappings for the complete list of supported operations.

## Business Rules

- Newly created item reports receive the `REPORTED` status.
- Item report status changes must follow the permitted transition rules.
- A custodian cannot handle multiple non-closed item reports on the same date.
- Handovers can only be recorded for item reports whose status is `RETURNED`.
- Handover dates are assigned by the service.
- An item report with existing handovers cannot be deleted until those handovers are deleted.
- Report statistics and absence-related cancellation use database queries.

## Testing

Use Postman to test the API's CRUD operations, search endpoints, status transitions, validation rules, statistics, and handover functionality.

