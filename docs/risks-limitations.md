# Risks and Limitations

## Current baseline — 16 December 2026

- Standalone development does not require the live ERP identity service. The controlled placeholder remains a proposed M1 capability. Its isolation, trusted actor attribution, scoped permissions and production start/deploy rejection require evidence. Actual tenant enrollment, issuer compatibility, role/membership freshness and custody are open production dependencies for M6. See the [candidate dossier](m1-bo-05-candidate-tenant-enrollment-provider-dossier.md).
- Existing M1 controls and unresolved issues remain. These include finite audit terminal inspection, quarantine and durable audit consistency, original-action maker and policy provenance, idempotency and concurrency, and migration, separate-target, least-privilege, recovery and capacity evidence. Scope and criteria are in the [M1 closure assessment](m1-final-closure-assessment.md). TI-01 current-code MySQL verification is NOT VERIFIED. Prior limited runs and H2 do not establish it.
- The BRS records approved controls and outstanding policy inputs. Missing rates, formulas, statutory rules and business approvals limit the applicable financial functionality. M5 assesses standalone readiness. Production release additionally requires M6 and the applicable release gates.
- RabbitMQ settings remain placeholders for deferred messaging. A healthy process does not establish broker, identity-provider or production readiness.

## Historical initialization constraints

The following statements describe initialization. Subsequent slices and historical evidence are recorded in the [implementation plan](implementation-plan.md) and [progress](../PROGRESS.md).

- Business rules are unapproved; there are no financial flows or tenant-facing APIs.
- No database migration strategy is approved. The service must not generate tables; normal startup requires a separately provisioned MySQL database and environment-provided credentials.
- Initial security denies all paths except a minimal public health response. Authentication and tenant isolation must be approved and implemented before business APIs.
- RabbitMQ connection settings are inactive placeholders. The broker health indicator is disabled, so health does not attest broker connectivity.
- The test profile uses H2. Future financial tables and concurrency-sensitive behavior require tests against the supported MySQL engine.
- Normal-profile startup against a real MySQL database remains unverified until an empty database and credentials are supplied.
- Docker and CI configuration are outside the initialization scope.
