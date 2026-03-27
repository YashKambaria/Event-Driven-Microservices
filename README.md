# Event-Driven E-Commerce System

A Spring Boot microservices project demonstrating a hybrid synchronous and asynchronous (event-driven) architecture. It uses OpenFeign for real-time inter-service communication and Apache Kafka for asynchronous event broadcasting.

## What This Project Does

The project implements an order processing workflow with real-time inventory validation and asynchronous notifications:
1. Users submit orders via an API endpoint.
2. The system **synchronously** verifies product availability and immediately deducts stock.
3. If successful, the order is saved into a database.
4. An event is **asynchronously** published to a Kafka topic.
5. Background services (like an Email Service) consume the event to send confirmations without blocking the main user request.

## Architecture



![Architecture Flow](./images/architecture.png)

This architecture solves a very common challenge in e-commerce: **balancing data consistency with user response times.**

- **Real-time consistency (Synchronous):** We cannot allow an order to go through if a product is out of stock. The `order-service` uses **OpenFeign** to synchronously talk to the `stock-service`. This ensures that inventory is validated and locked exactly when the order is placed, preventing overselling.
- **Fire-and-forget (Asynchronous):** Sending a confirmation email takes time and depends on an external SMTP server. We don't want the user to wait for this. Instead, we drop an `OrderEvent` into **Kafka**. The `email-service` picks it up separately, entirely decoupling the core transactional logic from external notifications.

## Project Structure & Services

### 1. `base-domain`
- A shared library module that contains common Data Transfer Objects (DTOs) used across multiple services.
- **Key Models:** `Order`, `OrderEvent`, `StockEntity`.

### 2. `order-service`
- Entry point for user orders.
- **Database:** MongoDB (Saves `OrderEntity`).
- **Core Workflow:**
  - Exposes `POST /api/v1/orders`.
  - Communicates with `stock-service` via a Feign Client (`StockClient`) to validate & update stock immediately.
  - Calculates the total price based on the response, saves the order in Mongo, and pushes an `OrderEvent` to Kafka.

### 3. `stock-service`
- Manages product inventory.
- **Database:** MongoDB (Stores `StockDto`).
- **Core Workflow:**
  - Exposes endpoints to add/update stock.
  - Exposes `POST /api/v1/validateAndupdate` which checks if requested quantity is available, deducts it, and returns the current state. Returns a `400 Bad Request` if stock is insufficient.

### 4. `email-service`
- **Core Workflow:**
  - Acts as a Kafka Consumer.
  - Listens to the `order_topics` topic.
  - Automatically receives the mapped `OrderEvent` and uses Java `SimpleMailMessage` to send a formatted order confirmation email.

## Technology Stack

- **Framework:** Spring Boot 3.5.x
- **Message Broker:** Apache Kafka
- **Database:** MongoDB
- **Inter-service Communication:** Spring Cloud OpenFeign
- **Java Version:** 17
- **Build Tool:** Maven

## Future Scalability

How this architecture is designed to scale:

1. **Horizontal Scaling of Consumers:** If order volume spikes and email processing introduces lag, we can simply spin up multiple instances of `email-service`. Because Kafka handles consumer groups, the topic load will automatically balance across all email service instances.
2. **Database Sharding:** As order history grows, the MongoDB collections (especially `orders`) can be sharded independently of the inventory data.
3. **Partitioned Messaging:** By partitioning the Kafka topic (e.g., using a `userId` or `productName` as the message key), we can ensure strict ordering per entity while retaining massive throughput capabilities.
4. **Transition to Full Saga:** If payment gateways and shipping integrations are added, the current synchronous stock deduction could evolve into a fully choreographed event-driven Saga (with compensating transactions) to keep latency low.

## How to Run

1. **Start Infrastructure:** 
   - Ensure MongoDB is running (default locally on port `27017`).
   - Ensure Apache Kafka and Zookeeper (or KRaft) are running (default `localhost:9092`).
2. **Build everything:**
   ```bash
   mvn clean install
   ```
3. **Start the Microservices:**
   - **Order Service** (Runs on port `8080`)
   - **Stock Service** (Runs on port `8081` - *ensure port is configured correctly*)
   - **Email Service** (Runs independently to listen to Kafka)

### Example API Request (Order Service)

```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop",
    "email": "customer@example.com",
    "qty": 1
  }'
```

*Note: Ensure "Laptop" exists in the Stock database with sufficient quantity before placing an order.*
