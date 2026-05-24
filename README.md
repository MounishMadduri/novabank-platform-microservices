# NovaBank Platform

Enterprise Banking Microservices Platform built using Spring Boot and modern distributed systems architecture.

## Architecture

- API Gateway
- Eureka Service Registry
- Customer Service
- Loan Service
- Payment Service
- Kafka Event Streaming

## Tech Stack

- Java 21
- Spring Boot
- Spring Cloud
- Eureka
- OpenFeign
- Kafka
- PostgreSQL
- Liquibase
- Docker
- Resilience4j

## Enterprise Features

- Microservices Architecture
- API Gateway Routing
- Service Discovery
- Distributed Transactions (Saga Pattern)
- Event-Driven Architecture
- Circuit Breakers
- Kafka Messaging
- Centralized Logging
- Correlation IDs
- Liquibase Versioning

## Services

### customer-service
Handles customer onboarding and KYC workflows.

### loan-service
Handles loan applications and distributed loan workflows.

### payment-service
Handles loan disbursement processing using Kafka consumers.

### api-gateway
Centralized API routing layer.

### service-registry
Eureka-based service discovery.

## Event-Driven Flow

Loan Approved
→ Kafka Event Published
→ Payment Service Consumes
→ Loan Disbursement Created

## Future Enhancements

- Dockerization
- Kubernetes Deployment
- AWS Deployment
- JWT Security
- Observability Stack