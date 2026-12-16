# Technical Requirements

## Approved initialization baseline

- Java 21; Spring Boot 3.3.5; Maven wrapper 3.9.6.
- Dedicated MySQL database `employee_finance_service`, configured through environment variables or deployment secrets.
- Hibernate `ddl-auto: none`; no entities, tables, or migrations at initialization.
- Port 9195.
- Only `/actuator/health` is exposed publicly; details and components are hidden. All other HTTP paths are denied.
- RabbitMQ starter and connection placeholders are present, but startup and health do not depend on a broker.
- No inter-service integration, controller, business API, or financial calculation is present.

## Required future design decisions

Approve the migration strategy before adding tables. Before any business API, define identity provider, JWT validation, tenant claim, permissions, tenant-scoped persistence, and audit handling. Before messaging, approve event contracts, queue topology, broker security, delivery guarantees, and failure handling. Financial concurrency requires a separate transaction and MySQL test plan.
