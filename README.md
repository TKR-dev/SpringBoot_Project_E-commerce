# Spring Boot E-Commerce & Student Management System

Welcome! This is my first full-fledged Spring Boot backend application, developed and built during my **placement training program**. It serves as a hands-on learning project to master the fundamentals of enterprise Java development.

## 🚀 Project Overview

This application combines two core systems:
1. **E-Commerce System**: API endpoints for managing products, cart items, ordering workflow, and addressing.
2. **Student Management System**: Rest APIs for managing student profiles and records.

The project is structured following clean coding guidelines, utilizing standard design patterns like **Controller-Service-Repository**, **DTO (Data Transfer Object)** pattern, and **JPA Entities**.

---

## 🛠️ Technology Stack & Tools

- **Core Framework**: Spring Boot
- **Java Version**: Java 21
- **Database**: H2 (In-Memory Database)
- **ORM & Persistence**: Spring Data JPA & Hibernate
- **Build Tool**: Maven
- **Monitoring & Metrics**: Spring Boot Actuator
- **Libraries**: Project Lombok (for boilerplate reduction)

---

## 📂 Project Structure

Here is a high-level view of the package structure:

```
management/
 ├── src/
 │    ├── main/
 │    │    ├── java/com/employee/management/
 │    │    │    ├── controller/      # REST Endpoints (Cart, Order, Product, Student)
 │    │    │    ├── dto/             # Data Transfer Objects for Request/Response validation
 │    │    │    ├── model/           # JPA Entities (CartItem, Order, Product, Student, etc.)
 │    │    │    ├── repository/      # Spring Data JPA Repositories
 │    │    │    └── service/         # Business Logic Layer
 │    │    └── resources/
 │    │         └── application.properties # Server port, DB configurations, Actuator endpoints
 │    └── test/                      # Unit & integration tests
 └── pom.xml                         # Project dependencies and build plug-ins
```

---

## ⚙️ Configuration details

The application is pre-configured with the following properties in `application.properties`:
- **Server Port**: `8000`
- **Database URL**: `jdbc:h2:mem:testdb`
- **H2 Console Path**: `/h2-console`
- **Actuator Web Exposure**: Enabled (`*`)

---

## 🏃 Running the Project Locally

Follow these steps to run the application on your machine:

### Prerequisites
- Install **Java 21** or higher.
- Make sure Maven is installed (or use the included Maven Wrapper `mvnw`).

### Steps
1. **Clone the repository**:
   ```bash
   git clone https://github.com/TKR-dev/SpringBoot_Project_E-commerce.git
   cd SpringBoot_Project_E-commerce
   ```
2. **Build the project**:
   ```bash
   ./mvnw clean install
   ```
3. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```
4. **Access the application**:
   - The server starts at: `http://localhost:8000`
   - Access the H2 Database Console: `http://localhost:8000/h2-console` (Username: `sa`, Password: `[leave empty]`, JDBC URL: `jdbc:h2:mem:testdb`)
   - Monitor health endpoints: `http://localhost:8000/actuator/health`

---

## 📈 Learning Outcomes

Through this project, I have successfully learned and implemented:
- Designing and exposing **RESTful Web Services** using Spring MVC.
- Object-relational mapping (ORM) relationships (One-to-Many, Many-to-One) using **JPA/Hibernate annotations**.
- Using **DTOs** to isolate the database layer from client requests.
- Writing clean, concise code with **Lombok annotations** (e.g., `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`).
- Configuring Spring Boot properties for custom servers, databases, and monitoring using **Actuator**.
