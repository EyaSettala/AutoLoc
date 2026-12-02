# 🚗 AutoLoc – Vehicle Rental Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.1-brightgreen)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)
![Status](https://img.shields.io/badge/Status-In%20Progress-yellow)

**AutoLoc** is a Backend application designed to manage a multi-branch vehicle rental company. Developed using Java and Spring Boot, the project aims to centralize the management of agencies, vehicles, customers, employees, reservations, contracts, payments and vehicle maintenance.

The application follows a **Layered Architecture** and exposes RESTful APIs to manage the main business operations.

> 🚧 This project is currently under development. New features and improvements are progressively being integrated.

---

## 📌 Project Overview

AutoLoc addresses the management needs of a vehicle rental company operating across multiple agencies.

The application provides a centralized system for managing the vehicle fleet and rental operations, from customer registration and reservation management to contract creation and payment tracking.

The main objective is to provide a maintainable and scalable backend architecture while applying enterprise Java development concepts.

## ✨ Implemented Features

### 🏢 Agency Management
- Create, retrieve, update and delete agencies.
- Manage agency information.
- Associate employees and vehicles with agencies.

### 🚘 Vehicle Management
- Manage vehicle information.
- Organize vehicles by category.
- Track vehicle status and daily rental prices.
- Associate vehicles with agencies and optional equipment.

### 👤 Customer Management
- Create and manage customer records.
- Retrieve customer information.
- Use DTOs to transfer customer data.
- MapStruct integration for entity-to-DTO mapping.

### 👨‍💼 Employee Management
- Manage agency employees.
- Define employee roles (Agent / Manager).
- Associate employees with agencies.

### 📅 Reservation Management
- Create, retrieve, update and delete reservations.
- Retrieve reservations associated with a specific customer.
- Manage reservation dates and statuses.
- Return reservation information through DTOs.

### 📄 Contract Management
- Create and manage rental contracts.
- Associate contracts with reservations.
- Manage contract validation and total amounts.
- Manage associated payments.

### 💳 Payment Management
- Retrieve payment information.
- Associate payments with rental contracts.
- Support different payment methods: Card, Cash and Bank Transfer.

### 🔧 Maintenance Management
- Create and manage vehicle maintenance records.
- Track maintenance start and end dates.
- Associate maintenance records with vehicles.

### 📖 API Documentation & Error Handling
- REST API documentation using SpringDoc OpenAPI.
- Swagger UI integration.
- Centralized exception handling.
- Custom `ResourceNotFoundException`.
- HTTP response handling (200, 201, 204, 400, 404).

---

## 🏗️ Project Architecture

AutoLoc follows a **Monolithic Layered Architecture**, separating business responsibilities into different layers.

```text
AutoLoc/
│
├── src/main/java/esprit/tn/autoloc/
│   │
│   ├── Controller/          # REST API Controllers
│   │   ├── AgenceController.java
│   │   ├── ClientController.java
│   │   ├── VehiculeController.java
│   │   ├── ReservationController.java
│   │   ├── ContratController.java
│   │   └── ...
│   │
│   ├── DTO/                 # Data Transfer Objects
│   │   ├── ClientRequestDto.java
│   │   ├── ClientResponseDto.java
│   │   ├── ClientMapper.java
│   │   └── ...
│   │
│   ├── Entities/            # JPA Entities
│   │   ├── Agence.java
│   │   ├── Vehicule.java
│   │   ├── Client.java
│   │   ├── Reservation.java
│   │   └── ...
│   │
│   ├── Repository/          # Spring Data JPA Repositories
│   │
│   ├── Service/             # Business Logic
│   │   ├── Interfaces
│   │   └── Implementations
│   │
│   ├── Exception/           # Custom Exceptions
│   │
│   └── AutoLocApplication.java
│
├── src/main/resources/
│   └── application.properties
│
├── src/test/
│   └── java/
│
├── docs/
│   ├── api-notes.md
│   └── repository-notes.md
│
├── pom.xml
└── README.md
```

### Architecture Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and REST endpoints |
| DTO | Transfers data between API and application |
| Service | Implements business logic |
| Repository | Handles database operations |
| Entities | Represents the business domain |
| Exception | Handles application errors |

---

## 🗄️ Database Model

The application uses MySQL and Spring Data JPA to manage its relational data model.

### Main Entities

- `Agence`
- `Vehicule`
- `CategorieVehicule`
- `Equipement`
- `Client`
- `Employe`
- `Reservation`
- `Contrat`
- `Paiement`
- `Maintenance`

### JPA Relationships

The data model uses different JPA associations:

- `@OneToMany`
- `@ManyToOne`
- `@OneToOne`
- `@ManyToMany`

Cascade operations and fetch strategies are configured to manage entity relationships and persistence behavior.

---

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.4.1 | Backend framework |
| Spring MVC | REST API development |
| Spring Data JPA | Data persistence |
| Hibernate | ORM |
| MySQL | Relational database |
| Maven | Dependency management |
| Lombok | Boilerplate code reduction |
| MapStruct | DTO mapping |
| Spring Validation | Data validation dependency |
| SpringDoc OpenAPI | API documentation |
| JUnit / Spring Boot Test | Testing |
| Postman | API testing |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

---

## ⚙️ Installation and Configuration

### Prerequisites

Make sure you have installed:

- JDK 17 or higher
- Maven
- MySQL Server
- IntelliJ IDEA (recommended)
- Git

### 1. Clone the repository

```bash
git clone <YOUR_REPOSITORY_URL>
cd AutoLoc
```

### 2. Create the MySQL database

```sql
CREATE DATABASE AutoLoc;
```

### 3. Configure the application

Open:

`src/main/resources/application.properties`

Configure your MySQL connection:

```properties
spring.application.name=AutoLoc

spring.datasource.url=jdbc:mysql://localhost:3306/AutoLoc?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

server.servlet.context-path=/api
server.port=8081
```

Replace `YOUR_PASSWORD` with your local MySQL password.

### 4. Install dependencies

```bash
mvn clean install
```

### 5. Run the application

```bash
mvn spring-boot:run
```

The backend will start at:

```text
http://localhost:8081/api
```

---

## 📖 API Documentation

AutoLoc integrates **SpringDoc OpenAPI** to document and explore REST endpoints.

Once the application is running, access Swagger UI:

```text
http://localhost:8081/api/swagger-ui/index.html
```

Swagger provides an interactive interface to explore and test available API endpoints.

### Main API Endpoints

| Resource | Endpoint | Operations |
|---|---|---|
| Agencies | `/api/agences` | GET, POST, PUT, DELETE |
| Employees | `/api/employes` | GET, POST, PUT, DELETE |
| Vehicles | `/api/vehicules` | GET, POST, PUT, DELETE |
| Equipment | `/api/equipements` | GET, POST, PUT, DELETE |
| Customers | `/api/clients` | GET, POST, PUT, DELETE |
| Reservations | `/api/reservations` | GET, POST, PUT, DELETE |
| Contracts | `/api/contrats` | GET, POST, PUT, DELETE |
| Payments | `/api/paiements` | GET |
| Maintenance | `/api/maintenances` | GET, POST, PUT, DELETE |

**Note:** All endpoints are prefixed with `/api` because of the configured application context path. Payments currently expose read-only endpoints.

---

## 🧪 Testing

The project uses Spring Boot Test and JUnit for application testing.

Maven command:

```bash
mvn test
```

Postman is also used to test REST endpoints, HTTP status codes and JSON responses.

---

## 🚀 Future Improvements

The following features are planned as part of the ongoing development:

- Advanced vehicle availability search by location and rental period.
- Dynamic rental pricing based on duration, vehicle category and optional equipment.
- Improved DTO-based API validation.
- Role-based access control and application security.
- Automated tasks using Spring Scheduler.
- Logging and performance monitoring using Spring AOP.
- Agency statistics and reporting.
- Expanded unit and integration test coverage.
- Code quality analysis using SonarQube.

---

## 🎓 Academic Context

This project is developed as part of the **Information Systems Architecture (ASI)** course at ESPRIT, during the 2026–2027 academic year.

It provides practical experience in:

- Enterprise Java application development.
- Spring Boot and RESTful APIs.
- Object-relational mapping with JPA/Hibernate.
- Layered software architecture.
- Design patterns and SOLID principles.
- API documentation and testing.
- Software quality and maintainability.

---
AutoLoc – Simplifying Vehicle Rental Management Across Agencies. 🚗

---

**AutoLoc – Simplifying Vehicle Rental Management Across Agencies.** 🚗
