<<<<<<< HEAD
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
=======
# Spring Boot Ecommerce Backend

A REST API backend for an ecommerce application built with Spring Boot, Spring Security, Spring Data JPA, and PostgreSQL.

The project models a practical user purchase cycle: users manage their profile, addresses, cart, orders, payments, and tracking visibility. Admin APIs are separated under `/admin` for operational actions such as viewing system data and setting shipment tracking.

## Status

In progress.

The core user cycle is implemented and working:

- User registration and profile management
- Product and category management
- Address management per user
- Cart creation and product updates
- Cart total calculation from product prices
- Order creation from a user cart
- Payment linked to an order
- Payment amount derived from order/cart total
- Payment timestamp generated by the backend
- Order date updated from payment date
- User can view tracking details
- Admin can create, update, and delete tracking details using only `orderId`
- DTO-based API responses to avoid exposing full entity graphs

## Tech Stack

- Java 25
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- Spring Security
- PostgreSQL
- Lombok
- Maven

## Main Domain Flow

1. A user registers and maintains profile/address details.
2. Products are created and grouped by category.
3. A user creates a cart and adds products.
4. The cart total is calculated from product prices.
5. A user creates an order from the cart.
6. A payment is created for the order.
7. The payment amount is taken from the order/cart total.
8. The payment date is generated by the backend.
9. The order date is set from the payment date.
10. Admin updates tracking status for the order.
11. User views tracking status.

## API Overview

### Users

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/users/register` | Register user |
| GET | `/users/profile/{userId}` | Get user profile |
| PUT | `/users/profile/{userId}` | Update user profile |
| DELETE | `/users/profile/{userId}` | Delete user profile |

### Addresses

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/users/{userId}/addresses` | Add address |
| GET | `/users/{userId}/addresses` | Get all user addresses |
| GET | `/users/{userId}/addresses/{addressId}` | Get address by id |
| PUT | `/users/{userId}/addresses/{addressId}` | Update address |
| DELETE | `/users/{userId}/addresses/{addressId}` | Delete address |

### Products And Categories

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/products` | Create product |
| GET | `/products/{productId}` | Get product |
| PUT | `/products/{productId}` | Update product |
| DELETE | `/products/{productId}` | Delete product |
| POST | `/categories` | Create category |
| GET | `/categories/{categoryId}` | Get category |
| PUT | `/categories/{categoryId}` | Update category |
| DELETE | `/categories/{categoryId}` | Delete category |

### Cart

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/users/{userId}/carts` | Create cart |
| GET | `/users/{userId}/carts/{cartId}` | Get cart |
| PUT | `/users/{userId}/carts/{cartId}` | Update cart products |
| DELETE | `/users/{userId}/carts/{cartId}` | Delete cart |

### Orders, Payments, And Tracking

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/users/{userId}/orders` | Create order |
| GET | `/users/{userId}/orders` | Get user orders |
| GET | `/users/{userId}/orders/{orderId}` | Get order |
| PUT | `/users/{userId}/orders/{orderId}` | Update order cart |
| DELETE | `/users/{userId}/orders/{orderId}` | Delete order |
| POST | `/users/{userId}/payments` | Create payment for order |
| GET | `/users/{userId}/payments/{paymentId}` | Get payment |
| GET | `/users/{userId}/orders/{orderId}/tracking` | User views tracking |

Example payment request:

```json
{
  "method": "UPI",
  "orderDetails": {
    "orderNo": 1
  }
}
```

### Admin

Admin endpoints are protected under `/admin`.

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/admin/users` | List users |
| GET | `/admin/users/{userId}` | View complete user details |
| DELETE | `/admin/users/{userId}` | Delete user |
| GET | `/admin/products` | List products |
| DELETE | `/admin/products/{productId}` | Delete product |
| GET | `/admin/categories` | List categories |
| DELETE | `/admin/categories/{categoryId}` | Delete category |
| GET | `/admin/orders` | List orders |
| GET | `/admin/payments` | List payments |
| GET | `/admin/carts` | List carts |
| GET | `/admin/addresses` | List addresses |
| POST | `/admin/orders/{orderId}/tracking` | Add tracking status |
| PUT | `/admin/orders/{orderId}/tracking` | Update tracking status |
| DELETE | `/admin/orders/{orderId}/tracking` | Delete tracking status |

Example tracking request:

```json
{
  "status": "SHIPPED"
}
```

## Setup

### Requirements

- JDK 25 or compatible configured JDK
- PostgreSQL
- Maven wrapper or Maven installed locally

### Database

Create a PostgreSQL database:

```sql
CREATE DATABASE ecommerce;
```

Configure database connection in `src/main/resources/application.properties`.

For local development, the app currently expects:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce
spring.datasource.username=postgres
```

Do not commit real database passwords for production use. Move secrets to environment variables or a secret manager before deploying.

### Run

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### Test

```bash
./mvnw test
```

## Current Security

- Spring Security is enabled.
- `/admin/**` routes require `ADMIN` role.
- Other routes require authentication.
- Current credentials are development-only and should be replaced before production.

## Production Readiness Roadmap

To make this project closer to a production-level ecommerce backend, the following improvements are planned:

- Replace in-memory/basic authentication with JWT or OAuth2 login flow.
- Add role-based users persisted in the database.
- Add request DTOs separately from entity classes for all write APIs.
- Add validation annotations for request fields.
- Add global structured error responses for all business exceptions.
- Add pagination, sorting, and filtering for admin list APIs.
- Add inventory/stock handling and prevent ordering unavailable products.
- Add payment status, payment provider references, and payment failure handling.
- Add order status lifecycle such as `PLACED`, `PAID`, `SHIPPED`, `DELIVERED`, `CANCELLED`.
- Add tracking history instead of only one current tracking status.
- Add soft delete or archival for important business records.
- Add database migrations with Flyway or Liquibase.
- Externalize secrets and environment-specific configuration.
- Disable SQL debug logging in production.
- Add OpenAPI/Swagger documentation.
- Add integration tests for full user and admin workflows.
- Add Docker and Docker Compose for app plus PostgreSQL.
- Add CI pipeline for build, tests, and code quality checks.
- Add audit logging for admin actions.
- Add rate limiting and stricter security headers.

## Notes

This project is still evolving. The core ecommerce backend flow is in place, while production-grade authentication, deployment configuration, observability, and advanced order/payment workflows are intentionally listed as future improvements.
>>>>>>> 4775e70 (feat(ecommerce): complete full user and admin feature lifecycle)
