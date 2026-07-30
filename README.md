# 🛒 Spring Boot E-Commerce Backend 🚧

> **Status:** 🚧 In Progress
> A RESTful E-Commerce Backend built with **Spring Boot**, **Spring Data JPA**, and **PostgreSQL** following a layered architecture and clean coding practices. This project focuses on building a scalable backend with secure authentication, robust exception handling, logging, and production-ready features.

---

## 📌 Features

### ✅ Implemented

* Spring Boot project setup
* PostgreSQL integration
* Spring Data JPA & Hibernate
* Layered Architecture (Controller → Service → Repository)
* CRUD APIs for all major entities
* Entity relationships

  * One-to-One
  * One-to-Many
  * Many-to-One
  * Many-to-Many
* Nested REST APIs
* Ownership validation for user resources
* Global exception handling
* Structured error responses
* SLF4J & Logback logging
* Console and file logging
* Custom log formatting

---

## 📂 Project Structure

```text
src
├── controller
├── service
├── repository
├── entity
├── exception
├── config
├── dto          (Upcoming)
├── security     (Upcoming)
└── EcommerceApplication.java
```

---

## 🛠️ Tech Stack

| Technology      | Description                  |
| --------------- | ---------------------------- |
| Java 21         | Programming Language         |
| Spring Boot     | Backend Framework            |
| Spring Data JPA | ORM Layer                    |
| Hibernate       | JPA Implementation           |
| PostgreSQL      | Relational Database          |
| Maven           | Build Tool                   |
| Lombok          | Boilerplate Reduction        |
| Spring Security | Authentication (In Progress) |
| SLF4J + Logback | Logging                      |
| Git & GitHub    | Version Control              |

---

## 🗄️ Database Entities

* User
* Address
* Cart
* Product
* ProductCategory
* OrderDetails
* Payment
* TrackingDetail

---

## 🔗 Entity Relationships

* One-to-One
* One-to-Many
* Many-to-One
* Many-to-Many

Implemented using:

* `@JoinColumn`
* `mappedBy`
* Cascade Types
* Fetch Types
* Jackson annotations for JSON serialization

---

## 🌐 REST API Modules

* User Management
* Address Management
* Product Management
* Category Management
* Cart Management
* Order Management
* Payment Management
* Tracking Management

### Nested APIs

```text
/users/{userId}/orders
/users/{userId}/addresses
/users/{userId}/payments
/orders/{orderId}/tracking
```

---

## 📝 Logging

Application logging is implemented using **SLF4J** and **Logback**.

Logs include:

* INFO
* WARN
* ERROR

Log file location:

```text
logs/ecommerce.log
```

---

## ⚠️ Exception Handling

Implemented using:

* `@ControllerAdvice`
* `@ExceptionHandler`
* Custom Exceptions
* Custom Error Response

All API errors return structured JSON responses instead of stack traces.

---

## 🚀 Getting Started

### Clone the Repository

```bash
git clone https://github.com/your-username/springboot-ecommerce-backend.git
cd springboot-ecommerce-backend
```

### Configure Database

Update the PostgreSQL configuration in:

```properties
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

---

## 📈 Project Progress

| Module                    | Status         |
| ------------------------- | -------------- |
| Project Setup             | ✅ Complete     |
| Database Design           | ✅ Complete     |
| Entity Relationships      | ✅ Complete     |
| Repository Layer          | ✅ Complete     |
| Service Layer             | ✅ Complete     |
| REST APIs                 | ✅ Complete     |
| Nested APIs               | ✅ Complete     |
| Global Exception Handling | ✅ Complete     |
| Logging                   | ✅ Complete     |
| Bean Validation           | 🚧 In Progress |
| Authentication            | 🚧 Planned     |
| JWT Security              | 🚧 Planned     |
| Role-Based Authorization  | 🚧 Planned     |
| DTO Layer                 | 🚧 Planned     |
| Swagger Documentation     | 🚧 Planned     |
| Testing                   | 🚧 Planned     |
| Docker                    | 🚧 Planned     |
| Cloud Deployment          | 🚧 Planned     |

---

## 🎯 Upcoming Features

* Bean Validation
* User Registration & Login
* BCrypt Password Encryption
* JWT Authentication
* Role-Based Authorization (USER / ADMIN)
* DTO Layer & Entity Mapping
* Swagger/OpenAPI Documentation
* Unit & Integration Testing
* Docker Support
* Cloud Deployment

---

## 📚 Learning Goals

This project is being developed to gain hands-on experience with:

* Spring Boot
* REST API Development
* Spring Data JPA & Hibernate
* PostgreSQL
* Spring Security
* JWT Authentication
* Clean Architecture
* Backend Best Practices
* Production-Ready Application Development

---

## 🤝 Contributions

Suggestions, improvements, and feedback are always welcome. Feel free to fork the repository, open an issue, or submit a pull request.

---

## 📄 License

This project is created for learning and portfolio purposes.
