# 🏦 Nimbus Banking System

> **Production-grade core banking platform** built with Java 21, Spring Boot 3.2, and a
> domain-driven microservices architecture. Designed to handle high-volume financial
> transactions with ACID guarantees, real-time risk evaluation, and full audit compliance.

[![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![Apache Kafka](https://img.shields.io/badge/Kafka-Event--Driven-black?style=flat-square&logo=apachekafka)](https://kafka.apache.org/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue?style=flat-square&logo=postgresql)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Containerised-2496ED?style=flat-square&logo=docker)](https://www.docker.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)](LICENSE)

---

## What Is This?

Nimbus is a **core banking backend** that implements the full financial transaction
lifecycle — from customer identity and account management through to payment
processing, risk evaluation, statement generation, and compliance audit logging.

It is architected as **9 independently deployable microservices** communicating via
REST and event-driven messaging, designed with the same patterns used in
production fintech systems at scale.

**Built to demonstrate:**
- Domain-driven microservice decomposition in a regulated fintech domain
- ACID transaction integrity across distributed services
- Real-time risk scoring integrated into the payment flow
- Event-driven audit trails for compliance
- API Gateway pattern with centralised auth via Identity Service

---

## Architecture Overview

```
                        ┌─────────────────────────────┐
  Client (Web/Mobile)──▶│       Gateway Service        │
                        │  Auth · Rate Limiting · Routing│
                        └─────────────┬───────────────┘
                                      │
              ┌───────────────────────┼───────────────────────┐
              │                       │                       │
              ▼                       ▼                       ▼
    ┌─────────────────┐   ┌─────────────────┐   ┌─────────────────┐
    │ Identity Service│   │ Account Service │   │ Payment Service │
    │ JWT · OAuth2    │   │ Balances · KYC  │   │ Transfers · FX  │
    └─────────────────┘   └────────┬────────┘   └────────┬────────┘
                                   │                     │
                    ┌──────────────┼─────────────────────┤
                    │              │                     │
                    ▼              ▼                     ▼
          ┌──────────────┐  ┌──────────────┐  ┌──────────────────┐
          │ Risk Service │  │  Statement   │  │ Notification     │
          │ Fraud · Score│  │  Service     │  │ Service          │
          └──────────────┘  └──────────────┘  └──────────────────┘
                    │
                    ▼
          ┌──────────────┐
          │ Audit Service│
          │ Compliance · │
          │ Event Log    │
          └──────────────┘
```

**All inter-service events flow through Apache Kafka** — ensuring durable,
replayable, at-least-once delivery with full decoupling between producers
and consumers.

---

## Services

### 🔐 Identity Service
Handles customer authentication and authorisation across the platform.
- JWT token issuance and validation
- OAuth2 resource server integration
- Role-based access control (CUSTOMER, TELLER, ADMIN)
- Session management and token revocation

### 🏦 Account Service
Core domain service owning account state and balance management.
- Current, savings, and fixed deposit account types
- Real-time balance enquiry with read/write separation
- KYC status tracking per customer
- Account lifecycle: open → active → dormant → closed

### 💳 Payment Service
Orchestrates the full payment transaction lifecycle.
- Domestic transfers (NEFT/RTGS/IMPS equivalent)
- Idempotent transaction processing with deduplication keys
- Saga pattern for distributed transaction consistency
- Compensating transactions for rollback on failure

### ⚠️ Risk Service
Real-time risk and fraud evaluation integrated into the payment flow.
- Rule-based risk scoring per transaction
- Velocity checks (transaction frequency, amount thresholds)
- Synchronous risk gate — payments blocked on HIGH risk score
- Risk event publishing for async audit and ML model training

### 🔔 Notification Service
Event-driven customer communication triggered by platform activity.
- Kafka consumer listening to payment, account, and risk events
- Email and SMS notification dispatch
- Template-based message rendering
- Retry with exponential backoff on delivery failure

### 📄 Statement Service
On-demand and scheduled account statement generation.
- Paginated transaction history retrieval
- PDF statement generation
- Date-range filtering with cursor-based pagination
- Scheduled monthly statement jobs

### 🔍 Audit Service
Immutable compliance audit log for all platform events.
- Append-only event store (no updates, no deletes)
- Kafka consumer capturing all domain events
- GDPR-compliant data retention policies
- Queryable by customer, event type, and date range

### 🌐 Gateway Service
Single entry point for all external API traffic.
- Request routing to downstream services
- JWT validation and principal propagation
- Rate limiting per customer and per endpoint
- Request/response logging for observability

### 📦 Nimbus Shared
Shared library consumed by all services.
- Common domain events (Kafka message contracts)
- Shared DTOs and API response envelope
- Exception handling framework
- Utility classes and common validators

---

## Key Technical Decisions

### Why Saga Pattern for Payments?
A payment transfer touches two accounts (debit + credit) across service
boundaries. A distributed transaction using 2PC would create tight coupling
and availability risk. The Saga pattern allows each step to succeed or trigger
a compensating action independently — ensuring eventual consistency without
a distributed lock.

### Why Kafka for Inter-Service Events?
All domain events (payment initiated, risk scored, account debited, notification
triggered) are published to Kafka topics. This decouples producers from consumers,
gives the Audit Service a durable replay log, and allows the Notification Service
to process events asynchronously without slowing the payment critical path.

### Why Synchronous Risk Gate?
The Risk Service is called synchronously by Payment Service before committing
a transaction. This is a deliberate trade-off — it adds latency to the payment
path (~10-20ms) but ensures HIGH-risk transactions are blocked before any
money moves. LOW/MEDIUM risk transactions proceed; the risk event is also
published to Kafka for async ML model feedback.

### Why Append-Only Audit Store?
Financial audit logs must be tamper-proof. The Audit Service consumes all
domain events from Kafka and writes them to an append-only table with no
UPDATE or DELETE paths in the service layer. This satisfies SOC2 and
financial compliance requirements.

---

## Tech Stack

| Concern | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.2, Spring Cloud |
| API | REST (Spring MVC), Spring Security |
| Messaging | Apache Kafka |
| Database | PostgreSQL 15 |
| Auth | JWT, OAuth2 (Spring Security) |
| Containerisation | Docker, Docker Compose |
| Build | Maven (multi-module) |
| Code Quality | Checkstyle |

---

## Getting Started

### Prerequisites
- Java 21+
- Docker & Docker Compose
- Maven 3.9+

### Run Locally

```bash
# Clone the repo
git clone https://github.com/Eomaxl/NimbusBankingSystem.git
cd NimbusBankingSystem

# Start infrastructure (Kafka, PostgreSQL, Zookeeper)
docker-compose -f docker/docker-compose.yml up -d

# Build all services
mvn clean install -DskipTests

# Start services (order matters for dependency resolution)
# 1. Identity → 2. Account → 3. Risk → 4. Payment → 5. Others
cd identity-service && mvn spring-boot:run &
cd account-service  && mvn spring-boot:run &
cd risk-service     && mvn spring-boot:run &
cd payment-service  && mvn spring-boot:run &
```

### API Quick Reference

```bash
# Register a customer
POST /api/v1/identity/register
{ "name": "Jane Doe", "email": "jane@example.com", "password": "..." }

# Open an account
POST /api/v1/accounts
{ "customerId": "uuid", "type": "CURRENT" }

# Initiate a payment
POST /api/v1/payments/transfer
{ "fromAccountId": "uuid", "toAccountId": "uuid", "amount": 5000.00, "currency": "INR" }

# Fetch account statement
GET /api/v1/statements/{accountId}?from=2025-01-01&to=2025-03-31
```

---

## Project Structure

```
NimbusBankingSystem/
├── gateway-service/          # API Gateway — entry point for all clients
├── identity-service/         # Auth, JWT, OAuth2
├── account-service/          # Account management, balances
├── payment-service/          # Transaction processing, Saga orchestration
├── risk-service/             # Real-time fraud and risk scoring
├── notification-service/     # Event-driven customer notifications
├── statement-service/        # Statement generation and history
├── audit-service/            # Immutable compliance event log
├── nimbus-shared/            # Shared DTOs, events, utilities
├── docker/                   # Docker Compose infrastructure config
├── checkstyle.xml            # Code quality enforcement
└── pom.xml                   # Maven multi-module parent POM
```

---

## Design Patterns Used

| Pattern | Where Applied |
|---|---|
| **Saga (Choreography)** | Payment transfer across account boundaries |
| **API Gateway** | Single entry point, auth, rate limiting |
| **Event-Driven Architecture** | Kafka topics between all services |
| **Idempotent Consumer** | Payment and notification services |
| **Append-Only Event Store** | Audit service compliance log |
| **Domain-Driven Design** | Service boundaries aligned to banking domains |
| **Shared Kernel** | `nimbus-shared` for cross-service contracts |

---

## Roadmap

- [ ] Loan origination service (application → approval → disbursement)
- [ ] FX currency conversion with live rate feed
- [ ] ML-based fraud model replacing rule engine in Risk Service
- [ ] GraphQL API layer for flexible client queries
- [ ] Distributed tracing with Jaeger/OpenTelemetry
- [ ] gRPC for high-frequency internal service calls

---

## Author

**Sourav Snigdha Mansingh**
Senior Backend Engineer | Java · Kafka · Distributed Systems

🔗 [LinkedIn](https://www.linkedin.com/in/sourav-snigdha-mansingh/)
🐙 [GitHub](https://github.com/Eomaxl)
✍️ [Medium](https://souravsnigdha.medium.com/)

*Open to Senior Backend Engineer and Staff Engineer roles — Bengaluru, Remote India, or Remote Global.*

---

> ⭐ If you find this useful for learning distributed banking systems or interview prep,
> a star goes a long way!
