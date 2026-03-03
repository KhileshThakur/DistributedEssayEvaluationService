# Distributed Essay Evaluation System
Spring Boot + Kafka + PostgreSQL + HTML UI

---

## Project Overview

This project is a **distributed, event-driven microservices system** that processes student essay submissions asynchronously using **Apache Kafka**.

It demonstrates:

- Event-driven architecture
- Kafka producer/consumer groups
- Retry mechanism
- Dead Letter Topic (DLT)
- Idempotent consumer pattern
- Multi-service communication
- Database ownership per service
- Simple HTML UI
- Production-ready configuration using profiles

---

# Architecture

## High-Level Flow

```
Browser (HTML UI)
        ↓
Submission Service (8081)
        ↓
Kafka Topic: essay-submitted
        ↓
Evaluation Service (8082)
        ↓
Kafka Topic: essay-evaluated
        ↓
Result Service (8083)
        ↓
PostgreSQL Database
        ↓
Kafka Topic: essay-finalized
```

---

# Microservices

---

## 1️. Submission Service (Port: 8081)

### Responsibilities:
- Accept essay submissions
- Store essay in DB
- Publish `essay-submitted` event

### Produces:
```
essay-submitted
```

---

## 2️. Evaluation Service (Port: 8082)

### Responsibilities:
- Consume `essay-submitted`
- Compute:
    - Word count
    - Readability score
    - Plagiarism score
    - Grade
- Publish `essay-evaluated`

### Topics:
```
Consumes: essay-submitted
Produces: essay-evaluated
Dead Letter Topic: essay-submitted-dlt
```

---

## 3️. Result Service (Port: 8083)

### Responsibilities:
- Consume `essay-evaluated`
- Enforce idempotency
- Store result in DB
- Publish `essay-finalized`
- Provide REST APIs
- Serve HTML UI

---

# Database Design

Single PostgreSQL instance  
Separate logical ownership per service.

### Tables

```
essays             → Owned by Submission Service
essay_results      → Owned by Result Service
processed_events   → Idempotency tracking
```

---

# Kafka Concepts Implemented

## Topics

```
essay-submitted
essay-evaluated
essay-finalized
essay-submitted-dlt
```

## Consumer Groups

```
evaluation-group
result-group
```

## Retry Strategy

Configured using:

```
DefaultErrorHandler
FixedBackOff (3 retries)
DeadLetterPublishingRecoverer
```

## Dead Letter Topic (DLT)

Failed evaluation messages are routed to:

```
essay-submitted-dlt
```

## ErrorHandlingDeserializer

Prevents consumer crash on deserialization failure.

---

# Idempotency Strategy

Two layers of protection:

## 1️. Business-Level Idempotency

```
Check essayId before insert
```

Prevents duplicate essay storage.

## 2️. Event-Level Idempotency

```
Check eventId before processing
```

Prevents duplicate Kafka message processing.

This ensures safe reprocessing in case of:

- Kafka redelivery
- Consumer restart
- Rebalancing
- Manual message injection

---

# Web UI

Simple HTML + CSS interface served by Result Service.

### Features:

- Submit essay
- View total processed count
- View all evaluated essays

Access UI:

```
http://localhost:8083
```

---

# Event Flow Explained

## Step 1 - Submission

User submits essay → Submission Service:

```
Save essay to DB
Publish essay-submitted event
```

---

## Step 2 - Evaluation

Evaluation Service:

```
Consume essay-submitted
Compute metrics
Publish essay-evaluated
```

If failure:

```
Retry 3 times
Send to essay-submitted-dlt
```

---

## Step 3 - Result Processing

Result Service:

```
Consume essay-evaluated
Check idempotency
Store in DB
Publish essay-finalized
```

---

# 🛡 Production Hardening Implemented

| Feature | Status |
|----------|--------|
| Retry | ✅ |
| Dead Letter Topic | ✅ |
| ErrorHandlingDeserializer | ✅ |
| Idempotent Consumer | ✅ |
| Event Propagation | ✅ |
| Profile-based config | ✅ |
| Unique constraints | ✅ |
| Transactional DB writes | ✅ |

---

# Project Structure

```
root/
 ├── submission-service/
 ├── evaluation-service/
 ├── result-service/
 ├── docker (Kafka / Redpanda)
```

---

# Configuration

Each service supports:

```
application.yml
application-dev.yml
application-prod.yml
```

Credentials are externalized.

---

# How To Run

## 1️. Start Kafka (Redpanda)

```
docker run ...
```

## 2️. Start PostgreSQL

Ensure database:

```
essaydb
```

## 3️. Start Services

Run in order:

```
submission-service
evaluation-service
result-service
```

## 4️. Open UI

```
http://localhost:8083
```

---

# What This Project Demonstrates

- Event-driven architecture
- Microservice decoupling
- Kafka producer-consumer model
- Consumer groups
- Partition-based scaling
- Rebalancing concept
- Fault tolerance
- Retry strategy
- Dead-letter pattern
- Distributed system debugging
- Clean service ownership

---

# Future Improvements

- Docker Compose full environment
- Observability (Micrometer + Prometheus)
- OpenAPI documentation
- Authentication layer
- Notification service
- Kafka transactions (exactly-once semantics)
- Schema Registry

---

# Key Learning Outcomes

After completing this project, you understand:

- How Kafka really works
- Why idempotency is critical
- How retries behave in distributed systems
- Why DLT is important
- How consumer groups scale
- How event chaining works
- How to design resilient microservices

---

# Author

Built as a hands-on distributed systems learning project using:

```
Spring Boot
Apache Kafka
PostgreSQL
Docker
HTML/CSS
```

---

This is a portfolio-level distributed system project.