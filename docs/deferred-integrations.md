# Deferred Integrations

No external ERP integration is implemented during initialization. Candidate services are HRMS, Finance Administration, Budget Management, General Ledger, Cash & Banking, Audit & Compliance, and notification infrastructure.

RabbitMQ connection properties are placeholders only. No listener, publisher, queue, exchange, binding, routing key, event DTO, or contract is approved. Before integration, establish the owning service, API or event schema, tenant identity, authentication, failure handling, and startup behavior. An unavailable service must not silently produce fabricated financial results.

## ERP authentication and Keycloak

Live ERP authentication-service and Keycloak integration is deferred through M5 and assigned to M6. The [standalone identity boundary](technical-requirements.md#standalone-identity-and-security-boundary) isolates a controlled non-production adapter from domain services. The [roadmap](implementation-roadmap.md#m6--erp-identity-integration) defines M6 evidence and protected-production prerequisites. Existing templates and discovery records provide design context. The [candidate dossier](m1-bo-05-candidate-tenant-enrollment-provider-dossier.md) records the gaps in actual provider, client, tenant and withdrawal evidence.

Other deferred ERP integrations keep their ownership and separate scope. Completing M6 does not activate any of them. See the [BRS ownership register](business-requirements.md#12-ownership-and-deferred-integration-boundaries).
