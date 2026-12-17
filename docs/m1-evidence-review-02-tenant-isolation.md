# EFS M1 evidence review 02 — remediation and remaining tenant-isolation gaps

> **Governance reconciliation, 17 December 2026.** Named authority, institutional sign-off, mandate and external ratification fields below are historical and non-operative as EFS approval stages. The [current governance](m1-review-governance-model.md#current-governance--17-december-2026) applies. Preserve all recorded Business Owner decisions, substantive evidence requirements, operational controls and applicable execution boundaries.

Review date: **15 December 2026**, Africa/Addis_Ababa (UTC+03:00). Workspace: `/home/server/fms-saas/employee-finance-service`.

## 1. Executive assessment and review limitations

**Recommendation: ACCEPT WITH CONDITIONS for the scoped TI-01/TI-02 remediation only.** The original raw-identifier quarantine mutation and normal authenticated-denial attribution defects have been addressed in source and have meaningful Java regression evidence. This is not unconditional acceptance of every evidence lifecycle, failure-tracing or tenant-isolation requirement. The changed quarantine SQL/transaction path needs post-remediation MySQL verification; the logging encoder has a low-severity attribution ambiguity; the four previously deferred verification areas remain open.

No CRITICAL/HIGH vulnerability or externally reachable authentication/cross-tenant bypass was established by this review. That statement describes the evidence obtained, not an assurance that vulnerabilities are absent. No tests, JVM applications, MySQL/Docker commands, migrations, provisioning, grant changes or Git commands were executed. Existing local logs and Surefire reports were inspected instead of rerunning a previously successful suite. The only authorized write is this requested report; existing implementation, tests, records and retained acceptance data are unchanged.

**Reviewer provenance:** this is a fresh challenge of the actual implementation in the Codex evidence-verifier role. Codex produced the preceding remediation; this report cannot supply independent human/institutional review or approve its own implementation. Its requested recommendation is a conditional review conclusion for independent advisory challenge and Business Owner decision, not an authority sign-off. In particular, conclusions about the proposed principal-bound quarantine guard and request-scoped identity snapshot depend on the preceding Codex design; those mechanisms are explicitly challenged below. No Technical, Security or Infrastructure Authority approval is inferred. The [adopted governance model](m1-review-governance-model.md), §§1–4, remains controlling.

Evidence labels used below:

- **Inspected fact:** directly visible source, assertions or retained artifact contents.
- **Code inference:** behavior derived from source; no new execution proves it here.
- **Retained execution:** an existing run log/report was inspected; it is not a fresh pass in Review 02.
- **Not verified:** evidence is absent, insufficient, or outside this review's authorized execution scope.

The prior execution records identify OpenJDK **21.0.13.1**, `java.home=/usr/lib/jvm/java-21-openjdk-amd64`, Maven wrapper **3.9.6**, Spring Boot **3.3.5**, H2/MockMvc. Review 02 did not recheck a running JDK, MySQL server identity or service health. Private local files and `/tmp` evidence remain mutable/nonportable; inspected hashes identify bytes, not a signed build or an approved archive custodian.

## 2. Acceptance criteria and exact inspection register

The [scope matrix](m1-acceptance-scope-decision-matrix.md), lines 66–77, establishes M1-05 tenant isolation/FKs, M1-06 grants, M1-07 validated trusted context, M1-09 sanitized attributable failures, and M1-15/16 evidence integrity/ownership. Lines 80–81 identify assembled startup as an explicit test proposal requiring ratification and artifact/evidence preservation as acceptance work. D-B and its [decision-log record](planning-decision-log.md), lines 207–233, distinguish mandatory independent validation/fail-closed context from real membership issuance and gateway production prerequisites. D-A requires authorized bounded history and successful-read auditing, without claiming advanced queries/export. No new roles, membership policy, lifecycle states or financial rules are inferred here.

The [authority package](m1-authority-review-package.md), lines 109–121, maps these to O-02 evidence custody, O-04 privileges, O-05 authentication, O-06 atomicity, O-07 safe failure tracing, O-08 audit reads, O-10 policy/concurrency, O-11 evidence, O-12 durable retries and O-13 assembled startup. Their historical PENDING fields are not edited or superseded by this report. The original [implementation-plan Gates 0–4](implementation-plan.md), lines 39–67, were consulted; a passing component suite does not replace required real-engine verification.

All Java paths in the following table are relative to the indicated source root; line ranges refer to the current files, not Review 01's earlier line numbering.

| Root | Exact file(s) and inspected locations | Purpose |
| --- | --- | --- |
| `src/main/java/com/saas/employeefinance/` | `evidence/EvidenceQuarantine.java:13–35`; `evidence/EvidenceService.java:28–116` | Updater visibility, guard, SQL, transactions, authorized caller and integrity lifecycle |
| Same | `audit/RequestTraceFilter.java:20–72`; `config/SecurityConfig.java:28–71` | Outer tracing, capture filter ordering, sanitization, denial and JWT conversion |
| Same | `control/ControlGuard.java:18–44`; `control/DomainAccessPolicy.java:6–10`; `security/TenantSecurityContext.java:8–29` | Principal identity binding, existing roles, default-deny ownership, immutable context |
| Same | `security/ActiveTenantClaims.java:18–32`; `security/ActiveTenantProperties.java:10–42` | Validated actor/tenant/roles and configured issuer trust boundary |
| Same | `audit/AuditService.java:24–47`; `policy/PolicyService.java:35–137`; `control/IdempotencyService.java:19–38`; `correction/CorrectionService.java:18–32` | Tenant predicates, success-audit boundary, maker/checker, locking/retry/correction context |
| `src/test/java/com/saas/employeefinance/` | `evidence/EvidenceQuarantineAuthorizationTest.java:28–125` | All eight new quarantine tests, fixtures and transaction proxies |
| Same | `control/RequestTraceFilterTest.java:10–44`; `security/TenantRequestIsolationTest.java:30–168` | Two new logger-failure tests, three new HTTP/log tests, prior tracing/cleanup tests |
| Same | `control/ControlServicesTest.java:31–168`; `mysql/MySqlAcceptanceIT.java:27–145` | Existing H2 assertions, synthetic principals/providers, MySQL races/grant/FK/evidence/restore paths |
| Same | `security/ActiveTenantSecurityTest.java:32–140`; `config/SecurityConfigTest.java:16–37` | Decoder negatives/mock JWKS; health disclosure and denial assertions |
| Repository | `src/main/resources/application.yml:7–54`; `src/test/resources/application-test.yml:1–10`; `pom.xml` Java/dependency/plugin declarations | Runtime configuration versus H2 profile and wrapper build context |
| Repository | `src/main/resources/db/migration/V1__foundation_marker.sql`; `V2__shared_financial_controls.sql` (shared keys, especially lines 48–91); `V3__case_sensitive_control_identifiers.sql:1–32` | Immutable migration identity, tenant-inclusive evidence relationships, binary collation changes |
| Repository | `scripts/verify-flyway-mysql.sh:13–78`; `docker/mysql-acceptance/local.py:104–124`; `docker/mysql-acceptance/README.md:18–36`; `README.md:39–71,98–108` | Disposable identity safeguards, runtime grants, opt-in test method, recovery and authentication limitations; read only, not executed |
| Instructions/records | Parent `/home/server/fms-saas/AGENTS.md`, repository `AGENTS.md`, `MEMORY.md`, `PROGRESS.md`, `HANDOFF.md`; `docs/implementation-plan.md`; `docs/planning-decision-log.md` relevant authorization/governance sections | Instructions and decision provenance; no nested AGENTS file was found in the repository inventory |
| Review records | `docs/m1-evidence-review-01-tenant-isolation.md` §§1–14; `docs/m1-acceptance-report.md` historical and appended local-acceptance sections; `docs/m1-review-governance-model.md`; `docs/m1-acceptance-scope-decision-matrix.md` relevant rows/D-A/D-B/approval boundaries; `docs/m1-authority-review-package.md` purpose/governance/open-item register | Original findings, scope, historical evidence and unresolved obligations |

Production-source searches for controllers, `@Async`, executors, custom ThreadLocals, authentication installation and quarantine calls found **one production `quarantine.mark` caller**, at `EvidenceService.java:101`; no tenant-facing business controller or asynchronous business execution path. Test code installs authentication explicitly; production JWT conversion creates the authenticated principal in `SecurityConfig.java:64–69`.

### Actual call paths

1. HTTP request → highest-precedence outer `RequestTraceFilter` generates request UUID/validated correlation hint and removes any previous snapshot → Spring security bearer authentication validates JWT → converter creates `TenantSecurityContext` → `IdentityCaptureFilter` after `BearerTokenAuthenticationFilter` snapshots only the authenticated EFS principal's safe actor/tenant → route authorization denies unspecified routes → framework clears authentication → outer filter logs the snapshot for status ≥400 and removes it. Missing/invalid tokens do not create a trusted snapshot. Only health is public; no business route currently connects this chain to evidence persistence.
2. Trusted internal `EvidenceService.retrieve(context,id,domain,resource,correlation)` → exact-principal/read-role check → domain owner check → active same-tenant reference check → same-tenant metadata/content query restricted to `STORED_UNSCANNED` → healthy bytes/hash return with access audit, **or** missing/mismatched bytes → private `quarantine(...)` → package-private `EvidenceQuarantine.mark(context,id,domain,resource)` → repeat principal/role/owner checks plus active-reference predicate in the UPDATE → independent `REQUIRES_NEW` commit → safe integrity exception, no successful evidence-access event.
3. Existing MySQL acceptance harness → manually authenticated fixture principal → manually constructed Spring transaction proxies → production services and JDBC under runtime credentials. This path never traverses JWT/HTTP authentication, and its prior run predates the quarantine remediation.

## 3. TI-01 — quarantine authorization review

**Original defect:** the public `mark(String tenant,String evidenceId)` accepted caller-selected identifiers without a guard. The current method is `void mark(TenantSecurityContext context,...)`, package-private, and calls `ControlGuard.role(context,"EFS_EVIDENCE_READ")` before the transaction (`EvidenceQuarantine.java:25–33`). The fix is substantive rather than visibility-only: the identical authenticated principal is required, SQL takes tenant exclusively from that context, the existing domain owner must approve, and the affected evidence must have an active exact tenant/evidence/domain/resource reference.

| Requested property | Evidence and conclusion |
| --- | --- |
| Constructed/forged argument context | `ControlGuard.java:19–24` compares principal by object identity. Test lines 76–83 reject an equal-but-distinct record, a string principal and an unauthenticated token. **Retained H2 execution supports rejection in the established JVM trust model.** |
| Missing context/authentication or wrong role | Guard runs before SQL. Tests 69–74 and 85–89 assert AccessDeniedException and unchanged state/content/reference count/hash. **Supported for those cases.** |
| Cross-tenant reference | UPDATE matches metadata tenant and ID and requires reference tenant/ID/domain/resource/detached-at predicates, all bound parameters (`EvidenceQuarantine.java:31–32`). Test 96–102 uses authenticated tenant-b against tenant-a's evidence while its synthetic provider allows that domain/resource. **Useful SQL-boundary negative, not merely provider rejection.** No paired same-ID evidence rows in both tenants are tested. |
| Another domain owner/resource | Provider denial is tested at 91–94. Wrong owning resource is allowed by the synthetic provider but rejected by SQL at 100–101. Exact domain is in both provider arguments and reference predicate. **Current source enforces the check; a distinct wrong-domain/same-resource and actor-selective owner fixture is missing.** |
| Inactive reference | Detached-reference test 104–107 rejects and preserves metadata state; SQL independently requires `detached_at IS NULL`. It does not assert the entire detached history/audit afterward. |
| Missing evidence | No metadata or no matching reference yields no qualifying UPDATE; zero count throws AccessDeniedException. V2 `fk_reference_evidence` prevents an ordinary orphan reference. **Code inference; no dedicated nonexistent-ID test.** Missing BLOB content is a different case and intentionally permits quarantine. |
| Corrupt/missing content | `EvidenceService.java:111–114` refuses bytes unless available in the permitted state and matching stored size/hash. Tests 109–124 exercise corrupt content, missing content and healthy retrieval. **Authorized corrupt/missing content must be quarantined, not silently served.** |
| Transaction/lifecycle semantics | `REQUIRES_NEW` remains at updater line 23; retrieve retains `noRollbackFor=IntegrityException`. New proxy-backed test 109–116 proves quarantine survives a caller rollback, subsequent retrieval fails, corrupt bytes remain and no successful-access audit exists. Healthy-read/missing-content test preserves the single prior success event. **H2 verified; changed MySQL SQL/row counts/locks are not verified.** |
| Direct invocation | A same-package caller must pass all guards; ordinary callers outside the package cannot directly invoke it. No production caller bypassing retrieve was found. Package visibility and principal identity are not a cryptographic capability against malicious code already able to replace the Spring authentication or execute arbitrary JDBC/reflection. |

**Important scope limitation:** `mark` does not independently examine BLOB corruption or constrain the prior metadata state. An authenticated same-package caller with read role, domain access and an active reference can quarantine healthy evidence; it can also attempt to quarantine an already quarantined row. The existing trusted caller determines integrity failure. The SQL cannot restore evidence to an available state, and no unquarantine operation/new lifecycle state was introduced. This is a retained trusted-caller invariant, not a demonstrated unauthorized HTTP transition. No approved permission or lifecycle graph justifies inventing a new role/state restriction. Future callers must not be approved merely because the helper is package-private. See R02-02.

**Trust qualification:** installing a newly constructed EFS principal as the authenticated principal in `SecurityContextHolder` makes the identity guard accept that object, as fixture setup itself demonstrates (`EvidenceQuarantineAuthorizationTest.java:37–38`). The guard rejects forged *arguments relative to authenticated state*, not arbitrary malicious JVM code. No request-controlled authentication-installation path was found. Default production `DomainAccessPolicy` denies all evidence ownership; synthetic test providers do not authorize real resource access.

**Disposition: PARTIALLY RESOLVED overall.** The original unguarded raw-tenant entry point is resolved at source/Java-test level. Unconditional engine-level/lifecycle acceptance is withheld pending the targeted MySQL and edge-case evidence in §9. No financial workflow was added or accepted.

## 4. TI-02 — denied-request attribution review

`SecurityConfig.java:56` installs the capture filter after successful bearer authentication and before authorization. The outer filter no longer depends on live authentication after chain cleanup. The snapshot is a private record in a request attribute, is cleared at ingress and after logging, and contains only safe identifiers. Headers/query/body cannot construct that private snapshot. It is tracing data, never input to service authorization.

| Required behavior | Evidence and limits |
| --- | --- |
| Trusted attribution survives denial/cleanup | `TenantRequestIsolationTest.java:128–142` signs a token through the real decoder/filter chain, forces 403 despite tenant-B header/query/body hints, checks cleared holder, exactly one log entry, tenant-A/actor-1, request UUID and correlation. Full-run log lines 138 and 141 corroborate attributed 403s. **Original lifecycle defect resolved for normal synchronous denials.** |
| Invalid/missing/untrusted identity remains unavailable | Test 145–158 checks missing bearer 403 and wrong-signature 401, both `tenant=unavailable actor=unavailable`; forged tenant/actor hints and token strings are absent. Capture source only accepts authenticated EFS principal and runs its actor guard. Unknown-principal/invalid-claim variants are not all tested through this logger. |
| Correlation/request identity retained | Outer filter generates UUID locally; only `[A-Za-z0-9._:-]{1,128}` hint is accepted. HTTP tests match the request attribute and supplied valid hint; earlier unit test rejects a newline hint. No tenant authority comes from correlation. These remain request attributes/log fields; tests do not establish propagation through a gateway or a client response-header contract. |
| Sanitized failure output | `RequestTraceFilter.java:40–51,65` logs status and identifiers only, not exception objects, URI, body, headers, token or other claims. Valid-token test excludes the token and one private claim; newline subject test 161–168 checks escaping. This covers this logger's fields, not every framework logger, error response, exception cause, SQL error or evidence-integrity logger. R02-01 identifies an encoding limitation. |
| Logger failure preserves denial | Unit tests `RequestTraceFilterTest.java:18–31` override `logDenied` to throw RuntimeException. They assert status 403 and, separately, the identical original ServletException. Catch is restricted to RuntimeException; no universal VM-error/appender/collector-delivery guarantee is established. The first test does not independently exercise Spring authorization; the full-chain tests provide that separate evidence. |
| Security-denial logs remain separate from business success | This filter calls SLF4J only, not AuditService/JDBC, and the capture filter performs no business writes. No denied route reaches a financial operation. Evidence integrity branches throw before `EVIDENCE_ACCESSED`. This is source evidence plus dedicated H2 integrity assertions, not a database-audit assertion for every HTTP denial. |

For exceptions that escape before the response status is set, the outer `finally` logs only if status is already ≥400. A container can subsequently map an exception to 500 after this filter has returned; default async/error-dispatch behavior is not covered by these new tests. This status-gated exception limitation existed before the snapshot fix and remains within M1-09/TI-04 evidence work. The logging-failure test deliberately sets 403 before throwing and therefore does not prove generalized exception coverage.

**Disposition: PARTIALLY RESOLVED overall.** The specific lost authenticated-denial attribution is resolved for the inspected synchronous bearer path with corroborated logs. Complete sanitized/unambiguous attribution, exceptional-dispatch and error non-disclosure acceptance remain conditional; no inference of completed operational monitoring is made.

## 5. Execution evidence and test quality

### Retained execution records, not new runs

The reported commands are corroborated by the retained Maven output and current Surefire XML:

```sh
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
java -version
./mvnw --version
./mvnw -B -Dtest=EvidenceQuarantineAuthorizationTest,ControlServicesTest,RequestTraceFilterTest,TenantRequestIsolationTest test
./mvnw -B clean test
```

The explicit Java/Maven precheck output is recorded in the preceding remediation conversation; the redirected test logs do not contain those precheck commands. Surefire XML independently corroborates the Java runtime/home, and log plugin lines corroborate wrapper project execution; there is no newly executed environment precheck in this review.

| Retained record | Actual result inspected | Location |
| --- | --- | --- |
| Focused remediation run | **25 tests, 0 failures/errors/skips**, BUILD SUCCESS; 22.412s; finished 2026-12-15 09:46:48 +03:00 | `/tmp/efs-remediation-01-focused.log:34–39,70–87` |
| Final full Java run | **56 tests, 0 failures/errors/skips**, BUILD SUCCESS; 23.600s; finished 2026-12-15 09:47:34 +03:00 | `/tmp/efs-remediation-01-full.log:68–157`; eight `target/surefire-reports/TEST-*.xml` files |
| Review 01 selected run | Historical **42 passed** as described in that report; not interchangeable with the remediation suite | Review 01 §7 |

Final full-run class counts: quarantine authorization **8**, control services **8**, request trace **3**, tenant HTTP isolation **6**, active-tenant decoder **24**, Keycloak configuration **4**, security configuration **2**, application context **1**; total **56**. Every inspected suite XML reports zero failures/errors/skips. **MySqlAcceptanceIT is not in this default suite.** Its source compiles during test compilation, but compilation is not MySQL execution.

The 13 additions comprise eight quarantine, two logging-failure and three HTTP/logging tests, not 13 new coverage categories:

| Added test / source line | Meaningful assertion and remaining limit |
| --- | --- |
| `EvidenceQuarantineAuthorizationTest.missingAuthenticationAndNullContextCannotChangeState:69` | Exact denial; unchanged metadata/content/references/hash. Does not test every malformed actor/tenant field. |
| `forgedOrUntrustedPrincipalCannotChangeState:76` | Equal separate object, non-EFS principal and unauthenticated token all denied. Does not prove protection against code controlling the authentication holder. |
| `actorWithoutEvidenceReadAuthorityCannotChangeState:85` | Authenticated same actor with upload-only role denied; demonstrates role check, not merely missing login. |
| `owningDomainDenialCannotChangeState:91` | Provider false denies without state change; provider is synthetic, not real employee/resource authorization. |
| `crossTenantOrWrongOwningRecordCannotChangeState:96` | Provider permits target shape; SQL still rejects foreign tenant and wrong resource. Missing same-ID rows across tenants and wrong-domain/actor-selective cases. |
| `detachedReferenceCannotAuthorizeQuarantine:104` | Actual detach then denial; metadata unchanged. Full reference history and audit immutability are not asserted here. |
| `corruptContentQuarantineCommitsIndependentlyOfReaderRollback:109` | Transaction proxies and outer rollback, persisted quarantine, repeat denial, corrupt bytes retained, no success-read audit. Uses short changed-size bytes; no same-length digest-only corruption. |
| `healthyReadsAndMissingContentRetainIntegritySemantics:118` | Exact healthy bytes then missing BLOB denial/quarantine; prior one read audit retained. Does not cover missing metadata, all upload/lifecycle cases or MySQL. |
| `RequestTraceFilterTest.loggingFailureCannotChangeDeniedStatus:18` | Injected logger exception leaves 403 and request/correlation attributes. Synthetic downstream chain, not a full authenticated request. |
| `loggingFailureCannotReplaceOriginalFailure:25` | Same original exception identity and 403 survive; status is pre-set by the test. No test of eventual container 500 with initial status 200. |
| `TenantRequestIsolationTest.deniedAuthenticatedRequestRetainsOnlyTrustedAttributionAfterContextCleanup:128` | Real decoder/filter-chain denial, identity cleanup and override/log-field assertions. Unrelated private claim excluded; not all possible secret fields/framework logs. |
| `missingAndInvalidIdentityRemainUnavailableDespiteTenantHints:145` | Distinguishes anonymous 403 from invalid-signature 401; no fabricated attribution. Other decoder negatives are not all logging assertions. |
| `trustedIdentifierControlCharactersCannotInjectLogLines:161` | Accepted signed newline subject is escaped in log text. No literal-backslash collision, field-delimiter, Unicode-bidi or oversized-subject/hash-path assertions. |

**Isolation strengths:** quarantine tests create a UUID-named H2 database per test, committed setup fixtures and explicit Spring transaction proxies; the new test class clears SecurityContextHolder after each case. The HTTP class attaches/detaches a fresh log appender and removes its inserted observer filter after each test, asserting context cleanup. It mocks JWKS transport, not JWT signature validation.

**Isolation limits:** H2 fixtures apply V2 without V3 and use SA, so they cannot establish MySQL collation/grant/locking behavior. H2 databases use `DB_CLOSE_DELAY=-1` and live until the test JVM exits. The HTTP tests mutate a shared Spring filter list and use a shared named logger plus a single AtomicReference; there is no parallel-safety or concurrent mixed-tenant proof. The provider allows all `TEST`/`fixture-*` ownership shapes, intentionally enabling isolation probes but not real policy validation. Existing ControlServicesTest mostly uses direct services and explicit transactions; it must not be described as full application-proxy coverage merely because the new quarantine class uses proxies.

Retained logs/XML are mutually consistent with current assertions. They do not contain an immutable source/build manifest proving the exact checked-out bytes at execution; current fingerprints below and dates support traceability but do not repair historical custody. The focused run also predates the final additional assertions in the quarantine test; the **final full run** is the evidence for repeat-quarantine and hash-preservation assertions. No suite was rerun just to reproduce counts.

## 6. Review 01 finding-by-finding status

Statuses describe evidence, not formal ticket closure or human risk acceptance.

| Original ID / severity | Review 02 status | Evidence and remaining acceptance impact |
| --- | --- | --- |
| TI-01 / MEDIUM | **PARTIALLY RESOLVED** | Original raw-context entry point corrected; source and H2 regressions establish tested principal/role/owner/reference guards. Changed SQL/REQUIRES_NEW behavior lacks current MySQL evidence; direct-caller and state assumptions need explicit bounded disposition. M1-05/15/16 complete acceptance remains conditional. |
| TI-02 / MEDIUM | **PARTIALLY RESOLVED** | Original cleared-context 403 attribution fixed in retained full-chain tests/logs. Encoder ambiguity R02-01, exception dispatch and comprehensive non-disclosure remain. M1-09 is not fully accepted. |
| TI-03 / MEDIUM | **STILL OPEN** | No concurrent different-tenant HTTP test or assembled HTTP-to-MySQL/startup record. Existing MySQL races remain same-tenant/manual-principal operations. No leak is demonstrated, but required cross-boundary evidence is absent. |
| TI-04 / MEDIUM | **PARTIALLY RESOLVED; remaining gap open** | Strong new quarantine negatives and selected denied-log sanitization improve evidence. Per-service role/context/tenant negatives, valid-state maker checks and response body/header/error dispatch assertions are still incomplete. |
| TI-05 / INFORMATIONAL | **STILL OPEN — production prerequisite** | No actual trusted membership/tenant-role/key-lifecycle/gateway evidence. Strict local JWT validation is a separate verified component property. No standalone M1 expansion beyond approved D-B is inferred. |
| TI-06 / INFORMATIONAL | **STILL OPEN — architecture limitation/review** | Shared runtime credentials retain multi-tenant SQL visibility; composite keys/FKs are not per-user row authorization. D-E privilege/LOCK TABLES review and production secret controls remain pending, with no new direct-SQL run. |

## 7. MySQL evidence applicability

Read-only retained evidence inspected:

| Evidence | Observed record and current applicability |
| --- | --- |
| `docker/mysql-acceptance/.private/flyway-verification.2jJ1EgsG:2–15` | MySQL **8.4.13**, UUID `c5c0b6cd-f797-11f1-a785-9e06599c232c`; four fixture identities, clean/repeat/checksum drift, managed/unmanaged/sentinel and partial-failure PASS lines. The report's claim of TLS, full collation metadata and exact grants is supported by its described harness/scenarios, but this short retained summary does not itself contain every raw observation. No current server identity is asserted. |
| `.private/service-tests.log:27–42` | **3 tests passed**, 0 failures/errors/skips; class execution 6.946s, Maven 8.840s; finished 14 December 2026 11:31:56 +03:00. Includes corruption/missing-content warnings, same-tenant concurrency and nine-FK summaries. |
| `.private/restore-tests.log:27–38` | **1 test passed**, 0 failures/errors/skips; class 2.617s, Maven 5.976s; finished 14 December 2026 15:30:44 +03:00. Historical service reads, not a current assembled application run. |
| `docs/m1-acceptance-report.md:73–120`; helper/IT sources | Local TLS/identity, grants, migration checksums, backup comparison and restored reads are documented with limitations. Backup was not opened/restored or independently recomputed in this review. Actual backup/restore remains historical report evidence, with corroborated restored-read execution. |

Current V1–V3 SHA-256 values exactly match acceptance-report lines 68–70 (see §10). Therefore migration history/checksum scenarios, V3 schema/collation/FK behavior, immutable-table denial probes and prior backup/restore remain applicable **historical evidence for their unchanged artifacts/scenarios**. They do not establish current live grants or complete application acceptance.

Policy/Idempotency/Correction/Audit service logic is outside this remediation and still matches the described bounded scenarios on inspection; no new failure is inferred. Without an immutable earlier artifact manifest, exact release binding remains an evidence-custody qualification. The same-tenant race results never establish mixed-tenant thread isolation or every failure/retry schedule. The existing idempotency supplier counter is not a durable financial side-effect proof.

**Evidence requiring a new authorized MySQL run:** the guarded quarantine UPDATE now contains an `EXISTS` subquery and affected-row check plus a second owner check in an independent transaction. Earlier corruption/missing-BLOB results exercised the former helper. They cannot prove current runtime SELECT/UPDATE permissions, MySQL row-count behavior on repeated quarantine, locking/visibility of references, rollback independence or denied-call state preservation. New SQL appears compatible with documented runtime SELECT on references/metadata and UPDATE on metadata (`local.py:104–111`), but that is an inference, not an executed pass. Test same-length corruption, missing BLOB/metadata, detached/wrong-owner/foreign-tenant references, repeated quarantine and outer-transaction rollback; verify content/hash/reference/audit outcomes under exact restricted credentials and approved connection settings. No extra privilege is presumed necessary or authorized.

TI-02 is a servlet/security-chain change; a focused Java HTTP test establishes its tested attribution without requiring database access. To claim assembled request-to-MySQL isolation and business-audit separation, however, a new authorized full-chain fixture is required. There is currently no approved business endpoint to exercise; do not add a permissive production endpoint or fake issuer to create a pass. Agree a test-only boundary separately from live production issuer/gateway verification. A normal-profile startup smoke test is separately unverified and has scope-ratification dependencies.

Do **not** rerun the migration verifier against already-used fixtures: its starting-state expectations no longer hold. `MySqlAcceptanceIT:62–98,123–144` inserts/corrupts/deletes fixture content and appends access audit events even in restored reads. A future run requires explicit owner authorization, verified disposable identity, separate approved fixtures/target and retained-evidence preservation. This review performed none of those operations.

## 8. New findings and cross-cutting risks

### R02-01 — LOW: actor serialization is not unambiguous in denied-request logs

- **Type/evidence:** confirmed encoder limitation by source inspection; a downstream exploit/collector misparse was **not executed or demonstrated**. `RequestTraceFilter.java:40–51` escapes control characters and U+2028/U+2029 but leaves spaces, `=`, backslashes and other delimiter-like text unchanged. `ActiveTenantClaims.java:22` accepts any nonblank string subject, and SecurityConfig preserves its string value.
- **Code-derived reproduction:** an otherwise valid signed subject `reader tenant=tenant-b status=200` is emitted as the actor value in flat key/value log text. Depending on consumer parsing this can look like additional fields; actual tenant authorization remains tenant-A. A subject containing actual LF between `a` and `b` and a different subject containing literal characters `a\u000ab` both serialize as `a\u000ab`, because literal backslashes are not escaped. This loses unambiguous actor attribution even with no newline injection. No forged JWT or issuer control is asserted.
- **Impact:** possible misleading investigation/event correlation and parser-dependent field interpretation; no demonstrated access grant, cross-tenant read or business-audit mutation. A signed trusted issuer and actual configured log consumer constrain exploitability. The current tenant syntax excludes these delimiters; the affected free-form value is actor identity.
- **Mitigations:** token signature/claim trust, bounded hashing for >255-character subjects, explicit outer tenant field, control-character escaping, locally generated request UUID and sanitized correlation.
- **Required action/evidence:** separately authorize reversible, unambiguous structured/escaped identifier logging and tests for spaces/equals/backslashes, collision pairs and oversized-subject hash behavior. Do not silently narrow the accepted identity contract or invent actor syntax. Verify the real consumer's field interpretation where applicable. Existing newline test alone does not prove correct encoding.
- **Acceptance impact/owner:** retain as an open M1-09 safe-attribution condition for technical/security review and Business Owner disposition; do not silently waive it or equate LOW with passed. Not a demonstrated CRITICAL/HIGH authentication vulnerability.

### R02-02 — INFORMATIONAL: integrity diagnosis remains a trusted-caller invariant

- **Evidence:** `EvidenceQuarantine.java:26–33` authorizes owner/read/reference but does not check bytes or prior state; `EvidenceService.java:100–114` is the only observed production caller and diagnoses failure first. New direct-helper tests exercise denials; none asserts that a healthy-but-authorized direct call is rejected (source shows it is not).
- **Impact:** a future same-package misuse could quarantine healthy evidence with valid authority/ownership, affecting availability. This is not a present untrusted route or a new grant. Malicious code controlling authentication/JDBC is beyond the guard's provenance guarantee; do not claim it is prevented.
- **Action/dependency:** document/review the intended internal caller boundary in an authorized follow-up and test missing/state/owner edge behavior. If additional callers or stricter transition capability are needed, obtain design authorization first; no new role or business state is prescribed. This is a qualification of TI-01 acceptance, not a separate demonstrated mandatory-policy violation.

Additional **unverified risks**, not confirmed regressions: MySQL nested-transaction reference visibility/locking and connection-pool needs under concurrent integrity failures; appender failure/delivery visibility after swallowed RuntimeException; capture/cleanup on exception, error and async redispatch; privacy/retention of actor identifiers in operational logs. No evidence of a new tenant-context leak was found in the request-local snapshot design. Existing production monitoring/privacy decisions remain separate and unapproved where already recorded.

## 9. Outstanding gaps and prioritized verification plan

Nothing in this plan authorizes implementation, infrastructure access or tests against retained data. No requirement is downgraded because execution is unavailable here.

| Priority / item | Concrete next task and measurable evidence | Dependency / accountable role | Acceptance impact |
| --- | --- | --- | --- |
| 1 / TI-01 engine evidence | Approve isolated post-remediation MySQL fixtures; verify exact target/TLS/runtime identity first; execute changed helper through guarded retrieve and transaction proxies. Assert authorized corruption/missing-content quarantine persists after rollback; unauthorized/missing/forged/wrong-role/wrong-domain/detached/cross-tenant attempts cause no change; include same local ID in two tenants, same-length hash corruption and repeated quarantine. Record SQL errors, row counts, states, hashes and no success-access audit on failures. | Separate owner execution authorization, identified disposable MySQL target and preserved old evidence; technical/security criteria, infrastructure fixture ownership. Existing IT needs explicit gap assertions; its presence is insufficient. | Required before claiming current MySQL evidence-integrity/authorization acceptance; original code fix can be acknowledged without that claim. |
| 2 / R02-01 and TI-02 edge tracing | Authorize focused encoder/attribution tests and any narrowly scoped fix. Exercise ambiguous actor strings, >255 subject handling, missing/invalid/malformed trusted context, invalid claims, original-denial preservation with a failing logger, and exception-to-error dispatch. Assert exact safe fields and original response/exception, no token/claim/body/bytes output. | Business Owner scope authorization; technical/security review of approved field/encoding contract. No authentication redesign. | M1-09 traceability remains partial until required cases/findings have evidence and authorized disposition. |
| 3 / TI-03 concurrent mixed tenants | Test concurrently signed tenant-a/tenant-A requests with overlapping local IDs, distinct actors and request/correlation IDs; synchronize overlap with barriers; verify every observed identity/log/result belongs to its request, context cleared on each worker and on reused threads after success/denial/exception. Include bounded repetitions and any actually supported dispatch mode, without inventing a performance SLA. | Separately authorized test-only work. Current sequential observer/appender harness must be made concurrency-safe rather than reused as proof. Technical/security review; no production async workflow required. | Mandatory tenant/context verification remains open; no current leak asserted. |
| 4 / TI-03 assembled HTTP-to-MySQL | Ratify the intended test-only authenticated application boundary, then use actual decoder/security/service/persistence wiring against approved disposable MySQL. Verify same-case/case-distinct tenant isolation, denied writes and audit outcomes end to end. Separately verify normal-profile startup/health/denied routes/no schema generation/no broker dependence. | Business Owner authorization; technical/security boundary decision; infrastructure target, TLS/runtime credentials. M1-19 smoke remains an explicit criterion proposal pending ratification. No production endpoint, real issuer claim or fake integration may be invented. | Component successes do not satisfy cross-boundary acceptance. Applicability/scope decision cannot be silently treated as a pass. |
| 5 / TI-04 broader negatives | Build per-entry-point missing/forged/unauthenticated/roleless/wrong-role/wrong-tenant matrix for audit, policy, evidence, correction and idempotency as applicable. Assert denial *and* unchanged relevant state/audit/key; test maker denial in otherwise valid review/approval/publication states and default-deny providers. Use existing roles only. | Separately authorized tests, valid lifecycle fixtures, approved service/domain boundaries; technical/security reviewers. | Complete mandatory authorization evidence remains incomplete; quarantine negatives alone cannot resolve it. |
| 6 / TI-04 error disclosure | Full filter-chain/container response tests for malformed/expired/wrong-issuer/audience tokens and controlled application/SQL/integrity errors. Inspect bodies, headers (including authentication challenges) and captured logger outputs for credentials/token/claims/actor/tenant/evidence/SQL/stack disclosure; verify correlation and cleanup after errors. Distinguish expected safe challenge metadata from sensitive disclosure. | Authorized test fault injection and error contract review. Existing routes deny before application errors, so a test-only boundary must be explicit. Technical/security review. | M1-09/error-handling evidence remains open; existing health-details assertion is narrower. |
| 7 / evidence custody and scope disposition | Archive sanitized logs, exact source/build/test/environment fingerprints and case-level outcomes with a designated custodian; obtain independent advisory challenge and Business Owner recorded outcome/conditions. Preserve D-A–F and pending authority fields; resolve applicable human authority requirements explicitly. | BO and relevant technical/security/infrastructure review roles; no assumed identities or approvals. | T1/M1 evidence sufficiency/ratification remains open. |
| Before production / TI-05, TI-06 and D-E | Verify real issuer membership/role/key/gateway chain and negative integration tests; complete exact runtime privilege dependency/alternatives review and production credential/monitoring/recovery controls. No privilege expansion justified merely by local convenience. | Authorized IAM/gateway/infrastructure/security participation and Business Owner decisions as applicable. | Production blockers remain separate. D-E runtime least-privilege acceptance is already an M1 open item; it is not moved to production-only. |

These priorities identify concrete evidence work, not closure of other foundation criteria. Measured capacity, audit-failure atomicity, policy lifecycle coverage, durable idempotency/stale revisions, evidence lifecycle completeness, D-D populated-upgrade applicability and production recovery/business policies remain as recorded in existing acceptance documents. This review neither verifies them nor changes their classifications.

## 10. Evidence fingerprints and final recommendation

SHA-256 values calculated by read-only inspection in Review 02:

| Artifact | SHA-256 |
| --- | --- |
| `src/main/java/com/saas/employeefinance/evidence/EvidenceQuarantine.java` | `98b5a9c657e9dfdb7356eeb4a2f04429eb90a16bdbe7eca02f6402d194df1cf6` |
| `src/main/java/com/saas/employeefinance/evidence/EvidenceService.java` | `2d7cee9e4420c7bbd227102cf7372a9d3ae1563bb9e0790a6aba09bff6c6d78f` |
| `src/main/java/com/saas/employeefinance/audit/RequestTraceFilter.java` | `e885e0a2e3e5f3bc0a08d9fbeba8b534c1b8901e38e1cd5ee9799ed0e714192c` |
| `src/main/java/com/saas/employeefinance/config/SecurityConfig.java` | `fb0f6e81e242a271b2f4939202114d7c6479b2d2bb820bc5aaf0c917d6d318f2` |
| `src/test/java/com/saas/employeefinance/evidence/EvidenceQuarantineAuthorizationTest.java` | `b0f25d53450c2e4c516fad8bb8e703e2a07bc86cd582e70542383559c9aa0ee0` |
| `V1__foundation_marker.sql` | `4f0dcac23ccf8a824cd8d9502c6cfae43f994634d396480a15d8a213cb8334dd` |
| `V2__shared_financial_controls.sql` | `0b0ed8d01176dce7c9594b09dca6421135adce3f1ba9380de624c3a61436a609` |
| `V3__case_sensitive_control_identifiers.sql` | `17984f693a9d55ca6979cd92736d83eafb91c861d1afce7e7566f56f6877392f` |
| `/tmp/efs-remediation-01-focused.log` | `2b54cc8cd44407a2365b3a9cfc474b8d264b61c9c5603c528b0be592707bb2d1` |
| `/tmp/efs-remediation-01-full.log` | `9a3c8360c6d2f1a2a046fbf9c70e6d6f62eb0c017532c818f5e8533f2cdd6cd5` |
| `.private/flyway-verification.2jJ1EgsG` | `146dfbed51244a194adf782fd4a0d752dcd7d7caaa24a7bf743fa42150c05a12` |
| `.private/service-tests.log` | `939983feda66442fd2507fd6feff8b9b6b9efbb3f35d71aa7f585425e71dc06c` |
| `.private/restore-tests.log` | `aada53490f9b6c57f906351f8ffa4eb0029e16d3ce2c0ec913405aef0786bde5` |

Migration basenames above are under `src/main/resources/db/migration/`; private evidence paths are under `docker/mysql-acceptance/`. Do not publish credentials, tokens or raw backups when archiving; none is reproduced here. File hashes do not certify the current database or resolve historical artifact custody.

**ACCEPT WITH CONDITIONS — scoped remediation only:** recognize the guarded quarantine caller path and normal denied-request snapshot fix as supported source/Java improvements; retain the explicit MySQL/edge-case evidence conditions, R02-01 and the trusted-caller qualification. Do not issue an unconditional TI-01/TI-02 acceptance or full tenant-isolation approval from this report. The four outstanding verification areas remain open, and missing evidence is neither an executed failure nor a pass. Further work requires separate authorization and the dependencies listed above.

Only this report was created. No implementation, test, configuration, existing documentation, migration, privileges, retained data or infrastructure was changed. No new test execution is claimed. Existing records remain intact, including all D-A through D-F business decisions and pending ratification.

**T1 remains open. M1 remains open. M2 remains unauthorized.**
