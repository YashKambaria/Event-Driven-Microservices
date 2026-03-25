# LearnKafka Project

A Spring Boot microservices project demonstrating Kafka message streaming for order processing.

## What This Project Does

The project implements an event-driven architecture where:
1. Users submit orders through an API endpoint
2. Orders are published to a Kafka topic as events
3. Multiple services consume and process these events asynchronously

## Project Structure

```
├── base-domain/          # Shared DTOs and domain models
├── order-service/        # REST API + Kafka producer
├── stock-service/        # Kafka consumer for orders
└── email-service/        # Additional service (placeholder)
```

## Services Overview

### 1. base-domain
- Shared library containing common data models
- **Key Classes:**
  - `Order` - Order details (orderId, name, qty, price)
  - `OrderEvent` - Event wrapper (message, status, order)

### 2. order-service
- REST API for creating orders
- Publishes order events to Kafka
- **Key Components:**
  - `OrderController` - REST endpoint `POST /api/v1/orders`
  - `OrderProducer` - Sends OrderEvent to Kafka topic
  - `KafkaTopicConfig` - Creates "order_topics" Kafka topic
- **Port:** 8080

### 3. stock-service
- Consumes order events from Kafka
- Processes orders asynchronously
- **Key Components:**
  - `OrderConsumer` - Listens to "order_topics" and logs events
- **Dependency:** Uses base-domain DTOs

### 4. email-service
- Placeholder service for future email notifications

## Workflow

```
User Request
  ↓
POST /api/v1/orders (Order-Service)
  ↓
OrderProducer sends OrderEvent to Kafka
  ↓
OrderConsumer (Stock-Service) receives event
  ↓
Event is logged/processed
```

## Technology Stack

- **Framework:** Spring Boot 3.5.12
- **Message Broker:** Apache Kafka
- **Java Version:** 17
- **Build Tool:** Maven
- **Libraries:** Lombok, Spring Kafka

## Prerequisites

- Java 17
- Apache Kafka running on `localhost:9092`
- Maven

## How to Run

1. **Start Kafka** (ensure it's running)
   ```
   localhost:9092
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Start order-service**
   ```bash
   cd order-service
   mvn spring-boot:run
   ```
   (Runs on http://localhost:8080)

4. **Start stock-service**
   ```bash
   cd stock-service
   mvn spring-boot:run
   ```

## Sample API Request

**Create an Order:**
```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop",
    "qty": 1,
    "price": 999.99
  }'
```

**Response:**
```
Order placed Successfully
```

The order will be published to Kafka and consumed by stock-service, appearing in the service logs.

## Configuration

**order-service/src/main/resources/application.yaml**
- Kafka bootstrap servers: `localhost:9092`
- Topic name: `order_topics`
- Port: 8080

**stock-service/src/main/resources/application.yaml**
- Kafka bootstrap servers: `localhost:9092`
- Topic name: `order_topics`
- Consumer group-id: configurable
