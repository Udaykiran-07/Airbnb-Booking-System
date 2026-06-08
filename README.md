# Airbnb Booking System

A backend application inspired by Airbnb that allows hosts to list properties and guests to search, book, and review properties. Built using **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **MySQL**.

---

# Features

## User Management

* Register as Host or Guest
* View all users

## Property Management

* Create property listings
* Update property details
* View all properties
* View property by ID
* Search properties by location
* View popular properties
* Property statistics

## Booking Management

* Create bookings
* Prevent overlapping bookings
* View guest booking history
* View bookings by property
* Cancel bookings
* Calculate total booking price

## Review Management

* Add reviews
* View property reviews

## Technical Features

* Spring Boot 3
* Spring Data JPA
* Hibernate ORM
* MySQL Database
* DTO Pattern
* Validation
* Global Exception Handling
* SLF4J Logging
* Swagger OpenAPI Documentation
* Pagination Support
* Concurrency-Safe Booking Handling

---

# Tech Stack

| Technology      | Version |
| --------------- | ------- |
| Java            | 21      |
| Spring Boot     | 3.x     |
| Spring Data JPA | Latest  |
| Hibernate       | Latest  |
| MySQL           | 8.x     |
| Maven           | Latest  |
| Lombok          | Latest  |
| Swagger OpenAPI | Latest  |

---

# Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.uday.airbnbbookingsystem
│   │       ├── controller
│   │       ├── service
│   │       │   └── impl
│   │       ├── repository
│   │       ├── entity
│   │       ├── dto
│   │       │   ├── request
│   │       │   └── response
│   │       ├── enums
│   │       ├── exception
│   │       ├── config
│   │       └── AirbnbBookingSystemApplication
│   │
│   └── resources
│       └── application.yml
│
└── test
```

---

# Database Setup

## Create Database

```sql
CREATE DATABASE airbnb_booking_system;
```

---

# Configure application.yml

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/airbnb_booking_system
    username: root
    password: your_password

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

server:
  port: 8080
```

Replace:

```text
your_password
```

with your MySQL password.

---

# ▶️ Run the Project

## Clone Repository

```bash
git clone https://github.com/Udaykiran-07/Airbnb-Booking-System.git
```

```bash
cd Airbnb-Booking-System
```

---

## Install Dependencies

```bash
mvn clean install
```

---

## Run Application

```bash
mvn spring-boot:run
```

or run:

```text
AirbnbBookingSystemApplication.java
```

from IntelliJ IDEA.

---

# Swagger Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

---

# API Endpoints

## User APIs

### Create User

```http
POST /users
```

Request:

```json
{
  "name": "Uday Kiran",
  "email": "uday@gmail.com",
  "role": "HOST"
}
```

### Get All Users

```http
GET /users
```

---

## Property APIs

### Create Property

```http
POST /properties
```

Request:

```json
{
  "title": "Luxury Villa",
  "description": "Sea View Villa",
  "location": "Goa",
  "pricePerNight": 5000,
  "hostId": 1
}
```

### Get All Properties

```http
GET /properties
```

### Get Property By ID

```http
GET /properties/{id}
```

### Search Property

```http
GET /properties/search?location=Goa
```

### Update Property

```http
PUT /properties/{id}
```

### Popular Properties

```http
GET /properties/popular
```

### Property Statistics

```http
GET /properties/{id}/stats
```

---

## Booking APIs

### Create Booking

```http
POST /bookings
```

Request:

```json
{
  "propertyId": 1,
  "guestId": 1,
  "startDate": "2026-06-10",
  "endDate": "2026-06-15"
}
```

### Get Guest Bookings

```http
GET /bookings/guest/{guestId}
```

### Get Property Bookings

```http
GET /bookings/property/{propertyId}
```

### Cancel Booking

```http
PUT /bookings/{id}/cancel
```

---

## Review APIs

### Create Review

```http
POST /reviews
```

Request:

```json
{
  "propertyId": 1,
  "guestId": 1,
  "rating": 5,
  "comment": "Amazing stay!"
}
```

### Get Property Reviews

```http
GET /reviews/property/{propertyId}
```

---

# 🔒 Booking Validation Logic

The system prevents overlapping bookings.

Example:

```text
Booking 1:
10 Jun - 15 Jun

Booking 2:
12 Jun - 14 Jun
```

Result:

```text
Booking Rejected
```

This ensures that a property cannot be booked by multiple guests for the same dates.

---

# Property Statistics

Example Response:

```json
{
  "propertyId": 1,
  "totalBookings": 12,
  "totalReviews": 8,
  "averageRating": 4.5
}
```

---

# Logging

SLF4J Logging is implemented for:

* User Creation
* Property Creation
* Booking Creation
* Booking Cancellation
* Review Creation

Example:

```text
INFO User Created - ID: 1

INFO Property Created - ID: 1

INFO Booking Created - ID: 1

INFO Booking Cancelled - ID: 1

INFO Review Created - ID: 1
```

---

# Future Enhancements

* JWT Authentication
* Spring Security
* Redis Caching
* Docker Support
* Email Notifications
* Payment Gateway Integration
* Recommendation Engine

---

# Author

**Shanmuga Sri Udaykiran M S**

