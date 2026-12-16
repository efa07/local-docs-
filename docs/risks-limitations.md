# Risks and Limitations

- Business rules are unapproved; there are no financial flows or tenant-facing APIs.
- No database migration strategy is approved. The service must not generate tables; normal startup requires a separately provisioned MySQL database and environment-provided credentials.
- Initial security denies all paths except a minimal public health response. Authentication and tenant isolation must be approved and implemented before business APIs.
- RabbitMQ connection settings are inactive placeholders. The broker health indicator is disabled, so health does not attest broker connectivity.
- The test profile uses H2. Future financial tables and concurrency-sensitive behavior require tests against the supported MySQL engine.
- Normal-profile startup against a real MySQL database remains unverified until an empty database and credentials are supplied.
- Docker and CI configuration are outside the initialization scope.
