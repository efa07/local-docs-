# Deferred Integrations

No external ERP integration is implemented during initialization. Candidate services are HRMS, Finance Administration, Budget Management, General Ledger, Cash & Banking, Audit & Compliance, and notification infrastructure.

RabbitMQ connection properties are placeholders only. No listener, publisher, queue, exchange, binding, routing key, event DTO, or contract is approved. Before integration, establish the owning service, API or event schema, tenant identity, authentication, failure handling, and startup behavior. An unavailable service must not silently produce fabricated financial results.
