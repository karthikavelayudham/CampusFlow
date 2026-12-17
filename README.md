# Hi, I'm Karthika 👋
### Aspiring Java Backend Developer | Java 21 | Spring Boot | MySQL | REST APIs

## 🛠️ Technical Skills
- **Programming Languages:** Java, SQL
- **Backend Development:** Spring Boot, Spring Security, Spring Data JPA, Hibernate, REST APIs, JWT
- **Database:** MySQL
- **Tools:** IntelliJ IDEA, Maven, Postman, Git, GitHub, Swagger
- **Testing:** JUnit, Mockito
- **Frontend:** HTML, CSS, React.js

# CampusFlow – Smart Student Management System

CampusFlow is a Java-based Student Management System built with Spring Boot and MySQL. It provides REST APIs to manage student records, attendance, academic marks, and user authentication with role-based access control.

## Features

- **Student Management:** Create, view, update, and delete student records.
- **Authentication:** User registration and login using JWT.
- **Role-Based Access Control:** Separate ADMIN and STUDENT permissions.
- **Password Security:** BCrypt password hashing.
- **Attendance Management:** Record attendance and calculate attendance percentages.
- **Marks Management:** Store student marks and automatically calculate percentages and grades.
- **Search:** Search student records.
- **Pagination and Sorting:** Retrieve student records efficiently.
- **Validation:** Request validation and duplicate record prevention.
- **Exception Handling:** Centralized global exception handling.
- **API Documentation:** Swagger UI integration.
- **Unit Testing:** JUnit and Mockito tests.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend framework |
| Spring Security | Application security |
| JWT | Token-based authentication |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Database |
| Maven | Build management |
| Swagger / OpenAPI | API documentation |
| JUnit and Mockito | Testing |
| Postman | API testing |

## Project Structure

```text
src/main/java/com/campusflow/campusflow/
├── config/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
├── security/
└── service/
```

## Getting Started

### Prerequisites

- Java 21
- MySQL 8
- Maven
- IntelliJ IDEA or another Java IDE

### 1. Clone the Repository

```bash
git clone https://github.com/karthikavelayudham/CampusFlow.git
cd CampusFlow
```

### 2. Create the MySQL Database

```sql
CREATE DATABASE campusflow_db;
```

### 3. Configure Environment Variables

Configure these environment variables before running the application:

```text
DB_URL=jdbc:mysql://localhost:3306/campusflow_db
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_secure_jwt_secret
ADMIN_PASSWORD=your_secure_admin_password
```

Do not commit actual passwords or secret keys to GitHub.

### 4. Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend runs at:

`http://localhost:8080`

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a student user |
| POST | `/api/auth/login` | Authenticate and receive JWT |

### Student Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Create student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

### Attendance

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/attendance` | Record attendance |
| GET | `/api/attendance/student/{studentId}` | Get student attendance |
| GET | `/api/attendance/student/{studentId}/percentage` | Calculate attendance percentage |

### Marks

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/marks` | Add student marks |
| GET | `/api/marks/student/{studentId}` | Get student marks |

## API Documentation

Swagger UI:

`http://localhost:8080/swagger-ui.html`

## Testing

Unit tests are implemented using JUnit and Mockito.

The project test suite has been executed successfully.

## Author

**Karthika Velu**

GitHub: [karthikavelayudham](https://github.com/karthikavelayudham)

---

*CampusFlow – Simplifying Student Management Through Technology.*
