# SmartGuard-BackEnd

Spring Boot backend for the **SmartGuard** IoT-Based Smart Home Motion Detection and Alert System. It manages users, devices, Wi-Fi configurations, motion alerts, authentication, and email notifications.

## Features

- User Registration & Login
- JWT Authentication & Authorization
- Device Management
- Wi-Fi Configuration Management
- Motion Alert Storage
- Email Notifications for Motion Detection
- User Profile Management
- RESTful APIs
- MySQL Database Integration

## Technology Stack

- Java
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA (Hibernate)
- MySQL
- Maven

## Project Structure
```
src/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── security/
├── config/
└── resources/
```

## Configuration

Update `application.properties` (or `application.yml`) with your configuration.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smartguard
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.mail.username=YOUR_EMAIL
spring.mail.password=YOUR_EMAIL_PASSWORD

jwt.secret=YOUR_SECRET_KEY
```

mvn spring-boot:run
./mvnw spring-boot:run

### API Responsibilities
  - Authentication
  - JWT Token Generation & Validation
  - User Management
  - Device Management
  - Wi-Fi Configuration
  - Motion Alert Management
  - Email Alert Service
### SmartGuard Architecture
```
ESP32
   │
   ▼
Arduino (C++)
   │
   ▼
Flask Device Service
   │
   ▼
Express Gateway
   │
   ▼
Spring Boot Backend
   │
   ▼
MySQL
   │
   ▼
React Dashboard
```

### License

#### This project is for educational and personal use.
