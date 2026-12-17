# EFS M1 evidence review 01 — authentication and tenant isolation

> **Governance reconciliation, 17 December 2026.** Named authority, institutional sign-off, mandate and external ratification fields below are historical and non-operative as EFS approval stages. The [current governance](m1-review-governance-model.md#current-governance--17-december-2026) applies. Preserve all recorded Business Owner decisions, substantive evidence requirements, operational controls and applicable execution boundaries.

Review date: **15 December 2026**. Role: **Codex, implementation and evidence verifier** under the adopted governance model. This report supplies findings, not self-approval, independent institutional certification, ChatGPT advisory ratification or a Business Owner decision.

## 1. Executive summary

The inspected HTTP authentication boundary validates signed tokens and fails closed on missing trust configuration, invalid claims and unauthorized routes. The executed existing tests demonstrate signature/issuer/audience/time/claim validation, tenant override rejection, rejection of a separately constructed context, tenant predicates and sequential request cleanup. **42 selected tests passed, 0 failures, 0 errors, 0 skipped.**

No remote authentication bypass or exploitable cross-tenant data-read vulnerability was demonstrated. No CRITICAL or HIGH finding is asserted. Two implementation weaknesses were identified: an unguarded internal quarantine updater, and loss of authenticated actor/tenant attribution in the outer denied-request logger. Mandatory verification is also incomplete for concurrent different-tenant HTTP requests, the assembled HTTP-to-MySQL path and comprehensive negative service/response assertions. Passing tests do not establish complete isolation or production security.

Live MySQL tests were **not executed**: the existing integration tests mutate fixture data, including corrupting/deleting evidence; this review prohibits those changes. Prior disposable MySQL evidence was inspected and remains historical evidence, not a fresh database verification. Live Keycloak membership issuance and gateway forwarding remain unverified production prerequisites under D-B.

## 2. Scope and acceptance criteria

Authoritative documents inspected: [scope matrix](m1-acceptance-scope-decision-matrix.md), [authority package](m1-authority-review-package.md), [readiness assessment](m1-t1-ratification-readiness-assessment.md), [governance model](m1-review-governance-model.md), [acceptance report](m1-acceptance-report.md), [decision log](planning-decision-log.md), applicable service and parent AGENTS instructions. Original gate definitions were consulted in [implementation plan](implementation-plan.md), lines 39–67. The approved Business Owner scope is distinct from proposed technical test details and pending ratification.

| Criterion | Documented requirement used in this review |
| --- | --- |
| D-B / M1-07 | EFS independently validates JWT signature, issuer, audience, expiration and required claims; valid actor and tenant context; missing/invalid/untrusted context fails closed; arbitrary claims/client roles do not independently prove membership; no authority from unscoped roles. |
| M1-05 / Gate 1 | Trusted explicit tenant identity; case-distinct tenants; tenant-constrained reads/writes and tenant-inclusive relationships/uniqueness; foreign tenant access denied. |
| M1-06 / D-E | Required runtime operations with restricted grants, independent migration account and no leakage of migration authority; actual locking requirement must be verified, not presumed resolved. |
| M1-09 | Sanitized attributable failure tracing, with no failed operation represented as committed success. |
| D-A / M1-10 | Bounded tenant/role-authorized history retrieval and audit events for successful reads; advanced filters/pagination/export deferred, preserving safeguards. |
| M1-15/16/18 | Evidence owner/tenant authorization and integrity; correction source verification and maker/checker controls. This report addresses their identity/isolation portions, not complete lifecycle acceptance. |
| M1-19 / request cleanup | Assembled MySQL startup/path evidence is an outstanding proposed explicit criterion. Sequential HTTP tenant override/cleanup is an existing security claim; concurrency is a requested review scenario, not an invented performance target. |

D-B explicitly places actual trusted membership authorization, tenant-role issuance, key lifecycle and real gateway-chain integration/negative tests before protected production access. This review does not turn them into simulated local passes.

## 3. Authentication architecture and request flow

1. Incoming request passes through `RequestTraceFilter.java:19–40`, an outer highest-precedence servlet filter. It generates a request UUID and accepts only a bounded correlation hint; neither value supplies tenant authority.
2. `SecurityConfig.java:50–68` establishes stateless security, disables request caching, permits only `/actuator/health` and denies every other path. There is currently **no financial/business HTTP endpoint** reaching the internal services. The authenticated persistence path is therefore traced through service code and separate tests, not a live end-to-end business request.
3. `SecurityConfig.java:27–45` creates an RS256 Nimbus decoder using configured HTTPS JWKS and issuer. Configuration must satisfy `ActiveTenantProperties.java:28–41`: trusted-issuer assertion true, acceptable endpoints, nonblank audience and recognized EFS roles. Otherwise the decoder throws `BadJwtException` for every bearer token, without inventing an issuer.
4. `JwtTimestampValidator(Duration.ZERO)`, `JwtIssuerValidator` and `ActiveTenantClaims.java:18–32` validate the claims. Subject must be a nonblank string; tenant one ASCII string matching the opaque-ID pattern; audience contains EFS audience; exp/iat required with ordered/nonfuture issuance; each role must be a string in the recognized allowlist. Subject coercion is deliberately disabled at `SecurityConfig.java:36–41`. Optional nbf is handled by the timestamp validator.
5. Only validated `tenant_id`, `sub`, issuer and `efs_roles` produce the immutable `TenantSecurityContext` at `SecurityConfig.java:61–66`. `resource_access`, realm roles, scopes, request tenant headers, query/body values are not mapped into authority.
6. Future authorized application boundaries can resolve `TenantSecurityContext.from(authentication)` (`TenantSecurityContext.java:18–23`) and pass it explicitly to services. `ControlGuard.java:18–29` requires the **identical principal object** held in an authenticated Spring security context, nonblank tenant/actor and any required role.
7. Services execute tenant-parameterized JDBC and tenant-inclusive relationships. Spring clears security context after the request; the outer trace logger runs afterward, which explains finding TI-02.

Missing bearer on a protected unspecified route yields the preserved HTTP 403; invalid bearer yields HTTP 401. Valid authentication does not make unspecified routes accessible. `/actuator/health` without a token succeeds; an invalid supplied token can still be rejected during authentication.

## 4. Tenant-context trust analysis

Authentication, token trust, membership and authorization are separate:

- A signature proves possession of the configured signing key, not that the upstream issuer correctly authorized tenant membership. The default-false `activeTenantIssuerTrusted` flag is an operator trust assertion, not a membership lookup. EFS depends on a correctly governed external issuer before production access.
- `TenantSecurityContext.java:8–10` defensively copies roles; `from` checks the authenticated principal type. `ControlGuard` binds that object to the currently authenticated principal. Constructing an equal record and passing it as an argument fails the identity check; the existing test proves this for `PolicyService.define`.
- Trusted application code can programmatically install an `Authentication` object in `SecurityContextHolder`, as the tests do. This is a JVM trust boundary, **not** independent cryptographic provenance in the record type. No request-accessible mechanism to set that holder was found. Host/JVM compromise or malicious trusted code is not demonstrated as an HTTP vulnerability.
- No custom tenant ThreadLocal, asynchronous worker, scheduler, executor or tenant cache was found in production Java sources. Services still consult Spring's thread-bound authentication as well as the explicit context. Detached background execution must not inherit/reuse request identity without a designed authorization path. Absence of async code is not proof future async propagation is safe.
- Tests cover consecutive tenant-A, tenant-B and anonymous requests in one MockMvc scenario; no test launches simultaneous different-tenant HTTP requests or checks exceptional async redispatch cleanup.

## 5. Authorization analysis and guidance comparison

Route policy is deny-by-default. `ControlGuard.role` checks the exact principal then exact EFS role. Audit record writes and idempotency commands require authenticated actor context rather than a financial permission; their caller/domain owns business meaning. Audit reads, policy operations, evidence operations and correction approval have explicit technical roles. These role names remain provisional; there is no generic client/admin-role override.

`DomainAccessPolicy.java:8–10` denies evidence ownership and correction source actions by default. `EvidenceService.java:80–115` checks owning record access for association/retrieval; `CorrectionService.java:21–29` checks role, maker identity and domain verification before writes. `PolicyService.java:78–106` rejects maker review/approval/publication in addition to role requirements. Tests with permissive/scoped authorizers establish synthetic behavior only, not final employee/resource policy.

Guidance consulted on 15 December 2026:

- [OWASP Multi-Tenant Security](https://cheatsheetseries.owasp.org/cheatsheets/Multi_Tenant_Security_Cheat_Sheet.html): tenant authority should come from verified identity/authorization and cover every tenant-owned access path. The implementation's explicit contexts and SQL predicates align; unguarded updater TI-01 and incomplete boundary tests need attention. Guidance is a review aid, not a new approved EFS financial policy.
- [OWASP Authorization](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html): deny-by-default, least privilege, checks at appropriate boundaries and authorization tests support the route/service design. Positive role coverage does not establish a complete negative-role matrix.
- [OWASP REST Security](https://cheatsheetseries.owasp.org/cheatsheets/REST_Security_Cheat_Sheet.html): explicit JWT cryptographic/claim validation and restrained errors are relevant. Decoder cases align; response-body non-disclosure is not asserted by the selected tests.
- [Spring Security authentication architecture](https://docs.spring.io/spring-security/reference/servlet/authentication/architecture.html): thread-bound context and filter cleanup explain sequential safety. Current documentation is supplementary, not evidence of the project's version. The cached **6.3.4** `spring-security-web` JAR was inspected with `javap -c -p`: `FilterChainProxy.doFilter` calls `clearContext` on normal and exceptional exits. The 6.3-specific documentation URL was inaccessible through browsing; the actual cached artifact supplies version-specific confirmation.

No institutional OWASP/Spring certification or blanket security conclusion is made.

## 6. Persistence and cross-tenant isolation analysis

No JPA domain repository or tenant-facing controller exists. Production shared-control persistence is JDBC:

| Boundary / precise source | Tenant enforcement observed |
| --- | --- |
| `AuditService.java:24–55` | Actor guard before insert; stored tenant from context; history query tenant + resource filter; role gate; read produces an audit event. No update/delete API. |
| `PolicyService.java:35–137` | Every insert supplies context tenant; draft/edit/review/approve/publish reads/updates filter tenant; effective-version join includes tenant on both tables. Maker comparisons preserved. |
| `EvidenceService.java:57–116` | Upload context role; replacement lookup tenant-filtered; metadata/BLOB/reference inserts use context tenant; detach filters tenant/reference/domain/resource; retrieve checks owner and active reference, then joins metadata/content on tenant and ID. |
| `IdempotencyService.java:19–37` | Authenticated actor; tenant/operation/key uniqueness, tenant-scoped replay locking read/update. No user-supplied tenant argument. |
| `CorrectionService.java:18–31` | Authenticated approver and domain source verification; insert tenant from context; composite policy reference and reversal guard. |
| `EvidenceQuarantine.java:19–20` | SQL filters tenant + evidence ID, but tenant is a raw string and there is **no authenticated context or role check** on this public Spring service entry point. TI-01. |

V2 defines composite tenant-inclusive primary keys for all 12 tables and uniqueness for definitions, versions/activations, evidence storage/references, idempotency and corrections. Nine FKs cover draft/definition, version/definition, activation/version, revision/draft, evidence replacement/content/reference, correction/policy and reversal/correction (`V2:1–91`). `V3:3–32` rebuilds those FKs around `utf8mb4_bin` conversions. This protects referential separation and exact-case identifiers; it is not row-level authorization. A SQL credential with table SELECT can query multiple tenants. The shared runtime role is an explicitly cross-tenant service identity; application predicates are the isolation boundary, not per-user database credentials.

Generic domain references cannot be database-FK-validated against unimplemented financial domains; deny-by-default owner providers prevent their use until separately authorized. V3 populated-case upgrade safety and final privilege design remain separate open acceptance items. No unscoped tenant reads/updates were found in the listed production JDBC paths except the raw-context trust issue in the quarantine helper; infrastructure/test administration is outside ordinary request authorization.

## 7. Test execution results

Environment verified explicitly: `JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64`; OpenJDK **21.0.13.1**; `./mvnw --version` returned Apache Maven **3.9.6**, Java 21.0.13.1. Commands completed successfully, exit 0:

```sh
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
java -version
./mvnw --version
./mvnw -B -Dtest=ActiveTenantSecurityTest,KeycloakConfigurationTest,TenantRequestIsolationTest,SecurityConfigTest,ControlServicesTest,RequestTraceFilterTest test
```

Maven output was captured in `/tmp/efs-evidence-review-01-tests.log`. SHA-256: `ee91a02cf91c1a21a0c149cafb5ce3f0c30355dbd252c0dbca12c11f298229fb`. Run finished **2026-12-15 09:35:42 +03:00**, elapsed **27.622 seconds**, BUILD SUCCESS.

| Executed class | Tests | Failures / errors / skipped |
| --- | --- | --- |
| ActiveTenantSecurityTest | 24 | 0 / 0 / 0 |
| KeycloakConfigurationTest | 4 | 0 / 0 / 0 |
| TenantRequestIsolationTest | 3 | 0 / 0 / 0 |
| SecurityConfigTest | 2 | 0 / 0 / 0 |
| ControlServicesTest | 8 | 0 / 0 / 0 |
| RequestTraceFilterTest | 1 | 0 / 0 / 0 |
| **Total selected** | **42** | **0 / 0 / 0** |

This is a targeted evidence run, not a newly executed full 43-test suite. Existing MySQLAcceptanceIT was not selected. Spring/H2 test contexts and generated Maven reports are verification artifacts; no source/test modifications were made.

| Requested scenario | Exact assertion source / current evidence |
| --- | --- |
| Missing token | `SecurityConfigTest:25–37`, `TenantRequestIsolationTest:104–107`: anonymous health succeeds, protected routes 403. |
| Invalid signature / issuer / audience / expiry | `ActiveTenantSecurityTest:80–120`: signed tokens and parameterized invalid cases throw JwtException; HTTP invalid signature returns 401 at `TenantRequestIsolationTest:117–121`. Issuer/audience/expiry negatives tested at decoder, not each as full HTTP case. |
| Missing actor/tenant, malformed tenant | `ActiveTenantSecurityTest:86–120`: missing/blank subject, missing/numeric/multi-valued/whitespace tenant denied. Numeric actor/oversized actor not explicit cases. |
| Unscoped or unauthorized roles | Same parameterized test: missing efs_roles with resource_access only, unknown ADMIN, wrong types/mixed arrays denied. Empty-role and every ordinary realm/client role permutation not exhaustively tested; source maps only efs_roles. |
| Tenant override | `TenantRequestIsolationTest:86–103`: header/query/body tenant-B cannot replace signed tenant-A; subsequent signed tenant-B yields B. |
| Forged/missing context | `ControlServicesTest:129–142`: equal new principal object rejected by policy.define; clearing holder rejects original context. `auditTenantAndRollback:55–61` denies null context. Not a per-method negative matrix. |
| Cross-tenant records / case | `ControlServicesTest:55–96,129–142`: H2 history/version/evidence access and case/FK tests; fresh execution passed. Real-MySQL subset only historical (§8). |
| Request cleanup | `TenantRequestIsolationTest:81–107`: holder null after requests/teardown; prior immutable tenant context unchanged; anonymous request sees no leftover actor. |
| Concurrent different tenants / async reuse | **No corresponding existing test**. MySQL race test uses same-tenant contenders; it does not satisfy this scenario. |
| Response disclosure | Health hides details/components (`SecurityConfigTest:25–30`); protected/invalid-token tests assert status, not complete bodies/headers. No comprehensive non-disclosure assertion. |

## 8. MySQL evidence assessment

The documented isolated targets are `ef_verify_*` schemas on prior UUID `c5c0b6cd-f797-11f1-a785-9e06599c232c`, MySQL 8.4.13. Existing target safeguards are in `MySqlAcceptanceIT:36–44` (fixed localhost TLS URL, UUID/version/database assertions) and `scripts/verify-flyway-mysql.sh:13–68` (disposable allowlist/identity/fixtures). These are source checks and prior records; no live identity query or database test was executed in this review.

Reason for not rerunning: `MySqlAcceptanceIT:62–98` inserts records and deliberately corrupts/deletes evidence; `123–135` attempts cross-tenant copies; `restoredReads:139–144` reads through services that append audit events. Even a nominal application-read test changes retained data. The acceptance script runs migrations and is likewise prohibited here. No replacement probe, service provisioning, grant change or historical fixture cleanup was attempted.

Retained evidence inspected:

- `docker/mysql-acceptance/.private/flyway-verification.2jJ1EgsG:2–15`: four target identities verified; clean/repeat V1–V3, collation metadata, immutable-table mutation denial, checksum drift, managed preservation, unmanaged refusal and partial failure PASS outcomes. Not a new pass today.
- `.private/service-tests.log:27–39`: **3 tests passed**, 0 failures/errors/skips, 6.946s; all-nine-FK rejection and concurrent control summary printed. `.private/restore-tests.log:28–35`: **1 test passed**, 0 failures/errors/skips, 2.617s.
- `MySqlAcceptanceIT:64–67`: prior MySQL tenant-a/tenant-A same-key separation and cross-tenant draft FK denial. `81–82`, `107`, `116`: evidence/history/policy/correction negative cases. `123–135`: all nine FKs reject copied child rows under tenant-no-parent with error 1452 and matching constraint. This is narrower than every case-different parent permutation.
- `MySqlAcceptanceIT:34,45–51`: principals are programmatically installed and services proxied; evidence is not a signed HTTP-to-MySQL identity chain or production authorization policy. No concurrent HTTP tenant-isolation test exists there.

## 9. Findings register

Severity follows the requested scale. Confirmed source/control weaknesses are separated from demonstrated remote vulnerabilities and missing evidence. No remote exploit was established; no CRITICAL/HIGH finding is assigned.

### TI-01 — MEDIUM: public quarantine updater lacks authenticated tenant boundary

- **Type / source:** confirmed by source inspection; `EvidenceQuarantine.java:11–20`, contrasted with guarded `EvidenceService.java:100–115` and `ControlGuard.java:18–29`. Criteria: M1-05, M1-15/16, fail-closed internal boundary.
- **Verification / observed result:** inspect the public Spring bean `mark(String tenant,String evidenceId)`. It directly executes an independent transaction updating the supplied tenant/ID; no principal, context, authorization or argument provenance check occurs. A trusted in-process caller could call it with a different tenant or without authentication. No mutation/reproduction test was executed because this task forbids test changes and retained-data writes.
- **Impact:** internal misuse could quarantine another tenant's evidence, disrupting financial support/availability without a verified actor. This is not an exposed HTTP bypass or an evidence-byte read leak.
- **Mitigations:** only observed production caller first checks actor/role/owner and passes context tenant; all non-health routes deny; SQL includes both tenant and ID; no arbitrary remote invocation path found.
- **Action / M1 impact:** obtain separate authorization to enforce or structurally confine the internal trust boundary without losing independent quarantine persistence, then test missing/forged/wrong-tenant calls. **Blocks claiming every relevant application-service mutation is fail-closed** until remediated or its internal-only boundary is explicitly justified and reviewed. Do not waive the underlying tenant invariant. Owner: technical/security review with evidence verifier.

### TI-02 — MEDIUM: authenticated denied-request identity is lost in outer logger

- **Type / source:** observed control weakness, not authentication bypass. `RequestTraceFilter.java:19–40`; `SecurityConfig.java:50–68`; `TenantRequestIsolationTest.java:110–114`. Criterion M1-09/access traceability.
- **Verification / observed result:** rerun the selected tests. The signed-token protected-path case observes tenant-A in the security-chain observer and returns 403; the two 403 entries for that test class at log lines 96–97 both print `tenant=unresolved actor=unauthenticated`. The other request in that class without a token is legitimately anonymous. Spring 6.3.4 FilterChainProxy clears authentication before the outer filter finally executes, confirmed by cached-JAR bytecode inspection.
- **Impact:** denied authenticated attempts cannot reliably be attributed to their tenant/actor through this operational logger, weakening detection and financial-control investigation. No response leak or cross-tenant grant demonstrated.
- **Mitigations:** request/correlation UUIDs remain; authentication itself is denied correctly; committed business audit preserves actor/tenant; no tokens/evidence bytes observed in inspected failure logs.
- **Action / M1 impact:** separately authorize authenticated-denial/exception log assertions and a lifecycle-safe trusted snapshot/event approach; redact/bound identity output and retain cleanup. **Blocks complete M1-09 acceptance**. Owner: technical/security review.

### TI-03 — MEDIUM: no concurrent mixed-tenant or assembled HTTP-to-MySQL proof

- **Type / source:** incomplete mandatory isolation evidence, not confirmed leak. `TenantRequestIsolationTest.java:58–121`; `MySqlAcceptanceIT.java:34–60,100–120`. Criteria M1-05/M1-07; proposed M1-19 assembled boundary.
- **Method / observed result:** inspect all tests and run existing selected ones. HTTP tests are sequential; MySQL workers race same-tenant operations with manually installed principals. No signed different-tenant requests concurrently reach real persistence; no actual assembled MySQL application startup evidence.
- **Impact / mitigations:** unsafe future dispatch/thread reuse could affect another tenant's obligations; no such production async path or observed leakage currently exists. Thread-bound default context, explicit principal match, cleanup and SQL scope reduce risk.
- **Action / M1 impact:** authorize isolated tests for concurrent signed A/B requests, sequential reuse after errors, intended async handling where introduced, and assembled database boundary; preserve existing data. **Blocks full cross-boundary isolation acceptance**, not evidence that validated component tests fail. Owner: technical/security review; infrastructure input for isolated target.

### TI-04 — MEDIUM: service negative authorization matrix and response non-disclosure incomplete

- **Type / source:** verification gap. `ControlServicesTest.java:55–96,129–142`; `SecurityConfigTest.java:25–37`; `TenantRequestIsolationTest.java:110–121`; guarded entry points in §6.
- **Method / observed result:** tests demonstrate selected wrong/null/forged contexts and forbidden routes but do not reject every roleless/forged/missing-context service call or inspect denied response bodies/headers for tenant/actor/SQL details. Maker denial should be isolated in otherwise valid lifecycle states; a wrong-state denial alone is insufficient. No sensitive response leak was demonstrated.
- **Impact / mitigations:** a regression or future exception handler could weaken financial approval or disclose data. Current deny-all routes, guards, generic validator/service errors and tenant predicates mitigate; health body explicitly hides internals.
- **Action / M1 impact:** separately approve a per-entry-point negative role/context/cross-tenant matrix and real filter-chain error-body/headers assertions; verify valid-state maker rules. **Blocks the complete mandatory authorization/error-handling evidence claim**; not all individual paths are unsatisfied. Owner: technical/security review.

### TI-05 — INFORMATIONAL: live membership/issuer/gateway and revocation are external prerequisites

- **Type / source:** disclosed deployment dependency. `ActiveTenantProperties.java:28–41`, `SecurityConfig.java:27–45`; matrix D-B/M1-24 and README active-tenant contract.
- **Method / observed result:** local signature tests and trust flag implementation inspected; no real issuer membership/gateway integration evidence exists. A valid signature and recognized tenant claim do not independently prove real membership; cached key validation is not live revocation.
- **Impact / mitigations:** misconfigured/over-permissive issuer could authorize another tenant, with financial data consequences; current flag defaults false and claims/roles are strict.
- **Action / M1 impact:** real issuer/tenant-role/key/gateway and negative integration evidence before protected production access. **Production blocker, not additional standalone M1 implementation scope under approved D-B**. No fake membership integration. Owner: Business Owner with IAM/security/infrastructure review as applicable.

### TI-06 — INFORMATIONAL: shared runtime SQL identity does not enforce per-user row isolation

- **Type / source:** documented architecture limitation. V2 composite schema; all JDBC paths in §6; `local.py` final grants; D-E privilege review.
- **Method / observed result:** source predicates/constraints inspected; table grants cover the service's tenants, not a database tenant membership policy. No fresh direct SQL test or grant changes made.
- **Impact / mitigations:** bypassing application queries with a compromised database credential could read other tenants. Parameterized scope, composite FKs, role restrictions and secret management are essential controls. This is not a newly demonstrated request bypass in the approved shared database design.
- **Action / M1 impact:** complete D-E least-privilege/dependency review and deployment secrets/grant verification; preserve predicates on every new path. **No new standalone M1 blocker beyond existing D-E review**, production credential controls remain mandatory. Owner: technical/security/infrastructure review.

## 10. Untested scenarios and evidence gaps

No new tests were added. Missing scenarios include mixed-tenant concurrent HTTP execution; abnormal/async redispatch and worker reuse; a signed request-to-real-MySQL authorized application boundary; per-method wrong-role/forged/missing context negatives; missing/invalid context on quarantine helper; valid-state maker denial isolation; invalid-claim HTTP body/header assertions; numeric/oversized actor edge cases; ordinary realm/client role combinations with otherwise valid tenant claims; empty recognized-role tokens with no action authority; full exact-case parent/child variants. These are gaps, not invented failing results.

No asynchronous business path is currently implemented, so no current async leak is confirmed. No full penetrative/fuzz/property/load test or production configuration audit was performed. D-D populated V2-to-V3 compatibility and D-E grant/locking alternatives remain open outside this bounded review.

## 11. M1 acceptance assessment

| Requirement portion | Verifier assessment |
| --- | --- |
| Local JWT signature/issuer/audience/time/required-claim rejection, no unscoped authority | Satisfied for executed existing component assertions; no remote bypass demonstrated. |
| Actor/context identity binding and header/query/body override resistance | Satisfied for inspected HTTP boundary and selected existing negative cases; not universal cryptographic provenance for arbitrary in-process code. |
| Sequential request cleanup | Satisfied by existing test assertions and framework cleanup implementation. Concurrent/exceptional/async isolation evidence incomplete. |
| Tenant-scoped shared persistence and case/FK separation | Partially satisfied: scoped SQL and prior MySQL assertions plus fresh H2 subset; TI-01 and missing complete boundary matrix remain. |
| Authorization/owner and maker controls | Partially satisfied; deny-by-default implemented, synthetic tests insufficient for final policy or all negatives. |
| Failure traceability and complete error non-disclosure | Partially satisfied; TI-02 attribution weakness observed and TI-04 response evidence incomplete. |
| Assembled concurrent HTTP-to-MySQL isolation proof | Unsatisfied evidence requirement/proposed explicit smoke coverage; no execution result exists, not an executed failing test. |
| Trusted live issuer/membership/gateway production readiness | Unverified; explicitly a production prerequisite, not falsely passed by component tests. |

TI-01–TI-04 prevent a complete acceptance claim for the affected mandatory portions. Their final disposition belongs to independent advisory review and the Business Owner under the governance model, with required human review where applicable. This report does not approve the implementation, ratify T1, close M1 or authorize M2.

## 12. Recommended next actions

1. Submit this evidence report for ChatGPT independent advisory challenge and then Business Owner decision; retain all gaps rather than counting 42 green tests as complete acceptance.
2. Obtain a narrow authorized remediation/verification plan for TI-01's helper boundary and TI-02's trusted-denial attribution, preserving tenant guards, independent quarantine persistence and request cleanup.
3. Plan test-only extensions for TI-03/TI-04 under separate authorization, using isolated new fixtures/targets and explicit result assertions. Do not mutate retained acceptance data without authorization.
4. Before production, verify the real issuer/membership/roles/key/gateway chain, privileges and secret lifecycle. Do not turn provisional roles or structural JSON policies into approved financial rules.

## 13. Exact files inspected

Documentation: service and parent `AGENTS.md`; `docs/m1-acceptance-scope-decision-matrix.md`, `docs/m1-authority-review-package.md`, `docs/m1-t1-ratification-readiness-assessment.md`, `docs/m1-review-governance-model.md`, `docs/m1-acceptance-report.md`, `docs/planning-decision-log.md`, `docs/implementation-plan.md`; active-tenant/deployment sections of `README.md` referenced by those records.

Production Java (paths relative to `src/main/java/com/saas/employeefinance/`): `config/SecurityConfig.java`; `security/ActiveTenantClaims.java`, `security/ActiveTenantProperties.java`, `security/TenantSecurityContext.java`; `control/ControlGuard.java`, `control/DomainAccessPolicy.java`, `control/IdempotencyService.java`; `audit/AuditService.java`, `audit/RequestTraceFilter.java`; `policy/PolicyService.java`; `evidence/EvidenceService.java`, `evidence/EvidenceQuarantine.java`; `correction/CorrectionService.java`. Production source inventory/search was also inspected for controllers, repositories, async jobs and context storage.

Tests (relative to `src/test/java/com/saas/employeefinance/`): `security/ActiveTenantSecurityTest.java`, `security/KeycloakConfigurationTest.java`, `security/TenantRequestIsolationTest.java`; `config/SecurityConfigTest.java`; `control/ControlServicesTest.java`, `control/RequestTraceFilterTest.java`; `mysql/MySqlAcceptanceIT.java` (inspection only). Configuration/SQL: `src/test/resources/application-test.yml`, `src/main/resources/application.yml`; `src/main/resources/db/migration/V1__foundation_marker.sql`, `V2__shared_financial_controls.sql`, `V3__case_sensitive_control_identifiers.sql`.

Historical evidence: exact three private verifier/service/restore log paths listed in §8. Current evidence: `/tmp/efs-evidence-review-01-tests.log`, selected generated `target/surefire-reports/`. Cached framework inspected: `/home/server/.m2/repository/org/springframework/security/spring-security-web/6.3.4/spring-security-web-6.3.4.jar` (`javap`, no modifications). Public primary guidance links are listed in §5.

## 14. Final verification limitations and status

Only this report was created as a project source/document deliverable. Maven necessarily generated/updated build/test artifacts under `target/` and a temporary run log under `/tmp`; these are not source/test changes. No application/test/configuration/migration edits, database reads/writes, privilege changes, provisioning, Git operations or existing planning/governance edits occurred. No full-suite rerun is claimed; the authorized selected 42-test run is exact.

Current source inspection and green tests do not prove absence of vulnerabilities. TI-01 is a confirmed unguarded internal method, not a demonstrated remote exploit; TI-02 is observed operational attribution loss, not an authentication bypass; TI-03/04 are evidence gaps. No CRITICAL/HIGH exploit was established. Reproduction was limited to existing tests and read-only inspection; proposed new probes were not executed. Error-body disclosure and full mixed-tenant concurrency remain unverified.

**T1 remains open. M1 remains open. M2 remains unauthorized.** Stop after this evidence report; no recommendation, remediation or milestone approval is issued on behalf of the Business Owner or an institutional authority.
