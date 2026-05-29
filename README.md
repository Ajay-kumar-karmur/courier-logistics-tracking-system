# 🚚 Courier Logistics Tracking System (CLTS)

## Enterprise-Level Logistics & Shipment Tracking Backend System

A production-style backend application built using Java, Spring Boot, Hibernate, JPA, and MySQL that simulates a real-world courier and logistics management platform.

This project demonstrates enterprise backend development concepts including:

* Layered Architecture
* RESTful API Design
* Entity Relationship Mapping
* JPA & Hibernate
* OneToOne / OneToMany / ManyToOne Relationships
* Shipment Tracking Workflow
* Pagination & Sorting
* Exception Handling
* DTO Response Wrapping
* Professional API Structure

---

# 📌 Features

## 🚛 Shipment Management

* Create Shipment
* Get Shipment By Id
* Get Shipment By Tracking Number
* Get Shipment By Customer
* Get Shipment By Warehouse
* Get Shipment By Delivery Agent
* Get Shipment By Delivery Date
* Get Shipment By Source & Destination
* Shipment Pagination & Sorting
* Update Shipment Status
* Assign Delivery Agent
* Assign Warehouse
* Delete Shipment

---

## 👤 Customer Management

* Create Customer
* Update Customer
* Get Customer By Id
* Get All Customers
* Delete Customer

---

## 🏬 Warehouse Management

* Create Warehouse
* Update Warehouse
* Get Warehouse By Id
* Get All Warehouses
* Delete Warehouse

---

## 🚚 Delivery Agent Management

* Create Delivery Agent
* Update Delivery Agent
* Get Delivery Agent By Id
* Get All Delivery Agents
* Delete Delivery Agent

---

## 💳 Payment Management

* Get All Payments
* Get Payment By Id
* Update Payment Status

---

## 📦 Package Details Management

* Create Package Details
* Update Package Details
* Get Package Details By Id
* Get All Package Details
* Delete Package Details

---

## 📍 Tracking History Management

* Create Tracking History
* Update Tracking History
* Get Tracking History By Id
* Get All Tracking Histories
* Delete Tracking History

---

# 🏗️ Tech Stack

| Technology      | Usage                 |
| --------------- | --------------------- |
| Java 17         | Programming Language  |
| Spring Boot     | Backend Framework     |
| Spring Data JPA | ORM Layer             |
| Hibernate       | JPA Implementation    |
| MySQL           | Database              |
| Maven           | Build Tool            |
| Lombok          | Boilerplate Reduction |
| Postman         | API Testing           |
| Git & GitHub    | Version Control       |

---

# 📂 Project Architecture

```text
src/main/java
│
├── controller
├── service
├── repository
├── entity
├── dto
├── exception
└── util
```

---

# 🧠 Core Concepts Implemented

## ✅ Layered Architecture

* Controller Layer
* Service Layer
* Repository Layer
* DTO Layer
* Exception Handling Layer

---

## ✅ Entity Relationships

| Relationship               | Mapping   |
| -------------------------- | --------- |
| Customer → Shipment        | OneToMany |
| Warehouse → Shipment       | OneToMany |
| DeliveryAgent → Shipment   | OneToMany |
| Shipment → Payment         | OneToOne  |
| Shipment → PackageDetails  | OneToOne  |
| Shipment → TrackingHistory | OneToMany |

---

# 🗃️ Database Design

## Main Entities

* Customer
* Shipment
* Warehouse
* DeliveryAgent
* Payment
* PackageDetails
* TrackingHistory

---

# 🔗 Relationship Diagram

```text
Customer
   |
   | OneToMany
   ↓
Shipment
   |
   ├── OneToOne → Payment
   ├── OneToOne → PackageDetails
   └── OneToMany → TrackingHistory

Shipment
   ↑
ManyToOne
   |
Warehouse

Shipment
   ↑
ManyToOne
   |
DeliveryAgent
```

---

# ⚙️ API Response Structure

All APIs return a standardized response format:

```json
{
  "statusCode": 200,
  "message": "Success",
  "data": {}
}
```

---

# 🚀 Sample Shipment API

## Create Shipment

### Endpoint

```http
POST /shipments
```

### Request Body

```json
{
  "trackingNumber": "TRK1001",
  "source": "Bangalore",
  "destination": "Mumbai",
  "weight": 12.5,
  "shippingCost": 550,
  "status": "CREATED",
  "shipmentDate": "2026-05-20",
  "deliveryDate": "2026-05-25",

  "customer": {
    "id": 1
  },

  "warehouse": {
    "id": 1
  },

  "deliveryAgent": {
    "id": 1
  },

  "payment": {
    "amount": 550,
    "paymentMethod": "UPI",
    "paymentStatus": "PENDING"
  },

  "packageDetails": {
    "packageType": "ELECTRONICS",
    "dimensions": "10x12x5",
    "fragile": true
  },

  "trackingHistories": [
    {
      "location": "Bangalore Warehouse",
      "remarks": "Shipment Created",
      "status": "CREATED"
    }
  ]
}
```

---

# 🔥 Advanced Features

## ✅ Pagination & Sorting

```http
GET /shipments/pagination?pageNumber=0&pageSize=5&fieldName=shippingCost
```

---

## ✅ Dynamic Search APIs

```http
GET /shipments/customer/{customerId}
```

```http
GET /shipments/warehouse/{warehouseId}
```

```http
GET /shipments/delivery-agent/{agentId}
```

```http
GET /shipments/source/{source}/destination/{destination}
```

---

# 🛡️ Exception Handling

Global exception handling implemented using:

```java
@ControllerAdvice
```

Custom exceptions:

* NoRecordFoundException
* DuplicateDataException
* InvalidDataException

---

# 📌 Important JPA Concepts Used

## ✅ Cascade Operations

```java
cascade = CascadeType.ALL
```

---

## ✅ Relationship Ownership

* Shipment owns Customer relation
* Payment owns Shipment relation
* TrackingHistory owns Shipment relation

---

## ✅ Lazy vs Eager Loading

Used proper JPA relationship mapping strategies.

---

# 📬 API Testing

All APIs tested using:

* Postman
* Spring Boot Validation
* MySQL Database Verification

---

# 💼 Resume Highlights

✔ Built enterprise-grade logistics backend system using Spring Boot

✔ Designed scalable layered architecture with RESTful APIs

✔ Implemented complex JPA entity relationships and cascade operations

✔ Developed shipment tracking workflow with warehouse and delivery management

✔ Added pagination, sorting, and dynamic filtering APIs

✔ Applied global exception handling and standardized response structures

---

# ▶️ How To Run

## 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/courier-logistics-tracking-system.git
```

---

## 2️⃣ Open Project

Open using:

* IntelliJ IDEA
* Eclipse
* VS Code

---

## 3️⃣ Configure Database

Update:

```properties
application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clts
spring.datasource.username=root
spring.datasource.password=your_password
```

---

## 4️⃣ Run Application

```bash
mvn spring-boot:run
```

---

# 📈 Future Enhancements

* JWT Authentication
* Role-Based Authorization
* Kafka Integration
* Microservices Architecture
* Docker Deployment
* Redis Caching
* Email Notifications
* Real-Time Shipment Tracking
* Swagger Documentation
* CI/CD Pipeline

---

# 👨‍💻 Author

## Ajay Kumar Karmur

Backend Developer | Java | Spring Boot | Hibernate | REST APIs

---

# ⭐ If you found this project useful, give it a star on GitHub!
