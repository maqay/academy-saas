# Academy SaaS (Quarkus Microservices)

This repo contains 3 microservices built with Quarkus and Java 17:

- **identity-service**: user registration, login, JWT (HS256)
- **courses-service**: CRUD for courses, secured by roles
- **orders-service**: create orders, simulate payment, send events to Kafka
- **common**: shared DTOs and events

## How to run (local dev)

Start Postgres and Kafka:
```bash
docker compose up -d

Buid the project:
    mvn clean install -DskipTests

Enter to each service and run:
    cd identity-service && mvn quarkus:dev
    cd courses-service && mvn quarkus:dev
    cd orders-service && mvn quarkus:dev
    
Demo

Register + login to get a JWT (identity, port 8081)

Create a course with role INSTRUCTOR (courses, port 8082)

Create + pay an order (orders, port 8083) → event is consumed by courses

See scripts/http-requests.http for examples