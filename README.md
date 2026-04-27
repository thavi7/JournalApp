# 📝 Journal App Backend (Spring Boot)

A **backend application** built using **Spring Boot (Java 17)** that provides RESTful APIs for managing personal journal entries.

---

## 🚀 Tech Stack

* **Java 17**
* **Spring Boot 4.x**
* **Spring Web (REST APIs)**
* **Spring Data MongoDB**
* **Maven (Build Tool)**
* **Lombok**
* **MongoDB**

---

## 📌 Features

* 👤 User Management (Create, Update, Delete)
* 📓 Journal Entry CRUD Operations
* 🔗 MongoDB Integration
* ⚡ RESTful API Design
* 📦 Layered Architecture (Controller → Service → Repository)
* 📄 Proper HTTP Status Handling using `ResponseEntity`
* 🔄 Basic Data Handling

---

## 🏗️ Project Structure

```
com.example.myjournalapp

├── controller        # API Layer
├── service           # Business Logic
├── repository        # Database Layer
├── model             # Document Classes
└── config            # Config (if any)
```

---

## 📡 API Endpoints

### 🧑 User APIs

| Method | Endpoint           | Description |
| ------ | ------------------ | ----------- |
| POST   | `/user`            | Create user |
| GET    | `/user/{username}` | Get user    |
| PUT    | `/user/{username}` | Update user |
| DELETE | `/user/{username}` | Delete user |

---

### 📓 Journal APIs

| Method | Endpoint        | Description     |
| ------ | --------------- | --------------- |
| GET    | `/journal`      | Get all entries |
| POST   | `/journal`      | Create entry    |
| PUT    | `/journal/{id}` | Update entry    |
| DELETE | `/journal/{id}` | Delete entry    |

---

## 🗄️ Database Configuration

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/journaldb
```

---

## ⚙️ Run Project

```bash
mvn clean install
mvn spring-boot:run
```

---

## 📚 Concepts Used

* REST API Development
* Layered Architecture
* MongoDB Integration
* Lombok
* Response Handling (`ResponseEntity`)

---

## ⚠️ Note

* This project **does NOT include authentication or authorization yet**
* All APIs are currently **public**

---

## 💡 Future Improvements

* Add Spring Security (Authentication & Authorization)
* JWT-based authentication
* Validation (`@Valid`)
* Global Exception Handling
* Logging

---

## 👨‍💻 Author

Abhisek
