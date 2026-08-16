# JobTrack

JobTrack is a Spring Boot REST API for managing and tracking job applications.

It allows users to create, view, update, delete, filter, sort, and paginate job application records stored in a MySQL database.

## Tech Stack

* Java 17
* Spring Boot 4.0.7
* Spring WebMVC
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Jakarta Bean Validation
* JUnit / Spring Boot Test

## Features

* Create job applications
* Retrieve all job applications
* Retrieve a job by ID
* Update job applications
* Delete job applications
* Filter jobs by application status
* Pagination
* Sorting
* Request validation
* Global exception handling
* Custom `JobNotFoundException`
* Consistent API error responses
* Automatic application date when one is not provided

## Project Structure

```text
src/
├── main/
│   ├── java/com/jobtrack/jobtrack/
│   │   ├── controller/
│   │   │   └── JobController.java
│   │   ├── exception/
│   │   │   ├── ErrorResponse.java
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   └── JobNotFoundException.java
│   │   ├── model/
│   │   │   ├── Job.java
│   │   │   └── JobStatus.java
│   │   ├── repository/
│   │   │   └── JobRepository.java
│   │   ├── service/
│   │   │   └── JobService.java
│   │   └── JobtrackApplication.java
│   │
│   └── resources/
│       ├── application.properties
│       └── request.http
│
└── test/
    └── java/com/jobtrack/jobtrack/
        └── JobtrackApplicationTests.java
```

## Architecture

JobTrack follows a layered architecture:

```text
Client
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
MySQL Database
```

* **Controller** handles HTTP requests and responses.
* **Service** contains the application's business logic.
* **Repository** communicates with the database through Spring Data JPA.
* **Model/Entity** represents job application data.
* **Global Exception Handler** provides consistent error responses.

## Job Status

The application supports four job statuses:

```text
Applied
Interview
Rejected
Selected
```

## API Endpoints

Base URL:

```text
http://localhost:8080/api/jobs
```

| Method | Endpoint                     | Description           |
| ------ | ---------------------------- | --------------------- |
| POST   | `/api/jobs`                  | Create a job          |
| GET    | `/api/jobs`                  | Get all jobs          |
| GET    | `/api/jobs/{id}`             | Get a job by ID       |
| PUT    | `/api/jobs/{id}`             | Update a job          |
| DELETE | `/api/jobs/{id}`             | Delete a job          |
| GET    | `/api/jobs?status=Interview` | Filter jobs by status |

### Pagination and Sorting

Pagination:

```text
GET /api/jobs?page=0&size=5
```

Sorting:

```text
GET /api/jobs?sort=companyName,desc
```

Sorting by application date:

```text
GET /api/jobs?sort=applicationDate,desc
```

Pagination and sorting can also be combined:

```text
GET /api/jobs?page=0&size=5&sort=applicationDate,desc
```

Filtering can be combined with pagination and sorting:

```text
GET /api/jobs?status=Interview&page=0&size=5&sort=applicationDate,desc
```

## Example API Requests

### Create a Job

```http
POST /api/jobs
Content-Type: application/json

{
  "companyName": "TCS",
  "role": "Java Developer",
  "location": "Mumbai",
  "status": "Applied",
  "jobUrl": "https://example.com/job",
  "notes": "Applied through company portal"
}
```

If `applicationDate` is not provided, the application automatically assigns the current date.

### Get All Jobs

```http
GET /api/jobs
```

### Get Job by ID

```http
GET /api/jobs/1
```

### Update a Job

```http
PUT /api/jobs/1
Content-Type: application/json

{
  "companyName": "TCS",
  "role": "Java Developer",
  "location": "Mumbai",
  "status": "Interview",
  "jobUrl": "https://example.com/job",
  "notes": "Interview scheduled"
}
```

### Delete a Job

```http
DELETE /api/jobs/1
```

### Filter by Status

```http
GET /api/jobs?status=Interview
```

## Validation and Error Handling

JobTrack validates incoming job data using Jakarta Bean Validation.

Invalid requests return a `400 Bad Request` response.

If a requested job does not exist, the application throws a custom `JobNotFoundException` and returns a `404 Not Found` response.

The `GlobalExceptionHandler` provides a consistent error structure containing information such as:

```json
{
  "timestamp": "2026-08-16T17:00:00",
  "status": 404,
  "error": "Job Not Found",
  "message": "Job not found",
  "path": "/api/jobs/999"
}
```

## How to Run

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd jobtrack
```

### 2. Create the MySQL database

Create a database named:

```sql
CREATE DATABASE jobtrack;
```

### 3. Configure database credentials

The application reads database credentials from environment variables:

```text
DB_USERNAME
DB_PASSWORD
```

Do not commit database passwords or other secrets to GitHub.

### 4. Run the application

Using Maven:

```bash
mvn spring-boot:run
```

Or run `JobtrackApplication` from IntelliJ IDEA.

The API will be available at:

```text
http://localhost:8080
```

## Testing

The project includes a Spring Boot application context test.

The API was also manually verified for:

* Creating jobs
* Retrieving jobs
* Updating jobs
* Deleting jobs
* Retrieving jobs by ID
* Status filtering
* Pagination
* Sorting
* Validation errors
* Resource-not-found errors

## Future Improvements

Possible future additions include:

* Frontend interface
* Authentication and authorization
* DTOs
* Automated controller/service integration tests
* Dashboard and application statistics
* Search functionality
* Deployment to a cloud platform
