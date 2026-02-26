# 🚀 Event-Driven Order Event Processor (Kafka)

## 📌 Overview
This project focuses on **Event-Driven Architecture**, using **Apache Kafka** as the communication backbone between services.

The main goal is to demonstrate **practical, real-world usage of asynchronous events**, covering resilience, idempotency, delivery guarantees, and integration testing.

---

## 🧠 Core Concepts
- Event-Driven Architecture (EDA)
- Asynchronous communication
- Low coupling between services
- Event reprocessing
- Delivery guarantees
- Fault tolerance and resiliency

---

## 🛠️ Technology Stack
- Java 21
- Spring Boot 3
- Apache Kafka
- Spring Kafka
- PostgreSQL
- Testcontainers
- Docker Compose

---

## 🔁 System Flow
1. The API receives a request to create an order
2. An `OrderCreatedEvent` is published to Kafka
3. A Kafka consumer processes the event
4. The order is persisted or updated
5. Failures are handled using retry strategies and a Dead Letter Queue (DLQ)

---

## 🧪 Testing Strategy
- Domain-level unit tests
- Integration tests using a real Kafka broker (via Testcontainers)
- Idempotency validation to prevent duplicate processing

---

## ▶️ How to Run
```bash
docker-compose up