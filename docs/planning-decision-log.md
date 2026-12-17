# Planning and Decision Log

> **Current interpretation.** The [17 December reconciliation](#governance-and-identity-reconciliation--17-december-2026) governs the historic authority fields in this log and records the later conditional BO-M1-05 authorization and its stop outcome. Earlier approvals retain their recorded scope.

## Approved initialization decisions

The owner authorized the project skeleton, Java 21, Spring Boot 3.3.5, Maven wrapper 3.9.6, MySQL database `employee_finance_service`, port 9195, Hibernate `ddl-auto: none`, AMQP dependency with connection placeholders, health-only public access, and no business functionality or external integrations. The root `AGENTS.md` and existing services remain untouched. No Git operations are authorized.

## Deferred decisions

Business rules and approval workflows; database migration strategy; identity provider and tenant claims; permissions; financial transaction and concurrency design; RabbitMQ contracts; Docker and CI deployment.

## Validation log

Java 21.0.13.1 and Maven wrapper 3.9.6 verified. The first test run compiled but all 3 tests hit a Mockito inline-agent attachment error in this environment before assertions. The test-only Mockito subclass mock maker resolved the tooling issue without changing assertions. The final `./mvnw -B clean test` passed: 3 tests, 0 failures, 0 errors, 0 skipped. Test-profile startup used H2 and no broker or ERP service; health/security and empty-schema checks passed. Normal-profile MySQL startup was not tested because provisioned database access was not supplied. No Git operations were performed.

## Human actions

Approve each later milestone separately. A separately provisioned MySQL database and restricted credentials are required for normal-profile startup.

## BRS drafting authorization and source record — 11 December 2026

The owner approved documentation-only drafting of a comprehensive seven-domain BRS. Authorized files were `docs/business-requirements.md`, this log, and `docs/implementation-plan.md`. The draft does not approve any detailed financial or operational rule. Requirement status `S` means supported by a source but unapproved; `P` means proposed. No detailed requirement is marked confirmed.

Sources inspected: root and service `AGENTS.md`; existing Employee Finance documentation; `/home/server/fms-saas/Recommended Finance Microservices for SaaS ERP (1).pdf` (architecture reference, especially section 7); Budget Management's `.github/copilot-instructions.md`, `.github/COPILOT_IMPLEMENTATION_PLAN.md`, `BudgetAvailabilityController`, `BudgetAvailabilityCheckRequest`, `BudgetAvailabilityCheckResponse`, `EmployeeFinanceEventListener`, and `CommitmentSourceEvent`. Budget's endpoint and listener are Budget-side technical facts only. No Employee Finance event or API contract was approved from them.

Open decisions D01–D15 are registered in the BRS. D01–D13 block approval of affected detailed requirements, D14 may remain open for a standalone BRS draft but blocks affected live workflows, and D15 may remain deferred only with explicit owner acceptance. Priority owners and stakeholder names remain TBD. Statutory calculations require authoritative current policy/legal sources; none were supplied. No business implementation, test, schema, migration, configuration, or Git operation was performed in this drafting task.


## Owner-review revision — 11 December 2026

Retained all 41 requirement IDs; added or removed none. Reviewed every source/status and acceptance cell. The earlier S/P classification is superseded: all detailed requirements are Pending owner approval, while PDF references identify broad capability support only. Fields, controls and calculations remain proposals. Corrected the advance request rationale and allowance payment-route wording.

Split D07, D10, D11 and D12 into 18 independently answerable child decisions, retaining parents as historical grouping links. Added D16 (standalone employee master), D17 (allowance/payroll linkage), and D18 (advance/payroll recovery linkage). D11c, D11d, D10b and D11a cover standalone configuration/periods, budget enforcement, payment confirmation and accounting records. Child rows map back to affected requirements; all are unresolved.

Formalized proposed lifecycle terms and cross-domain relationships without approving policy. All acceptance outlines now explicitly identify missing specifications or worked examples and are marked not executable yet. Owner review and policy decisions remain required. Documentation validation checks requirement-ID retention, table completeness, approval labels and decision-link resolution. No application tests or implementation changes were needed; no Git operations occurred.


## Final narrowly scoped BRS quality correction

Replaced mismatched acceptance evidence for EF-ADV-001, EF-CLM-001, EF-ALL-005, EF-PAY-007 and EF-PER-006 with request capture, claim evidence, adjustment examples, payroll report fixtures and per diem history/report evidence respectively. Criteria remain pending policy and worked-example approval.

D12c owns general retention, deletion and audit preservation, including report/notification records; D13 owns reporting and notification requirements and applies the approved retention policy. D11d explicitly asks whether advances, per diem, claims and allowances are budget-controlled at all before deciding stages and standalone enforcement. Its candidate mapping is not an approved budget requirement.

Added clear child-decision links alongside existing requirement parent references, preserving ambiguous ownership for owner clarification. All 41 requirement IDs, 18 child decisions and D16–D18 remain unchanged in identity and unresolved status. The implementation plan still requires explicit BRS approval before technical design or domain implementation. Only BRS and this log were edited; no code, tests or Git operations occurred.


Final consistency follow-up: EF-CLM-006 now requires owner-approved report fields, filters and access rules, representative approved/rejected/outstanding claims, expected report rows and totals, reconciliation to claim lines and decisions, cross-tenant denial cases, and D12c-governed retention. It remains NOT EXECUTABLE YET pending approved specifications and examples.

D11d now includes EF-ALL-005 and asks whether budget control applies to overpayment, underpayment and retroactive allowance adjustments, separately assessing increased and reduced financial exposure and, if applicable, the stage and amount checked. No enforcement or bypass is presumed. All requirements and decisions remain unresolved; the implementation plan is unchanged.


## Business-owner decision baseline — 11 December 2026

Authority: Employee Finance Project Business Owner, supplied “Employee Finance — Business-Owner Decision Record”, dated 11 December 2026. This entry supersedes earlier blanket unresolved-status descriptions only to the extent expressly approved in that record; earlier review entries remain history.

Recorded approved product ownership, financial control principles and functional direction in all D01–D18 and 18 child rows. Distinguish tenant-configurable policy capability from unapproved values, authority-blocked statutory/legal rules, and deferred I01–I07 integrations. No external stakeholder approval is claimed.

D16 approves a minimal standalone tenant employee registry, with HRMS authoritative once integrated; fields, matching, permissions and synchronization remain pending. D11c permits minimal local fiscal configuration without competing COA. D10b permits authorized recording of evidence of externally executed payments. D11d prohibits silent bypass of required unavailable checks but leaves applicability/stage/amount to tenant policy, including allowance adjustments. Employee Finance obligations/source records remain distinct from Budget commitments, GL postings and Cash & Banking execution.

All 41 requirement IDs and seven domains are retained. Statuses now recognize related approved intent/controls while retaining pending detailed policy and acceptance evidence; no row is implementation-ready. Travel authorization, linked travel advances, claim obligations and single-route allowances were aligned to the record. Pending statutory calculations, rates, thresholds, accounting mappings, precision/rounding, retention periods and worked examples were not invented.

Technical design and implementation remain separate explicit approval gates. Only the BRS and this log are authorized changes; the implementation plan is unchanged.

Validation: all 41 original IDs across seven domains retained; D01–D18 and all 18 child decisions preserved with valid references; every requirement retains pending acceptance evidence. I01–I07 remain deferred. Existing service files outside the authorized BRS/log were verified unchanged by content hashes, including the implementation plan. No Git operations or implementation work occurred.

## Business Owner approval of conceptual technical architecture — 11 December 2026

The Employee Finance Project Business Owner formally approved the conceptual technical architecture based on the final technical architecture refinement report. This approval covers the boundaries below. The detailed business decisions and technical designs listed as open still require approval.

### Approved architectural boundaries

1. **Payment ownership.** Reimbursements owns obligations arising from approved eligible claims, payment allocations, and outstanding balances. Claims owns its claim and approval records and retains references to the resulting obligations and visibility into their status. Shared evidence storage protects evidence and supports authorized retrieval. Financial decisions and balances remain with the owning domain. The standalone authority to record evidence of externally executed payments under D10b remains in effect. Cash & Banking owns external execution and scheduling, and General Ledger owns formal journals and posting (D10a–D10e, D11a–D11b).
2. **Claims and Per Diem.** Use read-only application interfaces to exchange information. Each domain owns and modifies its own records. Decisions retain references or snapshots of the source information used (D07c–D07d, D09).
3. **Payroll and Advances.** Advances owns advance balances and authorized recovery instructions. Payroll owns payroll deductions and reports the actual applied outcome. Advances records confirmed recovery against its balance. Shortfalls remain outstanding under the approved recovery controls (D03, D05–D06, D09, D18).
4. **Internal architecture.** The seven domain modules operate within one independently deployable Spring Boot service. Synchronous application interfaces are the default for internal interactions. A reviewed shared database transaction may support atomic operations, with each module writing its own records through its application interface.
5. **External boundaries.** Integration with HRMS, Finance Administration, Budget Management, General Ledger, Cash & Banking, Audit & Compliance, and Notification infrastructure remains deferred (I01–I07). Ordinary internal module communication uses application interfaces and has no RabbitMQ dependency.
6. **Tenant isolation.** Tenant-scoped data in a shared database is the preferred initial direction, subject to separate security design approval (D12a–D12b).
7. **Policy versioning.** Use immutable policy versions and preserve historical inputs, outputs, and decision provenance. Detailed policy and effective-date rules remain governed by the BRS.

### Open decisions and authorization

- **D07c–D07d:** Claims and per diem overlap rules and travel settlement policy.
- **D10b–D10e:** Payment confirmation authority, evidence standards, allocation, partial payment, cancellation, reversal, and recovery policies.
- **D05–D06 and D18:** Advance recovery, payroll deductions, shortfalls, and write-off policies.
- **D09:** Detailed lifecycle transitions and correction permissions.
- **D12a–D12b:** Trusted tenant identity, authentication, roles, permissions, and authorization design.
- **Database design:** Exact transaction boundaries, concurrency controls, isolation levels, locking, and idempotency mechanisms.
- **D15 and I01–I07:** Future integration contracts and messaging behavior.

Implementation is not authorized. Implementation planning and development require separate, explicit Business Owner authorization. This entry records conceptual architecture approval only. Existing BRS decisions and approval requirements continue to apply.

## Business Owner approval of M0 foundation design — 11 December 2026

The Business Owner approved the following conceptual foundation directions. This decision covers design only. M1 implementation requires separate, explicit Business Owner authorization.

### Approved design directions

1. **Tenant isolation.** Use a shared MySQL database. Scope records, relationships, queries, and business operations to the tenant. Derive tenant identity from trusted authentication context, pass that context explicitly, and fail closed when it is absent or invalid.
2. **Module ownership.** The seven domain modules under `com.saas.employeefinance` own their entities and repositories. Other modules access them through application-level interfaces. Direct cross-domain repository writes are prohibited.
3. **Internal communication.** Use synchronous application interfaces for ordinary calls within the service. These calls require no RabbitMQ broker.
4. **Audit and approvals.** Each domain owns its decision history, identifies the actor responsible for each action, enforces maker-checker separation, and links corrections or reversals to the original decision.
5. **Policy versioning.** Keep policy definitions immutable and versioned. Each financial decision preserves the policy version and historical inputs and outputs used.
6. **Evidence.** A shared technical capability stores evidence. The owning domain retains authority over financial decisions and confirmation. MySQL is the preferred standalone storage option, subject to capacity, backup, and recovery design.
7. **Migrations.** Flyway with ordered, versioned MySQL migrations is the preferred approach. Hibernate schema generation stays disabled (`ddl-auto: none`).
8. **Transactions.** Internal calls and database transactions must preserve domain ownership. Specific transaction boundaries and concurrency mechanisms require separate approval.

### Unresolved decisions

- **Identity and access (D08, D12a–D12b).** Identity provider, JWT claims, tenant claim mapping, authentication adapter, roles, permissions, employee access scope, masking, and delegation matrix.
- **Schema and deployment.** Exact foundation schema, SQL constraints, migration contents, target MySQL version, deployment credentials, and backup and recovery procedures.
- **Evidence and audit (D09, D10b, D12c).** Evidence size limits, storage capacity, retention and recovery requirements, exact audit fields, and permitted correction actions.
- **Transaction design.** Exact transaction boundaries, isolation levels, locking, retry behavior, and idempotency mechanisms.
- **Business rules and integrations.** Detailed financial policies and acceptance examples under the BRS, and future ERP API and event contracts (D15, I01–I07).

## Slice 2 active-tenant implementation — 14 December 2026

The Business Owner authorized implementation and selected Option 1, an active-tenant token. Trusted external issuance must verify membership and scope permissions before signing tenant_id and efs_roles. EFS validates the token and consumes these claims. Standard resource_access or realm roles grant no tenant authority.

Implemented configurable issuer/JWKS/audience and recognized-role allowlist with a default-false active-tenant issuer trust setting. Engineering choices are RS256 only, HTTPS endpoints, three-second JWKS timeouts, zero timestamp skew and opaque ASCII tenant identifiers of 1–128 characters. Immutable context is passed explicitly. All existing unspecified paths remain denied pending domain permission approval, and public health remains available without authentication. Offline validation can use cached keys, so the trust setting is an integration deployment assertion rather than a live membership check.

Initial targeted checks identified test compilation and fixture/transport setup errors, which were corrected without weakening assertions. Final verification with Java 21.0.13.1 and Maven wrapper 3.9.6 ran ./mvnw -B clean test successfully: 30 tests, 0 failures, 0 errors, 0 skipped. Coverage includes actual signatures, issuer/audience/time validation, missing/malformed claims, unscoped roles, tenant overrides, consecutive tenants, explicit context, request cleanup and existing security/standalone startup.

Required owner/deployment actions are provision the trusted issuance integration, finalize the provisional IAM role catalogue and configure the documented environment values. Financial permission rules, database tenant enforcement, domain schemas, and future audit/approval/policy/evidence capabilities remain deferred. Flyway 13.14.0 and Connector/J 26.10.0 remain pinned. No Git operations or financial migrations occurred.

## Slice 2 ERP Keycloak configuration continuation — 14 December 2026

Under the Business Owner's explicit continuation authorization, implemented the five requested KEYCLOAK environment settings and saas-erp realm reference default. Issuer and JWKS can be supplied explicitly or derived from a configured HTTPS server/issuer. Legacy EFS endpoint/audience aliases remain supported. Existing saas-client naming is reference information, not the approved EFS audience or proof of tenant authorization. No confidential client secret or cluster address was copied.

The existing active-tenant claim validation and fail-closed trust gate remain in force. Budget Management's bearer forwarding convention was inspected, but no gateway implementation was available to verify. External trusted membership validation and tenant-scoped token issuance must be provisioned separately; no such component, membership or production role assignment was fabricated. The IAM catalogue and domain permission matrix remain unresolved.

Final Java 21 verification: ./mvnw -B clean test passed 34 tests, zero failures, errors or skipped tests. A constructor-binding defect found in the first regression run was fixed before this successful full run. Four added configuration tests cover derivation, precedence, invalid configuration and explicit trust. Live identity infrastructure and MySQL were not tested. Flyway, Hibernate schema settings and financial schema were unchanged; no Git operations occurred. This completion does not authorize another slice.

## M1 Slice 3 revised financial-control technical design — 14 December 2026

**Status: proposed engineering design, not Business Owner approval or implementation authorization.** The M0 domain ownership decisions, Slice 1 Flyway deployment model, and Slice 2 active-tenant security contract remain authoritative. No financial policy, legal retention rule, permission assignment, or domain state machine is decided here.

### Verified baseline and references

The POM specifies Java 21, Spring Boot 3.3.5, Flyway Maven plugin/MySQL module 13.14.0, and Connector/J 26.10.0. Flyway V1 is comment-only; there are no financial/control tables. Hibernate uses `ddl-auto: none`. `TenantSecurityContext` carries validated tenant, actor, issuer and roles; unspecified routes currently deny access. Budget Management's tenant-scoped approval history is a useful pattern. Audit Compliance's audit model and retention period are reference code, not EFS policy. The seven EFS financial domains retain ownership of their records and effects.

### Selected engineering defaults for review

1. **Boundaries.** Add internal audit, policy and evidence capabilities under `com.saas.employeefinance`. Domains determine business outcomes and own correction/reversal effects. Application interfaces accept explicit `TenantSecurityContext`: `AuditWriter.recordOutcome`, `AuditReader.findHistory`, `PolicyService.createDraft/submit/approve/publish/resolveEffective`, and `EvidenceService.upload/attach/retrieve/detach`. Domain references/snapshots preserve provenance. No direct cross-domain repository write, RabbitMQ requirement or external ERP dependency.
2. **Audit contract.** A committed business event has event ID, tenant ID, actor ID, UTC time, action code, domain/resource type and ID, outcome, correlation ID, and sanitized summary or version reference; request ID is present where available. Tenant/actor come only from the validated security context, never request fields. Ingress creates or validates bounded correlation and request IDs; services pass them explicitly. Domain code defines the action and outcome; the audit module persists it in the *same local MySQL transaction* as a successful state change. Audit insertion failure rolls back both. Rejected, denied and rolled-back attempts use a separate sanitized operational/security event channel and never claim a committed financial outcome. No secrets, tokens or unnecessary personal data. Read with tenant/resource/time or tenant/correlation/time filters and bounded pagination; audit reads and exports require distinct authorization and are logged.
3. **Audit integrity.** No application update/delete API; grant the runtime account INSERT and narrowly scoped SELECT on audit history, no UPDATE/DELETE. Restrict DBA access, monitor grants, protect backups and reconcile event counts. A normal MySQL table is not tamper-proof or legally certified. Defer a hash chain initially: without independently protected anchors it does not stop a privileged database actor, and serialized per-tenant writes add contention. Reassess externally anchored digests when integrity, archive and operations requirements are approved.
4. **Policy lifecycle.** A tenant/category definition has versioned drafts. Draft edits retain revision history; submission freezes the reviewed candidate. Authorized approval by an actor other than the maker precedes publication. Publication inserts an immutable version with schema version, canonical UTF-8 JSON, SHA-256 digest, source/provenance, effective interval, and maker/reviewer/approver attribution. Activation metadata is separate from published content; supersession inserts a new activation/version record. Reject zero or overlapping applicable versions during resolution. Resolve by tenant, category and effective instant. Decisions retain version ID, digest, decision time and historical input/output snapshot. Canonicalization fixes object-key order, numeric/string representation and schema version; validate before publication and retain old schema decoders. Financial policy categories, values and legal sources remain business-owned.
5. **Evidence.** Select MySQL `LONGBLOB` for initial standalone storage in a separate content table, subject to measured capacity, backup/restore and approved size limits. The shared service hides storage location from domains. Upload requires authenticated tenant context, approved size/type checks based on actual content, generated opaque storage ID and SHA-256; do not trust filename or Content-Type. Retrieval rechecks tenant, permission, owning-record access and integrity. Scanner/quarantine is an optional future integration: if scanning is mandatory and unavailable, evidence stays unusable; never mark it scanned. Attach/detach changes associations and is audited, without erasing historical bytes. Replacement creates a new evidence ID linked to the old. Failed uploads roll back metadata/content; inconsistent records become unavailable for controlled reconciliation. Later private object storage changes only the storage adapter/locator after checksum-based migration and reconciliation.
6. **Corrections/reversals.** Each domain stores original action/record ID, correcting action ID, original-value snapshot, actor, reason, authorization/approver, time and policy-version reference. Draft revisions precede approval; post-approval actions append linked effects and preserve the original. Compare stable maker/checker actor IDs even where roles overlap. One effective full reversal per original effect is a technical uniqueness default; partial or repeated corrections await domain policy. A confirmed external payment remains confirmed until an authorized external reversal/recovery is evidenced; EFS can record a pending linked request but cannot claim to undo cash execution. No generic ledger or write-off behavior.
7. **Transactions and retries.** Use one Spring/MySQL transaction for local domain state plus audit event and for policy publication plus audit event. Evidence metadata/content/reference changes share a transaction while stored in MySQL. For duplicate-sensitive commands, persist an idempotency row keyed by tenant, operation type and client key with canonical request hash and result reference. Same key/hash replays committed result; mismatched hash conflicts. Unique insertion serializes competing requests. Pre-commit failure rolls back state, audit and key reservation; a lost response after commit is recovered by reading the result. Domain uniqueness constraints remain necessary. Mutable drafts/current pointers use numeric optimistic versions; conflict returns a stale-state error and requires fresh review, with no silent financial retry. Keep configured MySQL isolation until measured evidence warrants change; no distributed transaction. Test deadlock/race behavior on real MySQL before coding financial operations.
8. **Security.** Derive context once from `TenantSecurityContext.from(authentication)`, pass explicitly and fail closed if absent. All repositories constrain tenant; local relationships use tenant-inclusive keys/FKs. Body/header tenant IDs cannot override context. Cross-domain references are checked through read-only application interfaces and preserve source snapshots; generic references cannot have a database FK to every domain table. Action, resource/employee scope and approval authority are checked independently against a future permission catalogue; unknown permissions deny. Audit read, evidence access, policy publication and maker-checker decisions get separate permissions. No final role matrix is invented.

### Proposed MySQL tables and access paths (no DDL authorized)

All use InnoDB, UTC timestamps and the existing opaque tenant-ID contract; exact column lengths/types require migration review. `audit_event`: composite PK `(tenant_id,event_id)`; actor/action/outcome/resource/time/correlation/request/sanitized summary; indexes `(tenant_id,resource_type,resource_id,occurred_at,event_id)`, `(tenant_id,correlation_id,occurred_at)`, `(tenant_id,occurred_at,event_id)`. `policy_definition`: composite PK and unique `(tenant_id,category,policy_key)`. `policy_draft`: composite PK, tenant-inclusive definition FK, revision/maker/review fields. `policy_version`: composite PK, definition FK, unique `(tenant_id,definition_id,version_number)`, canonical content/schema version/hash/source/attribution/effective interval; insert-only after publication. `policy_activation`: composite PK, version FK, effective interval/supersession link, tenant/category/effective lookup index. `evidence_metadata`: composite PK, type/classification/size/hash/status/storage locator/replaces ID/uploader/times, tenant-inclusive self-FK, status/time index. `evidence_content`: composite PK and metadata FK, `LONGBLOB`, excluded from routine metadata reads. `evidence_reference`: composite PK, evidence FK, unique `(tenant_id,evidence_id,domain_type,domain_record_id,reference_kind)`, resource lookup index; generic domain link is application-validated. `idempotency_record`: unique `(tenant_id,operation_type,client_key)`, request hash, result reference/status/times, no request body. Domain financial/correction tables belong to later domain designs.

### Decisions genuinely requiring Business Owner or legal authority

- D12c: legal/tenant retention, deletion, archival, hold and release authority. Append/retrieve infrastructure can proceed; purge and production retention cannot.
- D10b: accepted evidence categories, financial evidence standards and business upload limits. Storage/hash infrastructure can proceed; evidence-based financial confirmation cannot.
- D09/D10e: authorized correction/reversal actors, permitted transitions and effects. Linked history infrastructure can proceed; financial effects cannot.
- D02–D07/D17/D18: tenant policy categories/values, effective-date business rules and authoritative statutory sources. Version infrastructure can proceed; policy-driven calculations cannot.
- D08/D12b: final permission, delegation, employee scope, masking and export matrix. Deny-by-default hooks can proceed; user-facing financial actions cannot.

Industry references inform patterns, not EFS obligations: [SAP document approval](https://help.sap.com/docs/SAP_S4HANA_CLOUD/cdccca8e03d74101a0135863bc522b49/ba9466237ae346f1b4cbb875f00cb910.html), [Oracle audit configuration](https://docs.oracle.com/en/cloud/saas/applications-common/26d/facia/audit-configuration-for-business-object-attributes.html), [Microsoft Finance security/database logging](https://learn.microsoft.com/dynamics365/guidance/implementation-guide/security-strategy-product-oa), [OWASP logging](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html), [OWASP file upload](https://cheatsheetseries.owasp.org/cheatsheets/File_Upload_Cheat_Sheet.html), and [MySQL BLOB](https://dev.mysql.com/doc/refman/8.4/en/blob.html).

## M1 Slice 3 implementation record — 14 December 2026

The Business Owner explicitly authorized implementation of the shared financial-control foundation. V2 adds tenant-scoped shared audit, policy, evidence, idempotency and correction-link tables; V1 is unchanged. Java services use the validated immutable Slice 2 context and provisional control authorities, with no financial domain records or external integrations. Published policy versions are insert-only through application operations. Evidence bytes live in a separate MySQL LONGBLOB table; replacements and detached references retain history. Correction links require a domain verification callback and do not apply financial effects. Local audit writes require an existing transaction; policy/evidence/correction operations join local transactions. Duplicate-sensitive commands use a tenant/operation/key uniqueness record, and policy publication locks its definition before checking interval overlap. No isolation-level override or distributed transaction was introduced.

The final Java 21 `./mvnw -B clean test` result and real MySQL verification status are recorded in the implementation plan and progress file. The code uses only provisional technical permission identifiers; no tenant role assignment or final IAM matrix is approved. Evidence remains explicitly unscanned. Legal retention, financial evidence standards/limits, domain correction authority, tenant policy values and statutory sources remain unresolved. Runtime database grants, actual MySQL concurrency behavior, BLOB capacity and backup/restore require deployment acceptance. This entry records implementation facts, not completion of these external prerequisites or authorization for M2.

## M1 Slice 3 independent-review remediation — 14 December 2026

The Business Owner explicitly authorized this remediation within Slice 3. V1 and V2 remain unchanged. New ordered V3 proposes case-sensitive `utf8mb4_bin` comparison across all shared-control tables and rebuilds their tenant-inclusive foreign keys without normalizing identifiers. Existing V2 data requires a preflight for byte-different parent/child identifiers that matched only under an old insensitive collation, a recoverable backup, and reviewed recovery authority. The implementation is not claimed MySQL-verified.

Shared control services now require the passed context to be the same authenticated Slice 2 principal; injected domain-access and original-action checks default to deny. Audit history returns safe stored fields and records reads; ingress generates a request ID and validates a bounded correlation hint. Failed HTTP responses and evidence integrity failures use sanitized operational logs rather than committed-success business audit records. Evidence offers bounded streaming, decodable PNG/JPEG validation, a technical dimension ceiling, and persistent quarantine on missing or corrupt BLOB content. Policy schema version 1 validates the structural JSON envelope before review and publication; no financial policy content is supplied. The Flyway verifier now expects V1–V3, checks shared tenant collations and disposable runtime grants, and retains existing target safeguards.

Remaining Business Owner decisions (D08/D09/D10b/D10e/D12b/D12c and domain policies), live trusted identity issuance, real MySQL 8.4 migration/concurrency/grant tests, and backup/restore acceptance remain prerequisites. This remediation does not authorize M2 or settle financial policy.


## M1 final acceptance gate — 14 December 2026

Acceptance verification was authorized and attempted through source/environment inspection. No approved disposable target is configured: all verifier inputs unset, Oracle mysql/backup tooling absent, and no login-path file. No database or Docker operations were attempted and no infrastructure was provisioned. Java 21 `./mvnw -B clean test` passed **43 tests, 0 failures, 0 errors, 0 skipped** (23.636 seconds). Shell syntax passed. No application, script or migration changes. **M1 remains technically incomplete**; all real-MySQL and backup/restore acceptance remains pending. See `docs/m1-acceptance-report.md` for classifications, script/harness limitations and exact provisioning requirements. Next step is an operator-provided approved MySQL 8.4 environment, then migration, isolated service/concurrency and actual recovery acceptance. No M2 work is authorized by this gate.


## Local Docker M1 acceptance — 14 December 2026

Owner-authorized Compose infrastructure and acceptance implemented under `docker/mysql-acceptance/`. Docker 29.10.1 / Compose v5.8.1; local MySQL 8.4.13, UUID c5c0b6cd-f797-11f1-a785-9e06599c232c, verified TLS and loopback port 13384. V1–V3 migration, repeat/checksum/drift, managed/unmanaged fixtures, partial DDL failure, grant denials, tenant-case behavior, all nine cross-tenant FKs, proxied service rollback/concurrency/evidence integrity, and actual backup/restore/application reads passed. Opt-in MySQL suite: 3 passed; restore suite: 1 passed. Final Java 21 wrapper clean test: 43 passed, zero failures/errors/skips, 01:19 minutes, finished 15:32:16 +03:00. V1–V3 and application code unchanged; no Git operations or M2.

The runtime requires database-scoped LOCK TABLES for existing immutable policy FOR UPDATE reads; UPDATE/DELETE remains denied on immutable records. Local infrastructure and fixtures remain retained. See `docs/m1-acceptance-report.md` for exact evidence, initial fixture failures/remediation, and unresolved capacity/load, populated-V2 preflight, production recovery and business/identity prerequisites. M1 remains open for unverified required operational criteria; local acceptance is not production readiness. Next action is owner review of the report and remaining acceptance limits, not automatic M2 implementation.


## Business Owner D-A audit query/export scope decision — 14 December 2026

**Interpretation from 17 December.** The dated scope or policy approval remains in force. The authority and ratification fields below are preserved as historical and non-operative. See the [controlling reconciliation](#governance-and-identity-reconciliation--17-december-2026) and the [current evidence cross-reference](m1-acceptance-scope-decision-matrix.md#current-use-of-historical-approval-fields--17-december-2026).

Authority: explicit Business Owner decision supplied in the current conversation. Individual reviewer name not provided. **Business Owner decision: APPROVED.**

The Business Owner approves the proposed D-A business scope:

- Bounded, tenant-scoped, role-authorized, read-only audit history retrieval is mandatory for M1.
- Successful audit-history reads must themselves be recorded as audit events.
- Advanced filtering, pagination, and audit export are deferred and are not required for M1 closure.
- Deferral must not weaken tenant isolation, authorization, audit immutability, or access traceability.
- This is Business Owner approval only. Technical Authority and Security Authority approval remain required.

**Technical Authority approval: PENDING. Security Authority approval: PENDING. Overall ratification: PENDING.** This records business scope for D-A/M1-10–12 only; it does not approve technical acceptance details or establish new implementation/test results. Deferred capabilities are not completed capabilities. No approval of D-B, D-C, D-D, D-E, D-F or other acceptance criteria is inferred. T1 remains Approval required and open; M1 remains open; M2 remains unauthorized. No application, test, migration, configuration, infrastructure or database state changed in this documentation update.


## Business Owner D-B live trusted tenant-membership issuance and gateway verification — 14 December 2026

**Interpretation from 17 December.** The dated scope or policy approval remains in force. The authority and ratification fields below are preserved as historical and non-operative. See the [controlling reconciliation](#governance-and-identity-reconciliation--17-december-2026) and the [current evidence cross-reference](m1-acceptance-scope-decision-matrix.md#current-use-of-historical-approval-fields--17-december-2026).

**Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved D-B scope is:

**Mandatory M1 requirements**

- EFS independently validates JWT signature, issuer, audience, expiration and required claims.
- EFS requires valid actor identity and tenant context.
- Missing, invalid or untrusted tenant context must fail closed.
- EFS must not treat arbitrary tenant claims or ordinary Keycloak client roles as proof of tenant membership.
- EFS must not grant authority from unscoped roles.

**Production prerequisites**

- Verify the actual trusted identity issuer and its tenant-membership authorization process.
- Verify tenant-role issuance and signing-key trust/lifecycle.
- Verify API gateway forwarding of the authenticated identity and tenant context.
- Perform integration and negative tests against the real configured identity chain before enabling protected production access.

**Explicit limitation**

- This decision does not claim that a live issuer, tenant-membership integration or gateway forwarding has been implemented or verified.
- No external identity integration may be fabricated or simulated to satisfy acceptance.

**Technical Authority: PENDING. Security Authority: PENDING. Overall ratification: PENDING.** This is Business Owner approval of D-B only. It does not approve technical/security acceptance criteria or establish new implementation/test results. D-A is unchanged; no approval of D-C, D-D, D-E, D-F or any other decision is inferred. T1 remains open and Approval required; M1 remains open; M2 remains unauthorized. No technical or environment state changed in this documentation update.


## Business Owner D-C capacity measurement and recovery expectations — 14 December 2026

**Interpretation from 17 December.** The dated scope or policy approval remains in force. The authority and ratification fields below are preserved as historical and non-operative. See the [controlling reconciliation](#governance-and-identity-reconciliation--17-december-2026) and the [current evidence cross-reference](m1-acceptance-scope-decision-matrix.md#current-use-of-historical-approval-fields--17-december-2026).

**Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved scope is:

### Mandatory M1 functional recovery

- Demonstrate functional database backup and restore.
- Verify that the restored database supports successful application reads.
- Preserve the existing acceptance evidence and distinguish a successful functional restore from a complete disaster-recovery capability.
- Do not claim off-host disaster recovery unless it has actually been tested.

### M1 capacity acceptance baseline

- Establish and document a measured capacity baseline using an explicitly described test workload.
- Record workload characteristics, test environment, measurement method, observed results, limitations and evidence.
- Do not invent performance targets, production capacity thresholds or workload assumptions.
- Where measurements are unavailable, explicitly record the gap rather than claiming acceptance.

### Production prerequisites

Before production deployment, require approved:

- Expected workload and growth assumptions.
- Capacity and performance thresholds.
- Recovery Point Objective (RPO).
- Recovery Time Objective (RTO).
- Backup retention requirements.
- Disaster-recovery arrangements and responsibilities.

These values must come from authorized business and infrastructure decisions, not assumptions.

**Technical Authority: PENDING. Security Authority: PENDING. Overall ratification: PENDING.** Existing acceptance evidence supports local functional backup/restore and restored application reads, within the recorded fixture limitations. It does not establish off-host disaster recovery or a measured capacity baseline. Capacity measurements remain missing/incomplete; no new backup, restore or capacity test was performed for this update. D-A, D-B and every other decision are preserved. T1 remains open and Approval required; M1 remains open; M2 remains unauthorized. No technical or environment state changed.


## Business Owner D-D populated V2-to-V3 upgrade applicability — 14 December 2026

**Interpretation from 17 December.** The dated scope or policy approval remains in force. The authority and ratification fields below are preserved as historical and non-operative. See the [controlling reconciliation](#governance-and-identity-reconciliation--17-december-2026) and the [current evidence cross-reference](m1-acceptance-scope-decision-matrix.md#current-use-of-historical-approval-fields--17-december-2026).

**Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved scope is:

### Conditional acceptance requirement

- If existing populated V2 installations are within the supported EFS deployment scope, populated V2-to-V3 upgrade testing is mandatory before accepting that upgrade path.
- Testing must verify preservation of existing tenant data, shared control records, relationships, constraints, and application-readable state.
- Include failure and recovery behavior, particularly around the V3 case-sensitive identifier and foreign-key changes.
- A successful clean V1-to-V3 migration does not establish that a populated V2-to-V3 upgrade is safe.

### Exclusion for fresh deployments

If EFS is confirmed to be a fresh deployment with no existing populated V2 installations in scope:

- Classify populated V2-to-V3 upgrade testing as conditional and not applicable to that deployment.
- Require an authoritative deployment inventory and explicit Infrastructure Authority confirmation.
- Record the evidence and rationale for exclusion.
- Do not claim populated-upgrade compatibility without testing.

### Unresolved applicability

Until the deployment inventory and Infrastructure Authority confirmation exist, retain applicability as **UNRESOLVED**. Do not silently classify the test as passed, unnecessary, or excluded.

**Technical Authority: PENDING. Security Authority: PENDING. Infrastructure Authority applicability confirmation: PENDING. Overall ratification: PENDING.**

**Current applicability: UNRESOLVED.** No deployment inventory or Infrastructure Authority confirmation is supplied by this decision. No populated-upgrade test, compatibility claim, exclusion or acceptance pass is established. D-A, D-B, D-C and all other decisions are preserved. T1 remains open and Approval required; M1 remains open; M2 remains unauthorized. This update changes documentation only; no technical or environment state changed.


## Business Owner D-E runtime database LOCK TABLES privilege — 14 December 2026

**Interpretation from 17 December.** The dated scope or policy approval remains in force. The authority and ratification fields below are preserved as historical and non-operative. See the [controlling reconciliation](#governance-and-identity-reconciliation--17-december-2026) and the [current evidence cross-reference](m1-acceptance-scope-decision-matrix.md#current-use-of-historical-approval-fields--17-december-2026).

**Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved scope is:

### Least-privilege requirement

- The EFS runtime database account must operate with the minimum privileges required for normal application execution.
- Do not grant `LOCK TABLES` to the runtime account merely to simplify migrations, testing, deployment, or administration.
- Migration and runtime database accounts must remain separate.
- Migration privileges must not leak into the runtime account.

### Technical verification

Require Technical Authority to establish:

- Whether application runtime code actually requires `LOCK TABLES`.
- Whether any current transaction, concurrency-control, audit, policy, evidence, or idempotency operation depends on it.
- Whether the existing application and acceptance tests pass using the documented restricted runtime grants.
- Whether the Flyway migration process operates independently using its dedicated migration account.
- Whether any test or operational script accidentally relies on privileges unavailable to the runtime account.

Use actual code, SQL behavior, MySQL privilege checks, and acceptance evidence. Do not infer privilege requirements from assumptions.

### Decision rule

- If no legitimate runtime requirement exists, retain the privilege restriction and explicitly document that `LOCK TABLES` is not required.
- If a legitimate requirement is discovered, document the exact operation, technical justification, security implications, and narrower alternatives.
- Any proposed privilege expansion requires explicit Technical Authority and Security Authority review.
- Do not weaken tenant isolation, transaction integrity, audit controls, or concurrency protections to avoid a privilege requirement.

**Technical Authority: PENDING. Security Authority: PENDING. Overall ratification: PENDING.**

The actual runtime privilege requirement remains **UNRESOLVED** pending the prescribed verification/review. Historical local error-1142/locking-read evidence and tests passing after the local grant are preserved for review; they do not establish a new technical finding or grant approval. This decision does not claim `LOCK TABLES` is unnecessary and authorizes no privilege expansion, grant or revocation. D-A, D-B, D-C, D-D and all other decisions are preserved. T1 remains open and Approval required; M1 remains open; M2 remains unauthorized. Documentation only; no technical or environment state changed and no new tests were run.


## Business Owner D-F final M1 acceptance scope and evidence reconciliation — 14 December 2026

**Interpretation from 17 December.** The dated scope or policy approval remains in force. The authority and ratification fields below are preserved as historical and non-operative. See the [controlling reconciliation](#governance-and-identity-reconciliation--17-december-2026) and the [current evidence cross-reference](m1-acceptance-scope-decision-matrix.md#current-use-of-historical-approval-fields--17-december-2026).

**Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved scope is:

### Complete acceptance classification

Every M1 acceptance requirement must have an explicit classification:

- Mandatory M1 requirement.
- Conditional requirement.
- Production prerequisite.
- Deferred requirement.
- Unresolved decision or requirement.

No requirement may be silently omitted, downgraded, or treated as excluded.

### Evidence and acceptance criteria

For every mandatory M1 requirement, document:

- Exact acceptance criterion.
- Expected behavior and failure conditions.
- Required test or verification method.
- Evidence reference and location.
- Actual result and pass/fail status.
- Known limitations and outstanding defects.

A design decision, documentation update, or approval is not proof of implementation or a successful test.

### Accountability and unresolved items

For every unresolved item, identify:

- Accountable authority or responsible role.
- Decision or evidence required.
- Dependencies and prerequisites.
- Whether it blocks M1 closure, T1 ratification, or production deployment.
- Explicit disposition: resolve, conditionally accept, defer, or exclude with authorized rationale.

Do not invent reviewer names or approvals.

### Cross-authority ratification

**Historical approval language.** The [17 December reconciliation](#governance-and-identity-reconciliation--17-december-2026) supersedes obsolete sign-off stages and retains the substantive evidence requirements, recovery safeguards and explicit operation releases.

Before T1 can close:

- Business Owner approval must be recorded.
- Technical Authority must review technical scope, implementation evidence, test sufficiency, and unresolved technical risks.
- Security Authority must review authentication, tenant isolation, authorization, audit controls, database privileges, and security-related exclusions.
- Infrastructure Authority must confirm applicable deployment, database, recovery, and operational requirements.
- All applicable decisions must have recorded outcomes and evidence.
- Any remaining unresolved item must have an explicitly authorized disposition. Mandatory blockers cannot be silently waived.

T1 may close only after the required authorities formally ratify the reconciled acceptance matrix.

M1 may close only after its mandatory acceptance requirements are actually satisfied and documented.

### Explicit boundaries

- Approval of D-A through D-F does not itself close T1 or M1.
- Approval does not prove that any unverified implementation or test passed.
- Deferred features do not become implemented capabilities.
- Production prerequisites remain production prerequisites.
- No unresolved technical or security finding may be concealed by documentation changes.
- M2 remains unauthorized until M1 closure and explicit subsequent authorization.

**Technical Authority: PENDING. Security Authority: PENDING. Infrastructure Authority: PENDING where applicable. Overall ratification: PENDING.**

This approval establishes classification, evidence, accountability and ratification rules only; it does not ratify individual technical/security conclusions or demonstrate missing tests. Existing mandatory evidence gaps, D-D applicability and D-E runtime determination remain open. D-A through D-E are preserved. T1 remains open and Approval required; M1 remains open; M2 remains unauthorized. Documentation only: no technical/environment state or privileges changed; no tests or Git operations were performed.


## Adoption of AI-assisted M1 review governance — 14 December 2026

**Historical approval language.** The [17 December reconciliation](#governance-and-identity-reconciliation--17-december-2026) supersedes obsolete sign-off stages and retains the substantive evidence requirements, recovery safeguards and explicit operation releases.

Authority: explicit Business Owner instruction in the current conversation. **Governance model: ADOPTED.** Individual owner name not provided. Full adopted responsibilities, workflow and limitations are recorded in `docs/m1-review-governance-model.md`.

The Business Owner is the only current human decision-maker, responsible for business scope/requirements, D-A–F, documented business-risk acceptance, final milestone authorization and formal approval/rejection of recommendations. ChatGPT is the independent advisory reviewer for enterprise architecture, security/tenant isolation, financial controls and evidence sufficiency; it challenges prior recommendations and issues ACCEPT / ACCEPT WITH CONDITIONS / REJECT with explicit disclosure of reliance on its own prior design. Its advice is not institutional certification. Codex inspects implementation and performs authorized verification, reports reproducible actual evidence/results/limitations, and neither approves its own implementation nor fabricates independent sign-offs.

For each mandatory requirement: Codex verifies and reports evidence; ChatGPT independently challenges findings and issues advisory recommendations; the Business Owner makes the formal project decision; record decision/rationale/conditions/evidence separately. Security/infrastructure-sensitive items use the same workflow and relevant specialist criteria.

AI-assisted review is not independent human institutional authority. Neither AI can provide legal/regulatory/organizational certification. No Technical, Security or Infrastructure Authority approval is fabricated or supplied by adoption. Required independent human review under organizational policy, regulation, contract or production risk remains mandatory. Material unresolved security/financial-control risk cannot be accepted merely on an AI recommendation.

D-A through D-F and all their recorded approval statuses are preserved. Pending authority approvals stay PENDING; applicability and technical blockers are not resolved by governance. The existing review package and feedback register now distinguish Codex evidence, ChatGPT advice, Business Owner formal decisions and actual external human sign-offs. Any remaining authority/ratification requirement must be explicitly reconciled through a future authorized record; no automatic substitution is made. **T1 remains open; M1 remains open; M2 remains unauthorized.** Documentation only; no technical/environment state changed and no tests, migrations or Git operations were performed.


## Business Owner approval of MySQL acceptance recovery decisions D1–D6 — 15 December 2026

Authority: explicit Business Owner instruction in the current conversation. Approver: **Business Owner**; no personal name, signature or institutional authority approval supplied. These package-local D1–D6 decisions belong to **EFS-M1-MYSQL-RECOVERY** and do not amend D-A–D-F or their approval statuses. The complete approval/dependency register is in [the recovery authorization package](m1-mysql-acceptance-recovery-authorization.md), §§3/5–9.

### D1 — Recovery mandate: APPROVED

**Business Owner: APPROVED — 15 December 2026.**

- Do not restart, restore, or modify the original acceptance container or volume.
- Preserve the original volume and matching backup as retained evidence.
- Authorize pursuing a separate disposable MySQL 8.4 target.
- Original-environment recovery requires a separate future decision.

### D2 — Allowlist custody: APPROVED

**Business Owner: APPROVED — 15 December 2026.**

- The missing allowlist must come from an authoritative source.
- Infrastructure must identify its custodian and verify authenticity and integrity.
- Reconstruction from assumptions, logs, or guessed values is prohibited.
- If no authoritative copy exists, original-environment recovery remains blocked.
- The separate target must have independently documented and approved access controls.

This approval establishes the custody requirement only. It does not identify an actual custodian or authorize creating a replacement allowlist. **Authoritative allowlist source and custodian: UNRESOLVED.**

### D3 — Retained-data preservation: APPROVED

**Business Owner: APPROVED — 15 December 2026.**

- Preserve the original volume, backup, fixtures, logs, and reports as retained evidence.
- Do not use retained fixtures as writable test data.
- Require verified preservation evidence before any separately authorized operation that could affect retained data.
- Use newly generated synthetic fixtures for the separate target.

### D4 — Writable verification target: APPROVED IN PRINCIPLE

**Business Owner: APPROVED IN PRINCIPLE — 15 December 2026.**

- Approve allocation of a separate disposable MySQL 8.4 verification target in principle.
- Require documented image digest, environment inventory, isolated storage, dedicated schema, separate migration/runtime accounts, synthetic fixtures, and network isolation.
- Infrastructure must establish and verify the target before it is used.

**Allocation and verification: PENDING.** The target is not established as allocated, provisioned, writable, or verified. This decision supplies no provisioning or execution release.

### D5 — Connection and write authorization: APPROVED

**Business Owner: APPROVED — 15 December 2026.**

- Environment metadata inspection, database connections, healthchecks, schema initialization, migrations, integration-test writes, and destructive test operations require distinct applicable approvals.
- No database connection, including automatic healthchecks, is authorized without explicit permission.
- Test writes are permitted in principle only against the separately allocated and verified disposable target, after required operation-specific approvals.
- No writes to the original environment are authorized.

This decision is **not** authorization to connect, initialize, migrate, or execute tests now. All operation-specific approvals and execution releases remain **PENDING / NOT RELEASED**.

### D6 — Recovery and acceptance ownership: APPROVED

**Business Owner: APPROVED — 15 December 2026.**

- **Business Owner:** acceptance objective, preservation expectations, and final business decisions.
- **Infrastructure:** environment inventory, custody, isolation, and authorized recovery execution.
- **Technical:** schema compatibility, migration safety, SQL verification, and test design.
- **Security:** authentication, TLS, credentials custody, and privilege boundaries.

Actual named reviewers and their institutional approvals remain **PENDING**. AI-assisted reviews are not substitutes for those approvals.

### Outstanding authority reviews and execution boundaries

**Historical approval language.** The [17 December reconciliation](#governance-and-identity-reconciliation--17-december-2026) supersedes obsolete sign-off stages and retains the substantive evidence requirements, recovery safeguards and explicit operation releases.

**Infrastructure confirmation: PENDING. Technical review: PENDING. Security review: PENDING. Authoritative allowlist custodian: UNRESOLVED. Separate disposable target allocation and verification: PENDING. Operation-specific connection/write approvals: PENDING; execution releases: NOT RELEASED.** Actual named reviewers, mandates and institutional approvals remain pending; AI-assisted advice/evidence verification is not a substitute.

No permission to inspect environment metadata, connect (including automatic healthchecks), provision, initialize, migrate, restore, change grants/credentials, or execute tests is inferred. No writes to the original environment are authorized. Original-container/volume recovery requires a separate future decision. Separate-target operations require applicable Infrastructure, Technical and Security evidence/reviews plus distinct operation-specific approvals before execution.

TI-01 MySQL verification remains **NOT VERIFIED**. T1 and M1 remain **OPEN**. M2 remains **NOT AUTHORIZED**. No technical evidence gap, baseline open item or historical acceptance conclusion is closed by these decisions.

Documentation-only recording: updated the recovery authorization package, this decision log, the authority review package and the authority review feedback register. No tests, migrations, database connections, healthchecks, Docker/infrastructure operations, recovery, allowlist reconstruction or Git operations were performed. No environment, retained data, backups, credentials, grants or evidence artifacts were changed.


## Business Owner approval of BO-M1-01 through BO-M1-06 — 15 December 2026

**Authority and provenance:** The Business Owner explicitly approved the six recommendations in [the M1 Business Owner decision package](m1-business-owner-decision-package.md) through the supplied 15 December 2026 task. **Approver role: Business Owner; individual name/signature not supplied.** Each entry below is **Business Owner APPROVED — 15 December 2026**. The package retains the pre-decision alternatives and full dated disposition; the [independent decision-readiness review](m1-acceptance-criteria-final-proposal-decision-readiness-review.md) is advisory. These BO-M1 IDs are separate from D-A–D-F and EFS-M1-MYSQL-RECOVERY D1–D6; those decisions and statuses are unchanged. No institutional approval follows from BO approval.

### BO-M1-01 — Quarantine and shared evidence: Business Owner APPROVED

Integrity-failed evidence content must not be returned. Quarantine makes the shared evidence record unavailable to all its active references **within the same tenant**, without automatically modifying, reversing or approving another domain's financial decision. Repeated quarantine has an **idempotent business outcome subject to fresh authorization**. Missing, stale, detached or unauthorized references must not disclose another owner or tenant. Integrity events must be **durable and traceable**. Shared storage-record ownership remains distinct from each domain's evidence-reference and financial-decision ownership. **Conditions/deferred choices:** TA/SA must define and verify MySQL affected-row/count and first/repeat/concurrent outcomes, owner/stale-reference checks, transaction/rollback/retry semantics and durable-event creation/duplication/failure before implementation authorization; IA must establish permitted target/driver/grant evidence. The current warning alone is not a durable event. No SQL, locking, isolation, row count, race winner or event schema is approved. TI-01 MySQL **NOT VERIFIED**.

### BO-M1-02 — Identity provenance and log compatibility: Business Owner APPROVED

`efs-u16-v1` identifies encoding format, **not** authenticity or trusted provenance. Decode exactly once, only after validating the **complete record format and provenance**. Preserve historical records whose origin/encoding is uncertain; never guess identity from ambiguous legacy text. Malformed, truncated, duplicate-marker and unknown-format records remain uncertain. Verified EFS log-**producer safety is required for M1**; deployed collector/parser/alert/export compatibility is a **deployment prerequisite wherever those consumers exist**. **Conditions/deferred choices:** TA/SA review grammar, parsing, failure and attribution behavior; IA and actual consumer/evidence custodians identify deployed consumers, provenance, size limits and compatibility. No consumer is presumed absent or compatible; no output bound or historical actor is invented. Deployed interoperability **NOT VERIFIED**.

### BO-M1-03 — Audit-history target traceability: Business Owner APPROVED

Every successful history read, **including an empty result**, must be independently traceable to requested tenant, resource type and stable ID, domain where needed to avoid collisions, authorized reader and access action, event timestamp and ID, and request ID when available with a documented fallback. D-A's bounded tenant-scoped, role-authorized, read-only resource history and successful-read auditing remain; advanced filtering, pagination and export stay deferred. **Conditions/deferred choices:** TA/SA select and verify privacy-safe target/link, domain and query/reader design; IA supplies authorized inspection/custody. No schema, SQL, migration or current target-link sufficiency is approved. IR-05 design/verification and O-08 remain open.

### BO-M1-04 — Bounded audit-history exhaustion: Business Owner APPROVED

Business history must remain useful within its approved bound, and authorized auditors must discover access events without their silent displacement of business history. **Option 3** (distinct audit-query identity, explicit target link, separately bounded access-event lookup) is **preferred for TA/SA evaluation only**, not an approved implementation design. Compare **option 1** (separate bounded business/access views); it is acceptable only if target traceability and nonconcealment are reliable. The design must address access-view reads generating access events and define what a bounded result does and does not establish. No unlimited history, pagination or export is implied. **Conditions/deferred choices:** TA/SA decide category/recursion/order/privacy/tenant design; IA reviews any migration/grant/inspection implications. No option or test result is ratified.

### BO-M1-05 — JWT subject and audit actor capacity: Business Owner APPROVED

An authenticated actor must **never be silently truncated, ambiguously represented or merged** with another actor in audit records. **Option 1** (reject unsupported identities at trusted admission) is **preferred for TA/SA/IAM evaluation**, not a numeric limit or approved implementation design. Prove the invariant at every trusted ingress, internal service caller, background job and audit writer. Do **not** derive an arbitrary 255-character `sub` maximum from the current column alone. Establish actual IAM identity repertoire, Unicode/count semantics, database constraints and log-sink limits first. If option 1 cannot safely admit legitimate identities, evaluate option 2; evaluate option 3 only when an authoritative reversible mapping is justified. **Conditions/deferred choices:** TA/SA/IAM and IA/consumer custodians review identity, storage, log and failure behavior; exact bound, migration and fault/atomicity evidence are pending. RV-02/FR-01 are not verified or implemented.

### BO-M1-06 — M1-19 assembled startup smoke: Business Owner APPROVED

The corrected M1-19 acceptance scope is **(1)** assembled normal-profile startup against an **explicitly authorized and verified separate MySQL target**, **(2)** public `/actuator/health`, **(3)** unauthenticated protected-route denial, **(4)** no Hibernate schema DDL, and **(5)** startup/health independent of RabbitMQ and external ERP services. A positive HTTP-to-MySQL business route is **not an M1-19 requirement**; any such route is a separate scope decision needing rationale and authorization (O-05/TA-07 remains open). **Conditions/deferred choices:** TA/SA/IA ratify method and independently review actual normal-profile results; IA target and applicable X/G operation releases, including connection-triggering startup/health probes, are prerequisites. No startup, healthcheck, target operation or API is authorized or reported passed.

### Shared approval boundary and outstanding evidence

**Historical approval language.** The [17 December reconciliation](#governance-and-identity-reconciliation--17-december-2026) supersedes obsolete sign-off stages and retains the substantive evidence requirements, recovery safeguards and explicit operation releases.

TA, SA, IA and IAM reviews remain **PENDING where applicable**; named reviewers, operator and custodians remain **UNASSIGNED**. **Implementation authorization: NONE.** Infrastructure/connection/healthcheck/schema/migration/write/fault operation-specific authorizations: **PENDING / NOT RELEASED**. A separate writable MySQL target is **NOT ALLOCATED OR VERIFIED**. Original allowlist provenance/custody **UNRESOLVED**. All 22 O-01–O-22 items remain open, all 33 IA/TA/SA requests retain pending evidence/status, and all 21 acceptance-criteria entries retain their technical/verification questions. D1/D2/D3/D5/D6 remain Business Owner **APPROVED**; D4 remains **APPROVED IN PRINCIPLE**. Original container/volume and retained evidence preservation restrictions remain. BO approval does not release implementation/database operations, satisfy institutional review, close findings on evidence alone, ratify T1/M1 or authorize M2. **TI-01 MySQL NOT VERIFIED; T1 OPEN; M1 OPEN; M2 NOT AUTHORIZED.**

Documentation-only recording. No source, test, migration, configuration, database, container, infrastructure, credential, grant, retained evidence or Git operation occurred.

## BO-M1-05 Business Owner approvals — 16 December 2026

**Approver:** Efa, Business Owner. **Source:** explicit approval of all five recommendations in the current owner instruction. The earlier BO-M1-05 principle approval remains in the historical record. See the [resolution disposition](m1-technical-decision-resolution.md#bo-m1-05-business-owner-approvals--16-december-2026).

| Decision | Status | Approved scope |
| --- | --- | --- |
| **BO-M1-05-01 — Identity length** | APPROVED | Retain 255 Unicode scalar values as the provisional storage ceiling. Reject unsupported identities safely and preserve supported values exactly, without truncation, normalization, case folding or substitution. Keep production actor admission blocked until issuer compatibility and identity preservation are evidenced. Widening requires a separate evidence-backed decision. |
| **BO-M1-05-02 — Issuer continuity** | APPROVED | Use one stable trusted issuer per tenant initially and represent identity as issuer plus subject. Preserve historical identities and attribution. Issuer changes and multi-issuer support require a separately reviewed migration and continuity design. |
| **BO-M1-05-03 — Historical drafts** | APPROVED | Preserve drafts and original evidence. Block publication if maker, reviewer or approver provenance is missing, malformed, ambiguous or unverifiable. No guessed reconstruction or substitution. Any exception or remediation workflow requires a separate Business Owner decision. |
| **BO-M1-05-04 — Delegation** | APPROVED | Keep delegation outside M1. Client-supplied maker IDs carry no attribution authority. A generic system actor requires a demonstrated need. Future delegation requires authenticated provenance, authorized purpose and traceable original-actor attribution. |
| **BO-M1-05-05 — Implementation boundary** | APPROVED | Prepare a narrow implementation plan only. Application code, tests, migrations and configuration changes require separate authorization after independent architecture review. |

The [implementation plan](m1-bo-05-implementation-authorization-plan.md) awaits independent architecture review by ChatGPT. No implementation or acceptance was authorized. M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. M2 NOT AUTHORIZED.

## Business Owner direction — standalone EFS before ERP authentication — 16 December 2026

**Business Owner direction.** Complete EFS as a standalone functional product across all seven approved domains. Defer ERP authentication-service and Keycloak integration until after M5 functional completion. The [roadmap](implementation-roadmap.md) is the current milestone sequence. It places the stable identity boundary and controlled development/test-only adapter in M1 and real ERP identity integration in M6.

The direction resolves any earlier Slice 2 or Slice 3 Gate 0 reading that makes a live ERP issuer or gateway a prerequisite to standalone development. Evidence from a controlled placeholder can establish local controls only. D-B's independent JWT checks, trusted tenant/actor context, deny-by-default authorization, and other M1 evidence obligations are retained. D-B's real trusted issuer, membership, scoped roles, key lifecycle and gateway checks remain prerequisites for protected production access and belong to M6. The BO-M1-05 decisions, exact identity and historical provenance rules, and production-admission stop conditions remain in force. The standalone adapter requires its own scoped design and authorization.

The Business Owner owns scope, material product decisions and final acceptance. ChatGPT provides independent advisory review. Codex inspects and produces evidence and executes only authorized work. Historic specialist and authority labels describe prior records. Outstanding technical, security and operational evidence remains required under the current roles.

**Disposition.** M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. M2 NOT AUTHORIZED. Existing open items and evidence requirements remain. The 81 BO-M1-05 acceptance cases remain NOT RUN. This entry records documentation direction only.

## M1/M6 scope reconciliation and offline custody decision

This planning update applies the 17 December governance and identity reconciliation below. Current responsibility, recommendation, advisory review, evidence, acceptance and execution records remain separate. The [81-case milestone index](m1-bo-05-verification-milestone-classification.md) classifies the original plan cases without changing the reviewed technical design, stop conditions or execution status. Standalone M1 requirements remain mandatory within their approved scope. Live ERP production identity integration belongs to M6 after M5.

### BO-M1-04 — Exceptional offline inspection

**Business Owner decision: ACCEPTED IN PRINCIPLE.** Exceptional offline inspection is accepted as the finite terminal boundary for M1 audit evidence inspection, subject to custody, integrity, access-control and recovery capabilities being designed and demonstrated before M1 acceptance. The earlier option 3 evaluation record and the approved D-A bounded application-history and successful-read auditing scope are preserved. See the [BO-M1-04 decision and conditions](m1-technical-decision-resolution.md#business-owner-decision--finite-audit-inspection).

The required evidence covers a transaction-consistent snapshot under explicit authorization, preservation of the original snapshot, inspection of a verified read-only copy and identification of the source, schema, capture scope and capture window. Record the manifest, integrity digests, omissions and successful, empty and failed inspections in a separate tamper-evident inventory with an independent integrity anchor. Demonstrate tenant-restricted access, encryption, appropriately scoped extracts, integrity verification, actual accountable custody and inspection, and recovery for missing, lost or compromised artifacts and keys before M1 acceptance.

Residual risks include source compromise or omission before capture, operator or custodian misconduct, artifact or key loss or compromise, and terminal access outside application-level observation. Designing and demonstrating the required capabilities remains open work under current project governance.

This decision authorizes no snapshot creation, database access, capture, restore, inspection, infrastructure provisioning, credential creation or grant changes. BO-M1-04 and T1 remain open. No operational readiness, M1 acceptance or release is established or authorized. The [six proposed M1 packages](implementation-plan.md#proposed-m1-implementation-and-verification-packages) remain planning boundaries only.

## Governance and identity reconciliation — 17 December 2026

This entry controls the reading of earlier decisions, including D-A–F, recovery D1–D6 and the dated adoption records. Apply the [current T1 closure criteria](m1-acceptance-scope-decision-matrix.md#9-exact-t1-closure-criteria).

| Record | What it establishes |
| --- | --- |
| Business Owner scope or policy decision | The approved requirement, boundary or policy, with conditions, date and reference. Preserve earlier approved scope. |
| Implementation and verification evidence | Codex records the actual artifact, method, environment, outcomes, limits and defects. Approval and favorable advice supply no executed result. |
| Independent advisory review | ChatGPT records its recommendation, rationale, conditions and relevant prior-design dependency. Advisory review provides no institutional certification. |
| Business Owner execution authorization | Record explicit implementation or operational permission for the stated activity and target, with prerequisites and stop conditions. Scope approval and acceptance remain separate. |
| Independently applicable obligation | Record the actual legal, regulatory, contractual or operational source, why it applies and what evidence or action it requires. Legacy approval placeholders establish no such obligation. |

The Business Owner clarified that prior Technical Authority, Security Authority, Infrastructure Authority, external ratification and committee sign-off labels are historical and non-operative as project approval stages. The [current governance model](m1-review-governance-model.md#current-governance--17-december-2026) records the Business Owner as sole human decision-maker, ChatGPT as independent advisory reviewer, and Codex as implementation and evidence producer. Preserve technical and security criteria, operational prerequisites and separately evidenced legal, regulatory or contractual obligations. T1 still requires complete scope and evidence dispositions and a recorded Business Owner decision.

The [identity architecture](technical-requirements.md#standalone-identity-and-security-boundary) distinguishes the isolated synthetic placeholder, independent local M1 JWT validation, and actual M6 ERP identity integration. All three use the stable provider-neutral application identity boundary. Each path supplies evidence only for its own scope.

Efa first authorized preparation of a narrow plan under BO-M1-05-05. A later explicit Business Owner instruction conditionally authorized implementation against the reviewed 16 December plan, blob `8f1f5744399c3cf1744fec38ac049fa239e91963`, subject to its stop rules. The attempt stopped before any implementation edits. The plan’s original “Implementation NOT AUTHORIZED” text records its preparation baseline. The later instruction and stop outcome are recorded separately in the [prerequisite evidence plan](m1-bo-05-prerequisite-architecture-evidence-plan.md#baseline-decisions-and-evidence-labels).

Implementation remains blocked under that conditional authorization. Evidence is still missing for authoritative tenant/issuer enrollment, provider subject compatibility, status and withdrawal, evidence custody, and original-action maker provenance. Supported MySQL and operational verification remain separate gates. The deferral to M6 grants no implementation release or permission to resume the stopped plan. The standalone placeholder needs its own scoped authorization. All 81 BO-M1-05 acceptance cases remain **NOT RUN**.

**T1 OPEN. M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. M2 NOT AUTHORIZED.** Documentation only.
