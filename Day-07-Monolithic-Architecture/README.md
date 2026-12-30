# Exercise 7 – Introduction to Monolithic Architecture

## 1. Project Overview

Developed a Student Management Application using Spring Boot, Spring Data JPA and MySQL.

The application contains four modules:

- Student Module
- Course Module
- Marks Module
- Department Module

All modules are developed and deployed together as a single Spring Boot application.

## 2. Module Dependencies

1. **Student Module → Department Module:** Students belong to a department.
2. **Marks Module → Student Module:** Marks are recorded for individual students using Student ID.
3. **Marks Module → Course Module:** Marks are associated with courses using Course ID.
4. **Course Module → Department Module:** Courses can be associated with the department offering them.

Note: These are logical module dependencies. The current implementation stores Student ID and Course ID as fields in the Marks entity.

## 3. Monolithic Architecture

All four modules run inside one Spring Boot application and use a shared MySQL database.

```text
              Client / Postman
                     |
                     v
        Monolithic Spring Boot Application
                     |
          -------------------------
          |          |            |
          v          v            v
      Student     Course        Marks
      Module      Module        Module
          |          |            |
          -----------|-------------
                     |
               Department
                  Module
                     |
                     v
               MySQL Database
```

## 4. Monolithic vs Microservices Architecture

| Monolithic Architecture | Microservices Architecture |
|---|---|
| Entire application is one unit. | Application is divided into independent services. |
| Modules are deployed together. | Services can be deployed separately. |
| Usually shares one database. | Services can have separate databases. |
| Easier to develop initially. | More complex to develop and manage. |
| Scaling individual modules is difficult. | Individual services can be scaled independently. |
| A failure can affect the entire application. | Failures can be isolated with proper design. |

## 5. Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## 6. Testing

Successfully tested all four modules using Postman:

- Student Module – POST and GET
- Course Module – POST and GET
- Marks Module – POST and GET
- Department Module – POST and GET

## 7. Conclusion

The Student Management Application was successfully developed using monolithic architecture. All four modules run within a single Spring Boot application and share one MySQL database.