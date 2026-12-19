# Student Management System – Spring Boot REST API

## Objective
Develop a Student Management System using Spring Boot REST APIs.

## Technologies Used
- Java 21
- Spring Boot
- Maven
- Spring Web
- Postman
- VS Code

## Features
- Add a student
- Retrieve all students
- Retrieve student details
- Update student information
- Delete student records

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a student |
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| PUT | `/students/{id}` | Update student |
| DELETE | `/students/{id}` | Delete student |

## Testing
All CRUD operations were tested successfully using Postman.

Screenshots of the API responses are available in the `screenshots` folder.

## Note
Student records are currently stored in an in-memory collection. Data resets when the application restarts.