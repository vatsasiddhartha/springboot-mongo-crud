# 🚀 Spring Boot MongoDB CRUD API

A **production-ready REST API** built with **Spring Boot 3** and **MongoDB**, implementing complete **Create, Read, Update, and Delete (CRUD)** operations for a **Product Management System**.

Designed with **clean architecture**, **validation**, **exception handling**, **unit testing**, and **scalable backend practices**.

---

## ✨ Features

✅ Complete **CRUD Operations**
✅ **MongoDB Integration** with Spring Data MongoDB
✅ **RESTful API Design**
✅ **Input Validation** using Bean Validation
✅ **Global Exception Handling**
✅ **Search & Filtering Support**
✅ **Unit Testing with JUnit5 + Mockito**
✅ **Clean Layered Architecture**
✅ **Production-Ready Code Structure**

---

## 🛠️ Tech Stack

| Technology          | Version | Purpose               |
| ------------------- | ------- | --------------------- |
| Java                | 17      | Programming Language  |
| Spring Boot         | 3.2.0   | Backend Framework     |
| Spring Data MongoDB | 3.x     | Database Integration  |
| MongoDB             | 6.x     | NoSQL Database        |
| Maven               | 3.9+    | Dependency Management |
| Lombok              | Latest  | Boilerplate Reduction |
| JUnit5 + Mockito    | Latest  | Unit Testing          |

---

## 📁 Project Structure

```bash
springboot-mongo-crud/
│── src/
│   ├── main/
│   │   ├── java/com/example/crudapi/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── model/
│   │   │   ├── dto/
│   │   │   └── exception/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── ProductServiceTest.java
│
└── pom.xml
```

---

## 🗄️ Database Design

### Collection: `products`

| Field         | Type     | Description                |
| ------------- | -------- | -------------------------- |
| id            | ObjectId | Auto-generated primary key |
| name          | String   | Product name               |
| description   | String   | Product description        |
| category      | String   | Product category           |
| price         | Double   | Product price              |
| stockQuantity | Integer  | Available stock            |
| sku           | String   | Unique SKU code            |
| isAvailable   | Boolean  | Availability status        |
| createdAt     | DateTime | Creation timestamp         |
| updatedAt     | DateTime | Last updated timestamp     |

### Sample Document

```json
{
  "name": "Laptop Pro 15",
  "description": "High-performance laptop with 16GB RAM",
  "category": "Electronics",
  "price": 999.99,
  "stockQuantity": 50,
  "sku": "LAP-PRO-15",
  "isAvailable": true
}
```

---

## ⚙️ Setup & Installation

### 1. Clone Repository

```bash
git clone https://github.com/yourusername/springboot-mongo-crud.git
cd springboot-mongo-crud
```

### 2. Start MongoDB

#### Using Docker

```bash
docker run -d --name mongodb -p 27017:27017 mongo:6
```

Or start your local MongoDB service.

### 3. Install Dependencies

```bash
mvn clean install
```

---

## 🔧 Configuration

Update `application.properties`:

### Local MongoDB

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/cruddb
spring.data.mongodb.database=cruddb
```

### MongoDB Atlas

```properties
spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/cruddb
```

---

## ▶️ Running the Application

Start the application:

```bash
mvn spring-boot:run
```

Application runs on:

```bash
http://localhost:8080
```

Health Check:

```http
GET /api/health
```

---

## 📌 API Endpoints

### Base URL

```http
http://localhost:8080/api/products
```

| Method | Endpoint             | Description         |
| ------ | -------------------- | ------------------- |
| POST   | `/api/products`      | Create product      |
| GET    | `/api/products`      | Get all products    |
| GET    | `/api/products/{id}` | Get product by ID   |
| PUT    | `/api/products/{id}` | Update product      |
| DELETE | `/api/products/{id}` | Delete product      |
| DELETE | `/api/products`      | Delete all products |

### Filtering Support

```http
GET /api/products?category=Electronics
GET /api/products?available=true
GET /api/products?keyword=laptop
GET /api/products?minPrice=100&maxPrice=500
```

---

## 📮 Sample API Request

### Create Product

#### Request

```http
POST /api/products
```

```json
{
  "name": "Laptop Pro 15",
  "description": "High-performance laptop",
  "category": "Electronics",
  "price": 999.99,
  "stockQuantity": 50,
  "sku": "LAP-PRO-15",
  "isAvailable": true
}
```

#### Response

```json
{
  "success": true,
  "message": "Product created successfully"
}
```

---

## ❌ Error Handling

### 404 Not Found

```json
{
  "success": false,
  "message": "Product not found"
}
```

### 409 Conflict

```json
{
  "success": false,
  "message": "Duplicate SKU found"
}
```

### 400 Validation Failed

```json
{
  "success": false,
  "message": "Validation failed"
}
```

---

## 🧪 Running Tests

Run unit tests:

```bash
mvn test
```

Example Output:

```bash
Tests run: 8
Failures: 0
Errors: 0
```

---

## 🧠 Learning Outcomes

Through this project, I strengthened my understanding of:

* REST API Development
* Spring Boot Architecture
* MongoDB Integration
* DTOs & Validation
* Exception Handling
* Unit Testing using Mockito
* Layered Backend Design

---

## 👨‍💻 Author

**Siddhartha Vatsa**

If you found this project useful, feel free to ⭐ the repository.
