# EFS M1 Review 03 — identity encoding and quarantine persistence

> **Governance reconciliation, 17 December 2026.** Named authority, institutional sign-off, mandate and external ratification fields below are historical and non-operative as EFS approval stages. The [current governance](m1-review-governance-model.md#current-governance--17-december-2026) applies. Preserve all recorded Business Owner decisions, substantive evidence requirements, operational controls and applicable execution boundaries.

Review date: **15 December 2026**, Africa/Addis_Ababa (UTC+03:00). Workspace: `/home/server/fms-saas/employee-finance-service`.

## 1. Scope, provenance and executive conclusions

**Encoding recommendation: ACCEPT WITH CONDITIONS, for the producer-side encoding remediation only.** Source analysis supports injectivity, exact UTF-16 preservation and the stated per-code-unit expansion bound. Retained execution corroborates the reported **18 focused / 65 full-suite tests passing**. This does not verify an external consumer, absolute log-size safety, collection without truncation, or the complete M1 failure-tracing contract.

**Separate TI-01 persistence conclusion: NOT VERIFIED on MySQL for the remediated path; partially verified by source/H2 evidence.** The original raw-identifier authorization defect is addressed, but historical MySQL successes predate the guarded UPDATE/subquery/row-count checks. They cannot establish current quarantine persistence, repeat behavior or concurrency under runtime grants. This remains an acceptance evidence blocker, not an executed failing test.

Codex authored the preceding remediations and Review 02. This assessment challenges those designs and evidence afresh, but does **not** provide separate human/institutional independence or approve Codex's own implementation. Its requested recommendation is a scoped evidence-review conclusion for independent advisory challenge and the Business Owner's formal decision. No Technical, Security or Infrastructure Authority approval is inferred. The [governance model](m1-review-governance-model.md), especially lines 19–56, and [decision log](planning-decision-log.md), lines 412–422, retain that distinction.

No CRITICAL/HIGH vulnerability or reachable authentication/tenant-isolation bypass was established. Absence of a demonstrated exploit is not proof that no vulnerability exists. No test, Java/Maven process, MySQL/Docker/helper command, infrastructure probe, migration or Git command was run. Only existing source, configuration, documents and evidence files were read; only this requested report was created. Existing reports, logs, retained data and implementation remain unchanged. No backup contents, credentials or tokens are reproduced.

Evidence labels:

- **Inspected fact:** directly observed code, assertions, configuration or retained artifact contents.
- **Retained execution:** an earlier result corroborated by existing log/XML; not a new run in Review 03.
- **Code inference:** derived from the inspected code and stated preconditions, without executing a new probe.
- **Unverified:** no sufficient execution, external configuration, decision or operational evidence was found.

The retained Java reports identify OpenJDK **21.0.13.1**, `/usr/lib/jvm/java-21-openjdk-amd64`; wrapper configuration selects Maven **3.9.6**. No current runtime/version/health check was performed. Local logs and manifests are mutable evidence, not a signed release archive or established chain of custody.

## 2. Inspected files, requirements and call paths

Applicable instructions inspected: `/home/server/fms-saas/AGENTS.md`, repository `AGENTS.md`, `MEMORY.md`, `PROGRESS.md`, `HANDOFF.md`. Repository inventory found no nested AGENTS file. Read the original Gate 0–4/stopping rules in `docs/implementation-plan.md:39–67`, relevant acceptance rows/D-B in `docs/m1-acceptance-scope-decision-matrix.md:66–81,128–156`, and the governance decision above. Historical memory/report statements are read in chronological context, not substituted for later source/evidence.

The relevant mandatory portions are M1-05 tenant isolation, M1-06 runtime grants, M1-07 trusted context, M1-09 safe attributable failure tracing and M1-15/16 evidence integrity/ownership. M1-19 assembled startup is an explicit test proposal awaiting ratification; no prior authorization is invented. Approved D-B separates local JWT validation from real issuer/membership/gateway production integration. M1-28 monitoring and operational collection are separate production prerequisites; scope must not be silently changed to resolve missing evidence.

Java paths below are relative to `src/main/java/com/saas/employeefinance/` or `src/test/java/com/saas/employeefinance/` as indicated. Basename/line references elsewhere in this report resolve through this register.

| Root | Exact file(s) / inspected locations | Review use |
| --- | --- | --- |
| Main Java | `audit/RequestTraceFilter.java:20–86` | Capture/encoding/emission/cleanup, correlation and logger-failure boundary |
| Main Java | `config/SecurityConfig.java:28–71`; `security/ActiveTenantClaims.java:18–32`; `security/TenantSecurityContext.java:8–29`; `control/ControlGuard.java:18–44` | JWT conversion, accepted identity domain, exact-principal service guard |
| Main Java | `evidence/EvidenceQuarantine.java:13–35`; `evidence/EvidenceService.java:28–116`; `control/DomainAccessPolicy.java:6–10` | Integrity diagnosis, owner/reference checks and independent mutation |
| Main Java | `audit/AuditService.java:24–47`; tenant/guard/transaction SQL in `policy/PolicyService.java:35–137`, `control/IdempotencyService.java:19–38`, `correction/CorrectionService.java:18–32` | Business-audit separation and related persistence boundaries |
| Test Java | `control/RequestTraceFilterTest.java:18–152`; `security/TenantRequestIsolationTest.java:30–244` | All encoder/failure tests, signed HTTP cases, field parser, fixture and cleanup limitations |
| Test Java | `evidence/EvidenceQuarantineAuthorizationTest.java:28–125`; `control/ControlServicesTest.java` relevant role/context/rollback/lifecycle assertions; `mysql/MySqlAcceptanceIT.java:27–145`; `config/SecurityConfigTest.java:24–37` | Existing H2, MySQL harness and error-response coverage |
| Resources/build | `src/main/resources/application.yml:1–54`; `src/test/resources/application-test.yml:1–10`; `.mvn/wrapper/maven-wrapper.properties` | Configured database/profile, absence of an explicit actor-size/collector contract, wrapper identity |
| SQL | `src/main/resources/db/migration/V1__foundation_marker.sql`; `V2__shared_financial_controls.sql:48–70` and shared-key declarations; `V3__case_sensitive_control_identifiers.sql:1–32` | Migration identity, evidence composite keys/FKs and binary collations |
| Local harness/documentation | `docker/mysql-acceptance/README.md`, especially lines 18–36; `docker/mysql-acceptance/local.py:104–124`; `docker/mysql-acceptance/compose.yaml` logging-consumer search; `README.md` active-tenant and acceptance sections | Retained target/grant/test conventions; read only, not executed |
| Review/acceptance records | `docs/m1-evidence-review-01-tenant-isolation.md`; `docs/m1-evidence-review-02-tenant-isolation.md`; `docs/m1-acceptance-report.md`, especially lines 64–120 | Original findings, existing limits and historical execution claims |
| Execution artifacts | `/tmp/efs-actor-encoding-focused.log`; `/tmp/efs-actor-encoding-focused-final.log`; `/tmp/efs-actor-encoding-full.log`; eight `target/surefire-reports/TEST-*.xml`; three private MySQL logs listed in §6 | Corroborated outcomes and exact fingerprints |

Source searches covered record/marker references, decoder/parser names, logging/aggregation configuration, custom ThreadLocals/executors/controllers, and quarantine callers. They found no production consumer of denied-request records, no tenant-facing business controller, no implemented asynchronous business path, and one production `quarantine.mark` call (`EvidenceService.java:101`). This is a repository finding, not an inventory of external services.

### Observed paths

1. Outer `RequestTraceFilter` creates a request UUID and bounded correlation hint → bearer authentication validates JWT → `SecurityConfig` creates authenticated immutable context → capture filter, placed after bearer authentication, checks that principal and stores **encoded** actor/tenant in a private request snapshot → route denial/security cleanup → outer filter emits safe fields plus marker for status ≥400, then removes the snapshot. Request hints do not supply trusted actor/tenant.
2. The encoded snapshot feeds only the operational logger. The original principal remains unchanged; `AuditService.recordOutcome` inserts original context identity into tenant-scoped audit rows. The encoder is not called by the successful financial-control audit path.
3. `EvidenceService.retrieve` guards principal/role, domain owner and active tenant reference → reads same-tenant available metadata/content → healthy bytes/hash produce an access audit and return, or integrity failure invokes private `quarantine(...)` → package-private `EvidenceQuarantine.mark` repeats authorization and runs guarded UPDATE in `REQUIRES_NEW` → integrity exception. No business HTTP route currently assembles this with path 1.
4. MySQL acceptance manually installs synthetic principals and proxies services; it does not authenticate signed HTTP requests or prove trusted membership issuance.

## 3. Part A — encoding correctness and test quality

### Accepted input domain and injectivity

**Inspected fact:** `ActiveTenantClaims.java:22–23` accepts a nonblank string subject with no explicit EFS length cap, and a tenant matching `[A-Za-z0-9][A-Za-z0-9._-]{0,127}`. Actual trusted bearer contexts are constructed only after token validation. The service guard additionally binds a passed context to the identical authenticated principal, but is not cryptographic protection against arbitrary privileged JVM code replacing that principal.

The encoder operates on Java UTF-16 code-unit strings; its defensive domain is broader than valid JWT tenant syntax. `RequestTraceFilter.java:51–63` emits:

- Literal ASCII letters, digits and `._:@-`.
- For every other code unit, a backslash, `u`, and exactly four lowercase hexadecimal digits representing that code unit.
- For the exact trusted string `unavailable`, the first `u` is escaped; the other characters remain literal. The unencoded marker is used only when the trusted snapshot is absent.

**Code proof/inference:** the literal alphabet excludes backslash. Reading a literal consumes one code unit; reading backslash consumes exactly one six-character escape and reconstructs exactly one code unit. Consequently, the normal encoding has a unique left inverse. The reserved `unavailable` spelling also has that inverse and cannot collide with a different raw value: a literal source backslash is itself escaped. Thus the encoder is injective over Java strings, including the accepted identifier subset, whenever it completes and its output is preserved. It performs no Unicode normalization, case folding, hashing or truncation.

Examples below show field text, not Java/JSON string literals:

| Original identity | Emitted field value | Consequence |
| --- | --- | --- |
| `actor-1` | `actor-1` | Ordinary representation preserved |
| `a`, actual LF, `b` | `a\u000ab` | No physical newline |
| Literal characters `a\u000ab` | `a\u005cu000ab` | Distinct from the LF identity |
| `reader tenant=B` | `reader\u0020tenant\u003dB` | Cannot introduce another whitespace-delimited field |
| Trusted `unavailable` | `\u0075navailable` | Distinct from raw unavailable attribution |
| Literal characters `\u0075navailable` | `\u005cu0075navailable` | Distinct from both previous cases |
| U+1F600 supplementary character | `\ud83d\ude00` | Two code units, twelve ASCII output characters |
| Isolated high surrogate U+D800 | `\ud800` | Encoder preserves code unit without UTF-8 replacement |

The proof is about the encoder's exact output, not every possible parser or renderer. Reinterpreting/normalizing the decoded identifier can still destroy identity distinctions; §4 identifies the consumer preconditions.

### Escaping, boundaries, correlation and failure behavior

| Required property | Evidence / conclusion |
| --- | --- |
| Delimiters, CR/LF, backslash, literal escape and field-like text | All whitespace, equals, quotes, backslash, percent signs and non-ASCII code units are escaped. Output is ASCII without CR/LF or spaces/equals inside identity values. Tests at `RequestTraceFilterTest:80–101` cover collision pairs, CR, tab, quotes, bidi/line separators, combining text and surrogates; HTTP test `TenantRequestIsolationTest:184–215` asserts actual log fields and unchanged principal. **Supported at producer boundary.** |
| Supplementary/malformed UTF-16 | Each `char` is represented separately; paired and isolated surrogates survive a single code-unit decoder. The tests explicitly include supplementary/isolated-surrogate strings and a sequence containing all 65,536 code units. Those tests install synthetic principal strings; they do **not** prove that the real upstream JSON/JWT stack accepts malformed surrogate input. The validator has no explicit surrogate rule; actual transport handling remains unverified. No new acceptance rule is invented. |
| Trusted versus unavailable | `TenantRequestIsolationTest:218–228` signs both actor and tenant as `unavailable`, checks escaped values, then checks anonymous raw markers. Existing tests cover missing/invalid tokens; `RequestTraceFilterTest:63–77` checks a non-EFS authenticated principal with forged request hints. Trust availability must be classified on the **raw field before decoding**. |
| Marker mandatory in current producer | `RequestTraceFilter.java:66` appends `identityEncoding=efs-u16-v1` unconditionally to every event emitted by its current base implementation, including unavailable identities. The test parser `TenantRequestIsolationTest:171–181` requires the marker and exactly six unique fields. Logger failure can mean no event; this is not a delivery guarantee. |
| No extra parsed fields | Signed adversarial-subject test checks a strict flat-field parse, expected tenant/actor/correlation/request UUID and marker; token/private claim/request tenant hints are absent. This demonstrates current records for the tested cases, not every external parser. |
| Correlation | Request UUID is generated locally; correlation is a request hint constrained to `[A-Za-z0-9._:-]{1,128}`, otherwise UUID. It is not an authenticated identity. Its raw alphabet contains no field separator/equals/backslash; it is not run through the identity decoder. HTTP tests match exact correlation/request values, and sequential requests get distinct UUIDs. |
| Logging failure | New captured-identity failure test `RequestTraceFilterTest:104–115` and retained tests 125–138 assert original 403 and/or identical original ServletException when `logDenied` throws RuntimeException; context is cleared. This does not guarantee recovery from VM errors or prove collector durability. Encoding happens earlier, outside this catch. |
| Successful audit semantics | `AuditService.java:24–47` still writes original context identity, not encoded snapshot text; RequestTraceFilter performs no business JDBC/audit write. Current hashes match the pre-encoding manifest for AuditService, SecurityConfig, EvidenceService and other unchanged files. No encoding/audit migration exists or is needed. This is source/history corroboration, not new comprehensive HTTP-to-database execution. |

The existing filter still logs only when the response status is ≥400 at its `finally` block. A later container error mapping or asynchronous dispatch is not proven by tests that set 403 before throwing. This is the earlier error-tracing gap, not a new consequence of escaping.

### Exact expansion bound and truncation qualification

Let **N** be `value.length()` in UTF-16 code units and **K** the number of units escaped, counting the reserved first `u` when applicable. The loop appends one or six characters per input unit, so:

`encodedLength = N + 5K`, with `0 ≤ K ≤ N`; hence **encodedLength ≤ 6N**.

The claimed bound is correct for a successfully returned identity field. It is not six per Unicode code point: a supplementary character has two units and can take twelve output characters. Since output is ASCII, its field byte count under UTF-8 equals this character count. The bound excludes the logging prefix, status, correlation, request UUID, other identity field and marker. For the accepted JWT tenant alphabet all characters are literal except the reserved value; a 128-character valid tenant is literal, while `unavailable` is 11 input units and 16 output characters, so accepted tenant output remains at most 128 characters. Arbitrary internal fixture tenants are outside that strict token domain and use the general 6N bound.

**Unverified end-to-end limitation:** there is no explicit actor-length cap in EFS claims validation, and no approved collector/field/line-size limit or truncation behavior in the inspected repository. Removing the old >255-character digest made encoding reversible but removed that local output cap. JVM string/memory limits and HTTP infrastructure limits are not an approved end-to-end log-size contract. A very long accepted actor can expand the line; encoding resource failure is not caught by the later logger RuntimeException guard. No production exhaustion/DoS or truncation was demonstrated.

The all-code-unit test captures parameters through an overridden logger; it does **not** send its large value through console storage or aggregation. The signed long-actor HTTP test uses 306 ordinary ASCII characters and tests the old digest alias, not worst-case escaped expansion. A collector that truncates a line can lose part of actor or the trailing marker; a truncation ending between escapes can be detected by a strict parser, while one ending on a token boundary may look like a different shorter identifier unless record completeness is enforced. Therefore **“log truncation cannot silently destroy identity boundaries” is not verified**. See R03-01; do not claim the mathematical bound proves pipeline safety.

### Retained test execution and quality assessment

No tests were rerun. Inspected records:

| Artifact | Corroborated result |
| --- | --- |
| `/tmp/efs-actor-encoding-focused.log:32,63–87` | Initial intermediate run: **17 tests**, 0 failures/errors/skips; BUILD SUCCESS, 21.401s; finished 2026-12-15 10:03:48 +03:00. These diagnostic records predate the marker addition. |
| `/tmp/efs-actor-encoding-focused-final.log:32,63–87` | Final focused run: **18 tests**, 0 failures/errors/skips; BUILD SUCCESS, 21.833s; finished 10:05:04 +03:00. Marker and distinct LF/literal records are visible at lines 63,73–75. |
| `/tmp/efs-actor-encoding-full.log:68–164`; eight current Surefire XML files | Full run: **65 tests**, 0 failures/errors/skips; BUILD SUCCESS, 26.060s; finished 10:05:52 +03:00. Relevant log records at 136–148 show marker, raw unavailable and escaped identities. |

Full-run breakdown: RequestTraceFilter **8**, TenantRequestIsolation **10**, EvidenceQuarantineAuthorization **8**, ControlServices **8**, ActiveTenantSecurity **24**, KeycloakConfiguration **4**, SecurityConfig **2**, application context **1**. MySqlAcceptanceIT is not selected by the normal suite. Focused 18 are a subset of the full 65, not additional independent MySQL passes.

Reported commands are `./mvnw -B -Dtest=RequestTraceFilterTest,TenantRequestIsolationTest test` and `./mvnw -B clean test` under Java 21. XML corroborates the Java home/version; wrapper properties identify Maven 3.9.6. The Java/Maven precheck output belongs to the preceding task's conversation, not a new Review 03 execution.

Assertions are substantive: exact collision pairs, round-trip preservation, strict field counts/uniqueness, unchanged authenticated identity, unavailable cases, correlation and original-denial preservation. The injectivity conclusion rests on the code proof as well as tests, not test count. Limitations include no production consumer/decoder, no unknown-marker/truncation/multi-layer decode consumer tests, no large worst-case HTTP-to-sink test, shared sequential Spring filter/appender instrumentation, and no malformed-surrogate JWT transport case. A test-only inverse decoder is useful evidence of reversibility; its existence is not a deployed consumer contract.

## 4. Part B — consumption and compatibility

**Inspected fact:** repository searches found the producer, the test `denialFields` parser and the test-only `decodeIdentifier`; no production aggregation, export, search, alerting or decoder implementation consumes these messages. No application logging configuration establishes a custom sink/parser/maximum line length. Existing console/logback output and test appenders are observed consumers of formatted text; there is no demonstrated external collector contract. Absence of repository code does not prove no external consumer exists.

The current producer contract can be derived from source; it is not evidence of an externally approved implementation:

1. Preserve the exact message through its transport representation. For an outer JSON envelope, first recover the exact message using that transport's normal decoding; do not globally interpret identity escapes at that stage.
2. Parse the record/field boundaries **before** decoding values. Current event text has event name plus six unique fields: status, requestId, correlationId, tenant, actor and identityEncoding. Validate the expected marker for this grammar and record completeness. Neither hints nor decoded text can add fields.
3. Check each raw identity value for exact, case-sensitive `unavailable`. Preserve availability separately from the decoded string; decoded trusted `unavailable` is still a trusted identifier, not absence.
4. Decode only trusted actor/tenant fields once using the fixed-width code-unit grammar, then treat their resulting values as opaque. Do not parse fields again, normalize Unicode, fold case, treat `sha256:` as a digest type, or decode correlation as identity.
5. Do not apply that inverse to arbitrary legacy/unknown-format records. Preserve their uncertainty and source/version provenance. Do not turn malformed, duplicate-field or truncated data into a fabricated identity. Rendering decoded identifiers into another flat log/export requires appropriate escaping at that new boundary.

**Double-decoding counterexample (code inference, no external consumer tested):** raw `a\u005cu000ab` decodes once to the literal identity `a\u000ab`; a second generic Unicode-unescape pass changes it to an actual-LF identity. Decode-first field splitting similarly reintroduces spaces/equals into adversarial actor text. These would violate the producer contract; no in-repository production consumer performing either mistake was found.

**Legacy qualification:** current complete records carry the marker, but the marker alone does not authenticate their era/provenance. Before the fix, a valid subject `actor-1 identityEncoding=efs-u16-v1` could place an apparent marker after actor in the old flat format. That is a code-derived legacy ambiguity, not evidence such an identity exists in retained data. Also, the inspected initial 17-test log contains the corrected encoding without a marker, while the final run includes the marker. These are intermediate diagnostic artifacts, not evidence of a deployment. Thus neither apparent marker presence nor absence alone is a sufficient universal historical classifier. Historical ambiguous records cannot be repaired by applying the new decoder.

Compatibility impacts are explicit: normal identifier text and the existing five data fields remain; a sixth format field is added; formerly literal delimiters/backslashes/non-ASCII, the trusted reserved value and formerly hashed long subjects have different representations. Strict old field-count parsers, raw actor searches, digest-based correlation, search normalizers, exports and alert rules could require adaptation. **No such production parser was identified or tested.**

**Required owner/infrastructure/security decision:** identify actual consumers and responsible roles; record whether any consumer interoperability is within standalone M1 scope or is an activation prerequisite under production monitoring. Approve the format/cutover/provenance and decoder/availability/completeness expectations, determine real input/output limits and evidence needed, then authorize tests against the actual pipeline. No consumer identity, threshold, rollout date, retention value or approval is supplied by this report. If M1 accepts only producer-side records, that boundary needs explicit disposition; external interoperability must still be verified before relying on it in production.

## 5. Part C — quarantine SQL, authorization and persistence

### Current SQL and trust boundary

`EvidenceQuarantine.java:26–33` performs the following parameterized mutation after exact-principal/read-role checks and input validation:

```sql
UPDATE evidence_metadata
SET state='QUARANTINED'
WHERE tenant_id=? AND evidence_id=?
  AND EXISTS (
    SELECT 1 FROM evidence_reference r
    WHERE r.tenant_id=? AND r.evidence_id=?
      AND r.domain_code=? AND r.resource_id=?
      AND r.detached_at IS NULL
  )
```

Both tenant parameters and both evidence parameters are the same context tenant and evidence ID. The target predicate and subquery are therefore tied to the same tenant/evidence through bound values, even without a correlated target-table alias. Domain and resource must match the active reference; the default-deny `DomainAccessPolicy.evidence` must additionally approve inside the transaction. SQL is not proof of real domain ownership by itself. Principal/role checks precede mutation; a separately constructed argument fails identity binding. Same-package code already controlling authenticated state/JDBC is a different trust boundary, not prevented by Java visibility.

| Behavior | Current evidence and exact missing verification |
| --- | --- |
| Tenant/evidence/owner separation | Source includes target and reference tenant/evidence plus exact domain/resource and detached-at predicates. New H2 tests reject no auth, forged argument, wrong role/provider, foreign tenant, wrong resource and detached reference without unauthorized state change. Missing MySQL fixtures include equal evidence IDs in different tenants, tenant-a/tenant-A, wrong-domain/same-resource and selective actor ownership. |
| Independent persistence | TransactionTemplate explicitly uses `REQUIRES_NEW` (`EvidenceQuarantine:19–23`). Retrieve retains `@Transactional(noRollbackFor=IntegrityException.class)`. Proxied H2 test at 109–116 shows quarantine survives an outer caller rollback, repeat retrieval fails, corrupt bytes remain and no successful access audit is created. This is not current MySQL proof. |
| Missing content | Retrieve checks role/owner/active reference first, then joins available metadata/content. A missing BLOB with valid metadata/reference leads to quarantine; the H2 test at 118–124 verifies it. Missing metadata/no reference should deny rather than create records; no dedicated current MySQL test proves the zero-update branch. |
| Corrupt content | Size or hash mismatch calls the guarded helper before access-audit/return. The tests use short altered bytes and assert persistent quarantine. Same-length hash-only corruption and actual BLOB/transaction behavior under current MySQL grants remain unverified. |
| Already quarantined | Available-state SELECT returns no row, so the existing helper is called again with `MISSING_CONTENT`, even if the bytes still exist. It issues the same quarantine assignment and requires an update count of one. H2 repeat denial is asserted. MySQL/Connector-J no-op row-count behavior and repeated/concurrent-reader outcomes must be recorded for approved connection settings; no current MySQL result establishes the intended IntegrityException instead of a zero-count AccessDeniedException or another failure. The diagnostic code conflates unavailable state and missing bytes; this predates the encoding fix. |
| Lifecycle boundary | Helper authorizes actor/role/domain/reference but does not inspect content or restrict prior metadata state. The only production caller diagnoses integrity first. Direct healthy-data quarantine by an otherwise authorized same-package caller remains the R02-02 trusted-caller limitation; no new role/state graph is assumed. No operation makes quarantined evidence available again. |
| Concurrent updates/detachment | The active-reference predicate is in the UPDATE itself, reducing reliance on the earlier reference count. The provider check remains separate; exact MySQL locks, visibility of concurrently detached/attached references, concurrent quarantines, committed versus uncommitted owning state, lock waits/deadlocks and nested-connection needs are not tested. Do not infer transaction serialization or instantaneous ownership revocation from a sequential H2 result. |
| Case-sensitive identifiers | V3 converts metadata/content/reference tables to `utf8mb4_bin` and rebuilds tenant-inclusive FKs. SQL does not lower/normalize identifiers. Historical schema/fixture evidence supports that design; H2 loads V2 alone. Current guarded SQL still requires a real-MySQL same-case/case-distinct fixture run. Live schema metadata was not queried. |

The independent transaction may observe committed ownership/reference state differently from an outer transaction's uncommitted changes, and may contend on rows the outer transaction holds. These are test obligations, not confirmed deadlocks or authorization failures. No automatic retry, grant expansion, migration repair or new lock scheme is authorized here.

### Runtime privileges

For this currently implemented read/quarantine path, source requires SELECT of metadata/content/references, UPDATE of metadata state, and INSERT into audit on a **successful** read. The owner hook currently denies without additional SQL; future domain implementations may introduce their own scoped reads. No schema DDL, history writes, evidence-content modification, audit mutation or migration credential is required by the shown quarantine SQL.

`local.py:104–111` documents broader table grants needed by the service as a whole: SELECT/INSERT on append-oriented tables; SELECT/INSERT/UPDATE on metadata/references/drafts/idempotency; database-scoped LOCK TABLES on migrated fixtures. Those broader grants cannot be justified solely by this path. The guarded query appears compatible with documented SELECT/UPDATE access, but no fresh CURRENT_USER/SHOW GRANTS or permission-specific current-path execution exists. Do not claim the account has *only* the minimal privileges required for quarantine. D-E's actual runtime locking dependency/alternatives review remains unresolved; this UPDATE is not new justification for LOCK TABLES or migration authority.

## 6. MySQL evidence applicability and exact verification boundary

The [acceptance report](m1-acceptance-report.md), lines 73–120, records historical isolated MySQL **8.4.13**, UUID `c5c0b6cd-f797-11f1-a785-9e06599c232c`, loopback/TLS, separate accounts, V1–V3, FK/case/race/grant checks and local backup/restore. This is not a current environment identity or availability assertion.

| Retained artifact | Directly inspected evidence | Applicability |
| --- | --- | --- |
| `docker/mysql-acceptance/.private/flyway-verification.2jJ1EgsG:2–15` | Four target/version/UUID lines; clean/repeat history, drift rejection, managed/unmanaged/sentinel and retained partial failure PASS records | Historical migration scenarios remain relevant to unchanged migration bytes. Short summary does not itself contain every raw TLS/grant/collation observation. |
| `.private/service-tests.log:27–42` | **3 passed**, 0 failures/errors/skips, class 6.946s; Maven finished 14 December 2026 11:31:56 +03:00; integrity warnings, same-tenant concurrency and nine-FK summaries | Prior services/schema/grant scenarios, not guarded-quarantine SQL execution after remediation |
| `.private/restore-tests.log:27–38` | **1 passed**, 0 failures/errors/skips, class 2.617s; finished 14 December 2026 15:30:44 +03:00 | Historical restored service reads; not assembled application startup or a new backup/restore run |

V1–V3 fingerprints still match acceptance-report lines 68–70. EvidenceQuarantine/EvidenceService fingerprints match Review 02's remediated source. An inspected local pre-encoding manifest shows exactly three later changes: RequestTraceFilter and the two encoder-related test classes. Therefore the encoding task did not change quarantine, security configuration, audit persistence or migrations. That manifest is local corroboration, not an immutable historic MySQL build manifest.

Unchanged migration/FK/grant-denial and prior backup/restore evidence is retained as **bounded historical evidence**; it is not invalidated merely by a log encoder change. Prior read-only policy/evidence successes and same-tenant races likewise remain historical for the tested artifacts/scenarios, with custody limitations. Conversely, no amount of unchanged schema evidence proves the **new** helper's authorization/subquery/row-count/concurrency behavior on MySQL. MySqlAcceptanceIT's constructor now references the guarded helper, but source presence/compilation does not mean it was executed. Default 65-test verification excludes this IT.

A separately authorized run must verify the identified disposable target/TLS/runtime identity, use approved isolated fixtures that preserve retained evidence, and cover:

1. Positive guarded corruption and missing-BLOB handling; healthy reads remain exact; same-length digest corruption; no successful access audit on failure.
2. Exact-principal/role/domain/reference denials, nonexistent evidence, inactive references, shared local IDs across tenants/case variants; no unauthorized state/audit changes.
3. Independent commit after outer rollback; repeat quarantine; simultaneous corrupt readers and reference/ownership changes, recording final rows, row counts, errors and transaction outcomes under actual isolation/driver settings.
4. Required operations under documented runtime grants, denial of immutable audit/policy/history/schema mutation, and separate migration credentials; preserve D-E pending review.

Existing `MySqlAcceptanceIT:88–94` deliberately corrupts/deletes bytes; `123–135` attempts FK-negative writes; restored reads at 139–144 append access audit events. The verifier expects initial fixtures and intentionally changes migration history/objects. Neither may be run casually against retained fixtures. No such command, connection or data change occurred here; no new infrastructure is authorized by this plan.

## 7. Part D — remaining tenant-isolation gap register

Severity below distinguishes incomplete evidence from demonstrated vulnerability. T1 scope/evidence ratification is separate from M1 implementation/testing completion.

| Gap / severity | Evidence and status | Dependencies / accountable roles | T1 / M1 / production impact |
| --- | --- | --- | --- |
| Concurrent mixed-tenant verification — **MEDIUM, evidence gap** | HTTP cases remain sequential; same-tenant MySQL barrier races with manual principals do not exercise concurrent signed A/B identities or worker reuse. No current leak demonstrated. | Owner-authorized concurrency-safe HTTP harness, signed tenant-a/tenant-A fixtures, isolated persistence where applicable; technical/security review. Shared observer/appender cannot simply be counted as concurrent proof. | Mandatory tenant/context evidence incomplete for M1; T1 must retain explicit method/sufficiency disposition. Not remedied by encoding tests. |
| Assembled HTTP-to-MySQL — **MEDIUM, evidence gap** | H2/MockMvc security suite and separate manual-proxy MySQL IT do not form one authenticated persistence path. No business HTTP endpoint exists. Normal-profile MySQL startup also lacks execution evidence. | Agreed test-only boundary and explicit authorization; verified disposable DB/runtime/TLS; technical/security/infrastructure review. No permissive production endpoint or fake issuer. | Cross-boundary isolation evidence remains open. M1-19 smoke criterion specifically needs T1 ratification; do not silently claim it passed or invent prior approval. |
| Broader negative authorization — **MEDIUM, evidence gap** | Quarantine negatives are substantial; no complete per-entry-point missing/forged/roleless/wrong-role/cross-tenant/state-preservation matrix. Valid-state maker checks and complete owner/lifecycle cases remain partial. | Separately authorized tests and valid lifecycle/owner fixtures using existing roles; technical/security review and BO scope decisions as applicable. | Blocks complete mandatory authorization acceptance; T1 evidence sufficiency/disposition remains open. |
| Error-disclosure testing — **MEDIUM, evidence gap** | Producer fields/selected private-claim exclusion and health detail suppression are asserted. Full denied/error response bodies/headers, authentication challenges, SQL/integrity exceptions and error/async redispatch are not comprehensively tested. Logger failure tests pre-set 403. No sensitive response disclosure demonstrated. | Approved error contract, test-only fault boundary/injection, captured response/logger assertions; technical/security review. | Complete M1-09/non-disclosure evidence remains open; T1 must retain missing methods/fields. Correct encoder does not resolve all failure tracing. |
| External actor-encoding consumers — **LOW, compatibility/operational evidence gap** | No production parser/collector in repository; marker/inverse/test grammar exist, external truncation/cutover/decoding/search/alerting behavior unverified. | Consumer inventory and owners, reviewed format/provenance/size/completeness expectations, separately authorized real-pipeline verification; BO/security/infrastructure roles. No invented consumer mandate. | T1 needs explicit acceptance-versus-activation boundary. Not automatically a new standalone M1 external integration blocker where no such consumer is in scope, but blocks claiming end-to-end attributable logging and activation of an unverified dependent production consumer. If mandatory M1 consumption is established, it must pass before closure. |
| Current TI-01 MySQL persistence — **MEDIUM, mandatory engine evidence gap** | Guard/H2 rollback/repeat evidence present; no new MySQL execution of changed helper. | Isolated approved target/fixtures, exact runtime identity/grants, scoped fault/concurrency cases in §6; technical/security/infrastructure verification. | M1-05/15/16 current-engine acceptance remains unsatisfied; T1 evidence requirements must retain it. |

TI-05 real issuer/membership/roles/keys/gateway remains a production prerequisite under D-B. TI-06 shared runtime SQL visibility remains an architectural limitation; grants are not per-user row isolation. Neither is resolved by encoding. D-E, evidence custody, capacity, policy/retry/lifecycle gaps, upgrade applicability and other acceptance records retain their existing dispositions; this review does not close or reclassify them.

## 8. New findings and qualifications

### R03-01 — LOW: six-per-unit bound is not a complete output-size/collection guarantee

**Type:** confirmed missing bound/operational evidence, with unverified impact; not a demonstrated DoS, truncation or identity collision in the encoder. Sources: `ActiveTenantClaims:22`, `RequestTraceFilter:51–66`, unit large-string test 96–101 and HTTP long-subject test 231–244. No EFS actor-length maximum or tested external field/line limit is established. Encoding occurs before the eventual logging catch; memory/output amplification and downstream truncation remain possible concerns rather than demonstrated failures. Removing the old hash cap makes these concerns material to compatibility review.

**Impact/mitigations:** partial records could lose attribution or format marker; trusted signed identities, incidental request limits and strict parsing may reduce exposure, but their actual deployed limits/detection are not evidenced. The producer does not silently truncate. The exact 6N bound is verified by inspection and the existing unit assertion, not a production capacity test.

**Follow-up:** inventory actual input/transport/collector limits and prove complete-record behavior with largest supported escaped subjects. If a limit or policy change is needed, obtain authority approval rather than inventing a new claim rule, truncating identity or reintroducing an ambiguous digest. Owner: BO with security/infrastructure/technical review. Retain as an M1-09 evidence/consumer condition; production reliance needs verification. No code change authorized by this report.

### R03-02 — LOW: format marker alone does not prove legacy record provenance

**Type:** code-derived compatibility limitation, not a current-format field injection. Sources: Review 02 R02-01 (old unescaped subject), current `RequestTraceFilter:66`, and retained initial/final logs. Old actor text could imitate the new marker; the initial test artifact demonstrably has corrected unversioned output. Current escaping prevents that injection in new complete records, but cannot authenticate old text or restore lost identity distinctions.

**Follow-up:** owner-reviewed source/version cutover classification and explicit handling of unknown/ambiguous/truncated history. Do not apply the inverse merely because a string contains the marker or treat all missing-marker records as a single known old format. Actual historical impersonation of the marker was not demonstrated. Owner: BO/security/infrastructure consumer roles. This qualifies compatibility/traceability acceptance and does not imply an authentication bypass.

### R03-03 — INFORMATIONAL: decode order is a security-relevant consumer obligation

**Type:** documented integration hazard, no faulty production consumer identified. Sources: encoder grammar and test-only inverse at `RequestTraceFilterTest:43–56`. Double decoding or re-parsing decoded text can reintroduce the original ambiguity; comparing unavailable only after decoding discards trust availability. Proposed decoder/consumer tests must cover these cases and preserve opaque identity/availability. Owner: actual consumer authority once identified. This is not a producer injectivity defect or evidence of a new exploit.

No new confirmed mandatory code defect requiring a fix was established. R02-01 is resolved **at the current producer boundary**; its operational/consumer acceptance remains conditional. R02-02 trusted integrity diagnosis remains visible, and TI-01 persistence verification is still incomplete.

## 9. Prioritized next actions and dependencies

1. **Obtain independent advisory challenge and BO disposition of these scoped conclusions**, preserving separate authority fields and prior implementation involvement. Confirm the M1 producer-versus-consumer boundary and relevant evidence requirements; no AI recommendation is a formal sign-off.
2. **Authorize targeted post-remediation MySQL evidence** using the isolated target/fixture/grant/transaction cases in §6. Preserve retained history/logs/data; do not automatically rerun used migration fixtures, repair history, expand grants or assume DDL rollback. Current engine verification remains the principal TI-01 technical blocker.
3. **Identify consumers and approve their compatibility/size/cutover expectations**, without inventing actor limits or operational targets. Test parse-before-decode, raw unavailable classification, exactly-once inverse, malformed/duplicate/unknown/truncated handling, large escaped fields, actual collection/search/export/alert behavior and original-denial preservation. Any necessary remediation needs a separate narrow authorization.
4. **Authorize separate TI-03/TI-04 verification work**: concurrent signed mixed tenants and thread reuse; agreed assembled test-only HTTP-to-MySQL boundary/normal-profile smoke scope; complete service negative/state-preservation matrix; response/header/log disclosure and exceptional dispatch. Encoding correctness cannot substitute for these tests.
5. **Bind evidence to the accepted artifact and appoint custody**, including fingerprints, runtime/driver/target observations and case-level actual results. Keep local functional recovery evidence, external identity, production monitoring/recovery/business policies and pending scope decisions separate. No new production readiness or M2 authorization follows.

These are recommendations, not implementation or database-execution authorization. No retention value, RPO/RTO, throughput target, identity rule, role or reviewer identity is supplied.

## 10. Evidence fingerprints, scoped recommendation and final status

SHA-256 fingerprints identify the inspected bytes, not a verified live server, signed build or approved archive:

| Artifact | SHA-256 |
| --- | --- |
| `src/main/java/com/saas/employeefinance/audit/RequestTraceFilter.java` | `dbd4d35b0bab4c4c313f1125cabf0d90281752f8853b9273f508bcc0d915804d` |
| `src/test/java/com/saas/employeefinance/control/RequestTraceFilterTest.java` | `2d93915ad20db4ea11cc0258e90b400c411e802229d6cff0016dd8e1f9f78d2b` |
| `src/test/java/com/saas/employeefinance/security/TenantRequestIsolationTest.java` | `8888937667cb517a9fdc8629935e2b7588e22fe0f6c9102c9d17013f20e5647e` |
| `src/main/java/com/saas/employeefinance/evidence/EvidenceQuarantine.java` | `98b5a9c657e9dfdb7356eeb4a2f04429eb90a16bdbe7eca02f6402d194df1cf6` |
| `src/main/java/com/saas/employeefinance/evidence/EvidenceService.java` | `2d7cee9e4420c7bbd227102cf7372a9d3ae1563bb9e0790a6aba09bff6c6d78f` |
| `V1__foundation_marker.sql` | `4f0dcac23ccf8a824cd8d9502c6cfae43f994634d396480a15d8a213cb8334dd` |
| `V2__shared_financial_controls.sql` | `0b0ed8d01176dce7c9594b09dca6421135adce3f1ba9380de624c3a61436a609` |
| `V3__case_sensitive_control_identifiers.sql` | `17984f693a9d55ca6979cd92736d83eafb91c861d1afce7e7566f56f6877392f` |
| `/tmp/efs-actor-encoding-focused-final.log` | `9f961a0a9173c473e8f72e2592f37e8e2fbe27c2325d421fe76944650b0c4020` |
| `/tmp/efs-actor-encoding-full.log` | `317a1a790fe3c59475941e23281bde2f17332bddfd88cdf992ef9d6793aedc86` |
| `.private/flyway-verification.2jJ1EgsG` | `146dfbed51244a194adf782fd4a0d752dcd7d7caaa24a7bf743fa42150c05a12` |
| `.private/service-tests.log` | `939983feda66442fd2507fd6feff8b9b6b9efbb3f35d71aa7f585425e71dc06c` |
| `.private/restore-tests.log` | `aada53490f9b6c57f906351f8ffa4eb0029e16d3ce2c0ec913405aef0786bde5` |

Migration basenames resolve under `src/main/resources/db/migration/`; private paths resolve under `docker/mysql-acceptance/`. Logs/XML were inspected and left intact. Their hashes do not establish custody or a current environment check.

**Encoding: ACCEPT WITH CONDITIONS**, scoped to the correctly encoded producer output and meaningful retained Java regressions. Preserve explicit conditions for consumer decoding/provenance/size/completeness and the broader M1-09 evidence gaps; do not call external interoperability or truncation safety verified.

**TI-01 quarantine persistence: current MySQL acceptance NOT VERIFIED.** Authenticated owner/reference guards and H2 independent-persistence evidence support the design; historical MySQL results cannot close the changed-path engine/concurrency/grant verification gap. No passing MySQL result is invented and no failure is claimed without execution.

Only `docs/m1-evidence-review-03-identity-encoding-and-quarantine.md` was created. No existing source, tests, configuration, migrations, documentation, logs, grants, retained data or infrastructure were changed, and no tests or environment commands were run. Existing D-A–F decisions and all pending approvals remain intact.

**T1 remains open. M1 remains open. M2 remains unauthorized.**
