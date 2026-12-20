# Student Management REST API (Spring Boot)

A simple RESTful web application built with Java, Spring Boot, Spring Web and Maven.
It performs CRUD operations on student records. Data is kept in memory (a `LinkedHashMap`), so no database is needed.

PDF : [Student_Management_REST_API_Assignment_Report.pdf](https://github.com/user-attachments/files/36620931/Student_Management_REST_API_Assignment_Report.pdf)



## Requirements
- JDK 17 or newer
- Maven 3.6+ (or use the Maven bundled with your IDE)
- Postman (for testing)

## Run
```bash
mvn spring-boot:run
```
The server starts on http://localhost:8080

Or build a jar:
```bash
mvn clean package
java -jar target/student-management-api-0.0.1-SNAPSHOT.jar
```

## Student JSON
```json
{
  "id": IT24013,
  "name": "Md. Khalid Hasan",
  "email": "it24013@mbstu.ac.bd",
  "department": "ICT",
  "semester": "5th"
}
```

## Endpoints
| Method | Endpoint | Description | Success | Errors |
|--------|----------|-------------|---------|--------|
| POST | /api/students | Add a student | 201 Created | 400 invalid data, 409 duplicate id |
| GET | /api/students | Get all students | 200 OK | - |
| GET | /api/students/{id} | Get student by ID | 200 OK | 404 not found |
| PUT | /api/students/{id} | Update student | 200 OK | 400 invalid data, 404 not found |
| DELETE | /api/students/{id} | Delete student | 200 OK | 404 not found |

## Validation (bonus)
`name`, `email`, `department`, `semester` must not be blank and `email` must be a valid email. `id` is required (positive) on POST. Invalid input returns `400 Bad Request` with the field errors.

## Testing with Postman
Import `postman/Student-Management-API.postman_collection.json`, start the app, then run the requests in order (1 to 5). Take a screenshot of each request and response for the report.

## Project structure
```
student-management-api
├── pom.xml
├── README.md
├── postman/Student-Management-API.postman_collection.json
└── src/main
    ├── java/com/example/studentapi
    │   ├── StudentManagementApplication.java
    │   ├── model/Student.java
    │   ├── controller/StudentController.java
    │   └── exception/GlobalExceptionHandler.java
    └── resources/application.properties
```
