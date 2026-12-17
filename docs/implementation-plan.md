# Implementation Plan

## Current scope and sequencing — 16 December 2026

Use the [M1–M6 roadmap](implementation-roadmap.md) and [standalone identity requirements](technical-requirements.md#standalone-identity-and-security-boundary). Through M5, plan and verify standalone behavior using the provider-neutral context boundary and an explicitly enabled non-production adapter once separately authorized. M6 owns the actual Keycloak/ERP identity chain. The historical Slice 2 continuation and Slice 3 Gate 0 references to trusted tokens apply to the configuration and work described there. Local M1 trust checks and applicable assembled-path evidence still apply. Actual ERP issuer, membership, scoped roles and gateway evidence are required at M6 before protected production use.

The [M1 scope matrix](m1-acceptance-scope-decision-matrix.md) controls current standalone acceptance. Future placeholder work must preserve the current reject-by-default controls, demonstrate production exclusion and use explicit test actors with caller-supplied identity rejected. Outstanding BO-M1-05 requirements remain in the [technical resolution](m1-technical-decision-resolution.md) and [production prerequisite plan](m1-bo-05-prerequisite-architecture-evidence-plan.md). Keep historical implementation and test records scoped to their revisions. M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. M2 NOT AUTHORIZED. Require a separate release for implementation and verification.

## BO-M1-05 authorization and execution status — 17 December 2026

Efa first authorized preparation of a narrow plan under BO-M1-05-05. A later explicit Business Owner instruction conditionally authorized implementation against the reviewed 16 December plan, blob `8f1f5744399c3cf1744fec38ac049fa239e91963`, subject to its stop rules. The attempt stopped before any implementation edits. The plan’s original “Implementation NOT AUTHORIZED” text records its preparation baseline. The later instruction and stop outcome are recorded separately in the [prerequisite evidence plan](m1-bo-05-prerequisite-architecture-evidence-plan.md#baseline-decisions-and-evidence-labels).

Implementation remains blocked under that conditional authorization. Evidence is still missing for authoritative tenant/issuer enrollment, provider subject compatibility, status and withdrawal, evidence custody, and original-action maker provenance. Supported MySQL and operational verification remain separate gates. The deferral to M6 grants no implementation release or permission to resume the stopped plan. The standalone placeholder needs its own scoped authorization. All 81 BO-M1-05 acceptance cases remain **NOT RUN**.

## Proposed M1 implementation and verification packages

These packages are planning boundaries. **No M1 implementation package authorized by this documentation task.** The Business Owner must explicitly authorize the bounded implementation or verification work, including target, effects, methods and stop conditions where applicable. ChatGPT independently advises on design and evidence. Codex produces evidence under authorization. Independently applicable obligations retain their source and scope. For BO-M1-05 use the [81-case milestone index](m1-bo-05-verification-milestone-classification.md) alongside the original pinned plan and its recorded stop.

| Proposed package | Scope and matrix IDs | Prerequisites and dependencies | Expected verification evidence | Exclusions | Authorization before execution |
| --- | --- | --- | --- | --- | --- |
| 1. Standalone identity foundation | Provider-neutral context, isolated synthetic identity and production rejection, actual local JWT validation, tenant/actor enforcement and safe attribution (M1-05/07/09/18). | Scoped local trust and fixture design, approved actor rules and test-only identity boundary. Supply trusted actor context to packages 2–4. | Signed JWT positive and negative cases, fail-closed spoof/mismatch/cross-tenant and self-approval tests, exact identity readback and production-fence denial. | Live ERP adapter, enrollment, provider lifecycle, gateways and production activation. | Separate Business Owner implementation and verification scope for adapter, trust controls and fixtures. |
| 2. Audit history and access-event traceability | Bounded positive business-history classification, separate target-linked read events, required auditing for empty results, no success on audit-write failure (M1-08–12). | Package 1 identity contract, shared transaction/evidence contract with package 4; [pending BO-M1-04 decision](m1-technical-decision-resolution.md#business-owner-decision--finite-audit-inspection) and a workable procedure for exceptional inspection. | Tenant, object and role denials, bounded history unaffected by access events, target/event readback and audit-fault rollback. Separate rehearsal if offline scope is accepted. | Advanced filters, pagination, export and assumed completeness from repeated queries. Offline procedure remains a separate scope and operating decision. | Owner release for application audit changes and tests; separate express releases for any snapshot, restore or inspection. |
| 3. Evidence ownership and quarantine lifecycle | Ownership, attachment history, exact reference authorization and shared durable quarantine (M1-05/08/09/15/16). | Trusted identity, verified owner/reference boundary, explicit lock and transaction design, package 5 engine evidence. | Missing/corrupt content, bounded upload faults, repeat and concurrent quarantine, detach/attach races, integrity-event durability and no cross-tenant change. | Another domain’s decision, unapproved financial evidence rules, scanner or production deployment. | Owner release for the narrow lifecycle implementation, fixtures and each applicable MySQL operation. |
| 4. Shared financial-control persistence, policy provenance and transaction safety | Exact attribution, policy stages and publication, original maker, correction/reversal safeguards, idempotency and committed audit (M1-05/06/08/09/13/14/17/18). | Package 1 context, verified audit contract, authoritative original-action interface before enabled correction, reviewed schema and package 5 engine verification. | Exact bytes/tenant keys, valid and invalid provenance, self-approval/substitution denials, commit/rollback and ambiguity, policy races and durable retry outcomes. | Domain money movement and inferred historical attribution. Keep correction denied where authoritative owner data is absent. | Owner release for exact control designs, scope, fixtures and separate engine operations. |
| 5. MySQL, migration, least-privilege and assembled-application acceptance | Current engine, protected database roles, supported migrations, concurrency/fault execution and five-part smoke (M1-01–08/13–20/23/31 as applicable). | Authoritative target and deployment inventory, preservation and custody, reviewed forward migration and least-privilege designs, D-D applicability and D-E evidence, packages 1–4 for the candidate paths exercised. | Identified disposable MySQL, TLS/account/grant traces, required successes and denied operations, schema/checksum and applicable populated-upgrade readback, TI-01 and approved M1-19 evidence. | Historical target reuse, broad grants, assumptions from H2, live ERP, and positive business route inside M1-19. O-05 stays separate. | Owner-authorized target preparation, connection, grants, migration, application startup/health and verification as individually applicable. |
| 6. Backup/restore, measured capacity and final M1 evidence closure | Functional restore, measured M1 baseline, custody and status ledger (M1-00/04/20–22; M1-27 production objectives separate). | Verified artifacts and isolated target, approved workload/method, restore and custody responsibilities, actual results from applicable earlier packages. | Backup and restore comparison, restored reads, recorded workload/environment/method/results/limits, sanitized evidence inventory and complete per-criterion T1/M1 dispositions. | Invented production capacity or recovery objectives, protected original evidence changes, M2 and production release. | Owner release for backup/restore, measurement and test operations; distinct T1 scope and M1 acceptance decisions after evidence and independent advisory review. |

**T1 OPEN. M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. All 81 BO-M1-05 cases NOT RUN. M2 NOT AUTHORIZED. Placeholder implementation NOT AUTHORIZED.**

## Completed milestone: initialization

Create the approved Spring Boot skeleton, Maven wrapper, MySQL and inert RabbitMQ properties, health-only security, isolated tests, and documentation. Do not add business APIs, financial entities, migrations, inter-service integrations, Dockerfile, or Jenkinsfile.

## Approved decisions

Java 21, Spring Boot 3.3.5, Maven wrapper 3.9.6, MySQL database `employee_finance_service`, port 9195, Hibernate `ddl-auto: none`, public health only, no broker-dependent startup.

## Validation

Run `java -version`, `./mvnw -B -version`, and `./mvnw -B clean test` with Java 21. Tests cover isolated startup, health exposure, denial of other paths, and absence of generated tables.

## Completion record

Java 21.0.13.1 and Maven wrapper 3.9.6 were verified. The final `./mvnw -B clean test` passed: 3 tests, 0 failures, 0 errors, 0 skipped. Tests confirmed isolated startup, public health with hidden details, denial of other paths, `ddl-auto: none`, and no generated tables in the H2 test database. Normal-profile startup against MySQL was not run because no provisioned database or credentials were supplied.

## Next milestone

The owner authorized documentation-only drafting of the Business Requirements Specification. The owner-review revision is in `docs/business-requirements.md` and is **not approved**. Owner and stakeholder review of D01–D18 and the D07/D10/D11/D12 child decisions, followed by explicit BRS approval, is required before technical design or domain implementation. No code, schema, migration, configuration, or integration work is in this milestone.

## Slice 2 completion — 14 December 2026

The owner authorized Slice 2 implementation and approved an active-tenant token with signed tenant_id and efs_roles claims. Implemented JWT authentication, immutable tenant/actor context, explicit role checks and fail-closed configuration. The historical milestone descriptions above precede this authorization.

Java 21.0.13.1 and Maven wrapper 3.9.6 were verified. The final ./mvnw -B clean test passed 30 tests with zero failures, errors or skipped tests. This includes 27 new security cases and all three existing regression tests. Signature verification uses deterministic test keys and mocked JWKS transport. Existing tests and assertions were preserved.

Deployment requires a trusted membership/tenant-role issuance integration, its issuer and JWKS endpoint, the EFS audience, and the recognized role catalogue. The trust setting defaults to false. README records chosen RS256, HTTPS, strict time validation and tenant syntax. Live Keycloak integration and MySQL persistence isolation remain unverified/deferred. Slice 1 migration versions and deployment-time execution remain in place. No financial schema or Git operation was introduced. Further milestones require separate owner authorization.

## Slice 2 ERP Keycloak configuration continuation — 14 December 2026

Completed the authorized environment-driven Keycloak configuration: KEYCLOAK_SERVER_URL, KEYCLOAK_REALM (saas-erp reference default), KEYCLOAK_ISSUER_URI, KEYCLOAK_JWKS_URI and KEYCLOAK_AUDIENCE. Explicit endpoints override derivation; existing EFS endpoint/audience aliases remain supported. HTTPS, explicit audience, recognized roles and the default-false trusted-issuance assertion remain required for protected access. No client secret, cluster address, messaging or discovery dependency was added.

Budget Management's realm/issuer conventions and bearer forwarding were inspected. Its ordinary role mapping and tenant fallback were not reused. The gateway implementation was not available for verification. README documents the external trusted membership and tenant-role token-issuance prerequisite; EFS does not implement that capability.

An initial regression run exposed constructor-binding ambiguity after adding configuration fields; explicit constructor binding corrected it. Final verification used JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64, Java 21.0.13.1 and ./mvnw -B clean test: 34 tests, zero failures, errors or skipped tests. Four configuration tests supplement the existing 30 tests without weakening them. Live Keycloak and real MySQL verification were not performed. Slice 1 Flyway and ddl-auto: none remain unchanged. Slice 2 is complete; further implementation requires separate authorization.

## Proposed M1 Slice 3 financial-control implementation sequence — 14 December 2026

**Planning status:** Revised technical design recorded in the decision log as a proposal. No Slice 3 implementation authorization, Java/DDL/config changes, or executable financial-policy acceptance criteria. Preserve M0 domain ownership, deployment-time Flyway, Hibernate `ddl-auto: none`, and Slice 2 active-tenant context. The seven domain workflows remain outside this slice.

### Gate 0 — review and environment

Review the proposed shared schema, runtime/migration grants, audit integrity operations, and MySQL transaction/concurrency tests. Confirm a disposable supported MySQL 8.4 LTS patch-level environment, separate migration/runtime accounts, backup/restore demonstration, and deployable trusted active-tenant tokens. Establish the provisional technical permission names as *unassigned* until the owner approves the permission matrix. Entry: explicit owner authorization for the exact Slice 3 implementation scope and protected file changes. Exit: reviewed DDL/test fixtures and recorded decisions. Do not use H2 results as evidence of MySQL isolation, FK, BLOB or concurrency behavior.

### Gate 1 — tenant-safe shared persistence and audit

Proposed modules/packages: `audit` and common persistence/authorization boundaries under `com.saas.employeefinance`. Proposed migration after V1: shared audit table and tenant-inclusive constraints/indexes; retain V1 checksum. Build explicit-context audit writer/reader, bounded resource/correlation queries, operational/security-event distinction, and restricted-grant deployment procedure. A local state-change test fixture may prove atomic rollback without adding a production financial table. Entry: Gate 0 and approved DDL/grants. Exit: two-tenant overlapping-ID read/write denial, denied/missing context, immutable event behavior, audit+state commit/rollback, failed-attempt classification, redaction, pagination and runtime UPDATE/DELETE denial on real MySQL.

### Gate 2 — immutable policy capability

Proposed module/package: `policy`; later ordered Flyway migration for definition, draft, version and activation tables. Draft revision and maker/checker plumbing; canonical versioned JSON, content hash, immutable publication, tenant/effective resolution and historical retrieval. Do not activate business policies until categories/sources/effective rules are approved. Entry: Gate 1 and schema review. Exit: same-maker approval denial, ambiguous-effective-version rejection, published content cannot mutate through API/normal runtime grants, old-version retrieval and hash/snapshot reproducibility, concurrent publication conflict on real MySQL, and policy publication+audit rollback together.

### Gate 3 — shared evidence capability

Proposed module/package: `evidence`; later ordered migration for metadata, separate LONGBLOB content and references. Store/retrieve through an adapter; generated locator, approved validation limits, actual-type check, SHA-256, tenant/owner authorization, audited attachment and access, immutable replacement link. No scanner is represented as active unless provisioned; policy requiring scanning leaves evidence unusable. Entry: Gate 1, approved capacity/size/backup assumptions and evidence access controls. Exit: cross-tenant download denial, hash mismatch quarantine, oversized/invalid-type rejection against approved limits, incomplete-upload rollback, replacement preserves history, multiple attachments, no routine BLOB fetch for metadata lists, and measured MySQL backup/restore.

### Gate 4 — correction/idempotency infrastructure

Proposed common command/idempotency interface plus domain-owned correction link contract; later ordered Flyway migration for idempotency storage. Do not create a generic financial ledger or domain money-flow table in this slice. Entry: Gates 1–3 as applicable, approved transaction and uniqueness details, and owner-approved action authority for any executable financial effect. Exit: duplicate key same-hash returns same committed reference; mismatched-hash conflicts; concurrent duplicates yield one effect; stale optimistic version conflicts; failed pre-commit action leaves no committed effect/audit; lost response after commit replays result; one full reversal uniqueness; no external payment is marked reversed merely because an internal request exists. Real MySQL is mandatory for concurrency evidence.

### Verification and stopping rules

For each authorized gate, review files/migrations before editing, validate Flyway on clean and approved existing-schema fixtures, then verify Java 21 `JAVA_HOME` and `java -version`, use `./mvnw`, run focused tests and one full `./mvnw -B clean test` at task end. Record migration checksums, test totals, failures, MySQL patch and fixture IDs, grant checks, capacity/restore results and remaining risks. Existing security/health and Slice 1 migration regression must remain green. Never weaken tests or automatically advance a gate.

**Blocking business inputs:** D12c preservation/purge/legal hold; D10b accepted evidence and business upload limits; D09/D10e correction/reversal authority and transitions; D02–D07/D17/D18 policy values and authoritative sources; D08/D12b final access, delegation, masking and employee scope. Shared technical scaffolding can be approved separately while user-facing financial effects remain blocked. Production prerequisites also include identity issuance, operational audit monitoring, backup/restore, capacity evidence and finalized data-access controls.

## M1 Slice 3 implementation status — 14 December 2026

The owner authorized the shared-control implementation. Added V2 ordered Flyway migration after the unchanged V1 marker and internal Java application services for audit, policy versioning, evidence, correction linkage and idempotency. Added a technical evidence size setting and deployment guidance. No financial domain tables, business calculations, user-facing financial APIs or ERP integrations were added. Existing security configuration and `ddl-auto: none` remain unchanged.

Java 21.0.13.1 and Maven wrapper 3.9.6 were confirmed. The final full suite passed **39 tests, zero failures/errors/skips** (five new H2-backed shared-control tests plus 34 prior tests). Tests cover attribution/rollback, tenant isolation, maker-checker, immutable publication and effective resolution, duplicate keys, evidence type/size/hash, replacement and detachment, and correction guard behavior. H2 does not establish MySQL DDL, isolation, BLOB, grant or concurrency correctness.

**Acceptance still required before production:** Apply V2 and validate checksums on approved disposable MySQL 8.4 fixtures; verify composite FKs/indexes and runtime grants; exercise concurrent publication/idempotency/reversal requests; verify rollback, cross-tenant reads, BLOB integrity and backup/restore capacity. Docker access is denied in this workspace and no MySQL client/server is available, so those real-MySQL checks were not run. Provision the trusted token issuer and approved permission catalogue; decide legal retention, evidence standards/limits, and domain-specific policies before user-facing financial behavior. M2 is not authorized.

## M1 Slice 3 remediation acceptance status — 14 December 2026

Implemented V3 after unchanged V1/V2; case-sensitive shared identifiers, rebuilt tenant-inclusive FKs, authenticated-principal matching, injected deny-by-default domain authorization, audit request/read tracing, bounded and decoded image evidence with quarantine, and versioned structural policy JSON validation. Updated the disposable Flyway verifier for V1–V3 and runtime read-only audit/published-policy grants. README describes preflight, failure recovery, technical limits and remaining business approvals.

Focused tests cover forged/missing contexts, case-differing tenants, tenant FK rejection on H2, audit fields and ingress identifiers, bounded streams, malformed image content, quarantine, schema rejection and existing rollback/approval/duplicate controls. Shell syntax checks passed; ShellCheck is unavailable. Final Java 21 `./mvnw -B clean test` passed **43 tests, 0 failures, 0 errors, 0 skipped**. **Real MySQL has not been run**: Docker access remains denied and no MySQL client/server is available. Before production, verify V3's MySQL DDL and byte-exact tenant behavior, case-sensitive FK relationships, script fixtures, runtime grants, concurrent publication/idempotency/correction outcomes, BLOB capacity and backup/restore on an approved disposable MySQL 8.4 instance. M1 cannot be closed on H2 alone; M2 remains unauthorized.


## M1 final acceptance gate — 14 December 2026

Acceptance verification was authorized and attempted through source/environment inspection. No approved disposable target is configured: all verifier inputs unset, Oracle mysql/backup tooling absent, and no login-path file. No database or Docker operations were attempted and no infrastructure was provisioned. Java 21 `./mvnw -B clean test` passed **43 tests, 0 failures, 0 errors, 0 skipped** (23.636 seconds). Shell syntax passed. No application, script or migration changes. **M1 remains technically incomplete**; all real-MySQL and backup/restore acceptance remains pending. See `docs/m1-acceptance-report.md` for classifications, script/harness limitations and exact provisioning requirements. Next step is an operator-provided approved MySQL 8.4 environment, then migration, isolated service/concurrency and actual recovery acceptance. No M2 work is authorized by this gate.


## Local Docker M1 acceptance — 14 December 2026

Owner-authorized Compose infrastructure and acceptance implemented under `docker/mysql-acceptance/`. Docker 29.10.1 / Compose v5.8.1; local MySQL 8.4.13, UUID c5c0b6cd-f797-11f1-a785-9e06599c232c, verified TLS and loopback port 13384. V1–V3 migration, repeat/checksum/drift, managed/unmanaged fixtures, partial DDL failure, grant denials, tenant-case behavior, all nine cross-tenant FKs, proxied service rollback/concurrency/evidence integrity, and actual backup/restore/application reads passed. Opt-in MySQL suite: 3 passed; restore suite: 1 passed. Final Java 21 wrapper clean test: 43 passed, zero failures/errors/skips, 01:19 minutes, finished 15:32:16 +03:00. V1–V3 and application code unchanged; no Git operations or M2.

The runtime requires database-scoped LOCK TABLES for existing immutable policy FOR UPDATE reads; UPDATE/DELETE remains denied on immutable records. Local infrastructure and fixtures remain retained. See `docs/m1-acceptance-report.md` for exact evidence, initial fixture failures/remediation, and unresolved capacity/load, populated-V2 preflight, production recovery and business/identity prerequisites. M1 remains open for unverified required operational criteria; local acceptance is not production readiness. Next action is owner review of the report and remaining acceptance limits, not automatic M2 implementation.

## BO-M1-05 Business Owner approvals — 16 December 2026

Efa approved BO-M1-05-01 through BO-M1-05-05. See the [formal approval record](planning-decision-log.md#bo-m1-05-business-owner-approvals--16-december-2026) and the [focused implementation plan](m1-bo-05-implementation-authorization-plan.md). Implementation is NOT AUTHORIZED. The next gate is independent architecture review by ChatGPT, followed by a separate implementation authorization decision. M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. M2 NOT AUTHORIZED. Use the focused plan for the proposed actor scope. Historical milestone entries remain as recorded.
