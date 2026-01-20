# Spring Boot Banking Application System

## 📌 Project Overview

The **Spring Boot Banking Application System** is a backend RESTful application that simulates core banking operations such as account creation, deposits, withdrawals, and transaction history management. The project is built using **Spring Boot** and follows **industry-standard layered architecture**, making it scalable, maintainable, and interview-ready for Java Full Stack Developer roles.
This application demonstrates real-world backend development practices including validation, exception handling, DTO usage, Swagger API documentation, and database integration.

---

## 🛠️ Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Data JPA (Hibernate)**
* **MySQL**
* **Maven**
* **Swagger / OpenAPI**
* **Jakarta Validation**

---

## 🧱 Project Architecture

The project follows a clean layered architecture:

```
controller  →  service  →  repository  →  database
              ↓
             dto
              ↓
        global exception handling
```

### Package Structure

```
com.vaishnavi.Banking
 ┣ account
 ┃ ┣ controller
 ┃ ┣ service
 ┃ ┣ repository
 ┃ ┣ model
 ┃ ┗ dto
 ┣ transaction
 ┃ ┣ model
 ┃ ┣ repository
 ┃ ┗ dto
 ┣ common
 ┃ ┗ exception
 ┗ BankingApplication.java
```

---

## ✨ Features

* Create bank account
* Fetch all account holders
* Fetch account by ID
* Deposit money
* Withdraw money (with balance validation)
* View bank statements
* View transaction history by date range
* Input validation using annotations
* Centralized global exception handling
* API documentation using Swagger UI

---

## 🔐 Validation

* Input validation using `@NotBlank`, `@NotNull`, `@Email`
* Validation errors handled globally using `@ControllerAdvice`
## ⚠️ Exception Handling
Custom exceptions:
* `AccountNotFoundException`
* `InsufficientBalanceException`
All exceptions are handled using a **GlobalExceptionHandler** to return consistent and meaningful error responses.
## 📄 Swagger API Documentation
Swagger UI is enabled for easy API testing and documentation.
After running the application, access:
```
http://localhost:8080/swagger-ui/index.html
```
## 🗄️ Database Configuration
Configure MySQL in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bankingdb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
## ▶️ How to Run the Project

1. Clone the repository

```bash
git clone https://github.com/vaishnavi22k/spring-boot-banking-application.git
```

2. Navigate to project directory

```bash
cd spring-boot-banking-application
```

3. Run the application

```bash
mvn spring-boot:run
```

---

## 🎯 Learning Outcomes

* Implemented REST APIs using Spring Boot
* Designed clean layered architecture
* Applied DTO pattern for request/response separation
* Implemented global exception handling
* Used Swagger for API documentation
* Integrated MySQL using JPA/Hibernate

---

## 👩‍💻 Author

**Vaishnavi_khedkar****
Java Full Stack Developer (Fresher)

---

⭐ If you find this project useful, feel free to star the repository!




