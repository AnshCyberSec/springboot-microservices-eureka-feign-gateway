# 🚀 Spring Boot Microservices Project

A production-style Microservices project built using Spring Boot, Spring Cloud, Eureka Service Discovery, API Gateway, OpenFeign, Spring Data JPA, and MySQL.

This project demonstrates how multiple microservices communicate with each other while maintaining database isolation and following clean layered architecture principles.

---

# 📌 Project Overview

The project consists of the following services:

### 🔹 Discovery Server

Acts as a Service Registry using Netflix Eureka.

### 🔹 API Gateway

Acts as a single entry point for all client requests.

### 🔹 User Service

Handles all User related operations.

### 🔹 Order Service

Handles all Order related operations and communicates with User Service using OpenFeign.

---

# 🏗️ Architecture

```text
                    Client
                       │
                       ▼
               API Gateway (8080)
                       │
          ┌────────────┴────────────┐
          ▼                         ▼
 User Service (8081)      Order Service (8082)
          │                         │
          ▼                         ▼
   User Database            Order Database

                       ▲
                       │
                Eureka Server
                     (8761)
```

---

# ⚙️ Tech Stack

* Java 17
* Spring Boot
* Spring Cloud Eureka
* Spring Cloud Gateway
* OpenFeign
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Validation API

---

# 📂 Project Structure

```text
microservices-project
│
├── discovery-server
│
├── api-gateway
│
├── user-service
│
└── order-service
```

---

# 🔥 Features Implemented

## Eureka Service Discovery

* Automatic service registration
* Service lookup using Eureka
* Dynamic service discovery

---

## API Gateway

* Centralized routing
* Single entry point
* Load balanced service routing

---

## User Service

### Features

* Create User
* Get User By Id
* Get All Users
* Update User
* Delete User

### Architecture

```text
controller
service
service.impl
repository
entity
dto
mapper
exception
```

### Database

```text
user_service_db
```

---

## Order Service

### Features

* Create Order
* Get Order By Id
* Get All Orders
* Update Order
* Delete Order
* Get Orders By User Id

### Architecture

```text
controller
service
service.impl
repository
entity
dto
mapper
exception
feign
```

### Database

```text
order_service_db
```

---

# 🔗 Inter Service Communication

Order Service communicates with User Service using OpenFeign.

### Flow

```text
Client
   │
   ▼
Order Service
   │
   ▼
User Service
   │
Validate User
   │
   ▼
Create Order
```

### Scenario

Before creating an order:

* Order Service calls User Service
* Checks whether the user exists
* If user exists → Order created
* If user does not exist → Exception returned

---

# 🗄️ Database Per Service Pattern

Each microservice owns its own database.

```text
User Service
    │
    ▼
user_service_db

Order Service
    │
    ▼
order_service_db
```

No service directly accesses another service's database.

---

# 🌐 Service Ports

| Service       | Port |
| ------------- | ---- |
| Eureka Server | 8761 |
| API Gateway   | 8080 |
| User Service  | 8081 |
| Order Service | 8082 |

---

# 📡 API Endpoints

## User Service

### Create User

```http
POST /api/v1/users
```

### Get All Users

```http
GET /api/v1/users
```

### Get User By Id

```http
GET /api/v1/users/{id}
```

### Update User

```http
PUT /api/v1/users/{id}
```

### Delete User

```http
DELETE /api/v1/users/{id}
```

---

## Order Service

### Create Order

```http
POST /api/v1/orders
```

### Get All Orders

```http
GET /api/v1/orders
```

### Get Order By Id

```http
GET /api/v1/orders/{id}
```

### Update Order

```http
PUT /api/v1/orders/{id}
```

### Delete Order

```http
DELETE /api/v1/orders/{id}
```

### Get Orders By User Id

```http
GET /api/v1/orders/user/{userId}
```

---

# 🧩 Design Patterns Used

* DTO Pattern
* Mapper Pattern
* Repository Pattern
* Service Layer Pattern
* Exception Handling Pattern
* Database Per Service Pattern

---

# 🛡️ Exception Handling

Implemented Global Exception Handling for:

* Resource Not Found
* Validation Errors
* Database Constraint Violations
* Feign Client Exceptions
* Generic Runtime Exceptions

---

# 📈 Future Enhancements

* JWT Authentication
* Spring Security
* Kafka
* Docker
* Config Server
* Resilience4j
* Distributed Tracing
* Centralized Logging
* Monitoring with Prometheus & Grafana

---

# 👨‍💻 Author

**Anshuman Dalabehera**

Built for learning and mastering Spring Boot Microservices Architecture.
