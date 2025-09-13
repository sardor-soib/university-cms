# University CMS

A Spring Boot application for managing university schedules, users, courses, and groups.

## Build & Run

### Prerequisites

- Java 17+
- Maven 3.6+
- PostgreSQL (or use embedded H2 for testing)

### Build

```bash
mvn clean compile
```

### Run

```bash
mvn spring-boot:run
```

Application will start on `http://localhost:8080`

### Test

```bash 
mvn test
```

## Test Data

The application automatically loads test data on startup, including:

- **Test Users** for each role with simple credentials
- **Sample Groups** (AB-12, CD-34, etc.)
- **Sample Courses** (Mathematics, Physics, etc.)
- **Test Schedules** with timeslots for users
- **Course Enrollments** for students and teachers

### Test Users

| Role    | Username  | Password  | Email            |
|---------|-----------|-----------|------------------|
| Admin   | `admin`   | `admin`   | admin@test.com   |
| Student | `student` | `student` | student@test.com |
| Teacher | `teacher` | `teacher` | teacher@test.com |
| Staff   | `staff`   | `staff`   | staff@test.com   |

*Note: Test data is only loaded when the database is empty (first run).*

## Features

- **User Management**: Create, update, delete users with different roles
- **Schedule Management**: View and manage schedules with auto-sorted timeslots
- **Course Management**: Manage courses and enrollments
- **Group Management**: Organize students into groups
- **Security**: BCrypt password hashing and role-based access control

## Documentation

- [User Stories](USER_STORIES.md) - Detailed user requirements and acceptance criteria