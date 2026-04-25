# 📘 Device Note Management API

A Spring Boot REST API to manage device notes, built as part of a backend assessment project.
This application allows users to create, read, update, and delete notes associated with devices.

---

## 🚀 Tech Stack

* Java 17
* Spring Boot 3
* Spring Data JPA
* PostgreSQL
* Liquibase
* Swagger (OpenAPI)
* Lombok

---

## 📂 Project Structure

```
com.priyanka.backend.assessment
│── controller        # REST Controllers
│── service           # Business logic
│── repository        # JPA Repositories
│── entity            # Database entities
│── dto               # Data Transfer Objects
│── mapper            # DTO ↔ Entity mapping
│── exception         # Custom exceptions
```

---

## ⚙️ Setup Instructions

### 1. Clone the repository

```
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name
```

---

### 2. Configure Database

Update `application.yml`:

```
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/device_note_db
    username: your_username
    password: your_password
```

---

### 3. Run Application

```
./gradlew bootRun
```

OR run from IntelliJ:

* Right click → `Application.java` → Run

---

## 🗄️ Database Schema

```sql
CREATE TABLE device_note (
    id BIGSERIAL PRIMARY KEY,
    device_id BIGINT NOT NULL,
    note TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(100) NOT NULL
);
```

---

## 🔗 API Endpoints

| Method | Endpoint      | Description              |
| ------ | ------------- | ------------------------ |
| POST   | /devices      | Create a new device note |
| GET    | /devices      | Get all device notes     |
| GET    | /devices/{id} | Get note by ID           |
| PUT    | /devices/{id} | Update note              |
| DELETE | /devices/{id} | Delete note              |

---

## 📌 Sample Request (POST)

```
POST /devices
```

```json
{
  "deviceId": 1,
  "note": "Device installed successfully",
  "createdBy": "priyanka",
  "createdAt": "2026-04-25T10:30:00"
}
```

---

## 📌 Sample Response

```json
{
  "id": 1,
  "deviceId": 1,
  "note": "Device installed successfully",
  "createdBy": "priyanka",
  "createdAt": "2026-04-25T10:30:00"
}
```

---

## 📖 Swagger UI

Access API documentation:

```
http://localhost:8081/swagger-ui/index.html
```

---

## ❗ Error Handling

* `404 NOT FOUND` → Resource not found
* `500 INTERNAL SERVER ERROR` → Unexpected server issue

---

## 🛠️ Features

* CRUD operations for device notes
* Clean layered architecture
* DTO ↔ Entity mapping
* Logging using SLF4J
* Database versioning with Liquibase

---

## 👩‍💻 Author

Priyanka

---

## 📄 License

This project is for assessment/demo purposes.
