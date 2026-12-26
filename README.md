# Online Shopping Microservices

A Spring Boot microservices project for an online shopping backend, using Eureka for service discovery and separate MySQL databases for each core domain service.

## Architecture & Services

| Service | Purpose | Database |
| :--- | :--- | :--- |
| `discovery-server` | Eureka Service Registry for service discovery | — |
| `api-service` | API service / entry point | — |
| `user-service` | User management | `userdb` |
| `product-service` | Product catalog management | `productdb` |
| `order-service` | Order processing and orchestration | `orderdb` |
| `payment-service` | Payment processing | `paymentdb` |

## Prerequisites

- Java (JDK 17+ recommended)
- Maven (or use the included `mvnw` / `mvnw.cmd` wrapper in each service)
- MySQL Server

## Configuration & Setup

1. **Create the MySQL databases:**
   ```sql
   CREATE DATABASE userdb;
   CREATE DATABASE productdb;
   CREATE DATABASE orderdb;
   CREATE DATABASE paymentdb;
