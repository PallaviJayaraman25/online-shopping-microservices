# Online Shopping Microservices

A Spring Boot microservices project for an online shopping backend, using Eureka for service discovery and separate MySQL databases for each core domain service.

## Services & Databases
- `discovery-server` — Eureka service registry
- `api-service` — API entry point
- `user-service` — `userdb`
- `product-service` — `productdb`
- `order-service` — `orderdb`
- `payment-service` — `paymentdb`

## Setup
1. Create `userdb`, `productdb`, `orderdb`, and `paymentdb` in MySQL.
2. Start `discovery-server` first, then run the remaining services using `mvnw.cmd spring-boot:run` (Windows) or `./mvnw spring-boot:run` (macOS/Linux).
