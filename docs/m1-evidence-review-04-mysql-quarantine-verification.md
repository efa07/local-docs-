# EFS M1 Review 04 — post-remediation MySQL quarantine verification

> **Governance reconciliation, 17 December 2026.** Named authority, institutional sign-off, mandate and external ratification fields below are historical and non-operative as EFS approval stages. The [current governance](m1-review-governance-model.md#current-governance--17-december-2026) applies. Preserve all recorded Business Owner decisions, substantive evidence requirements, operational controls and applicable execution boundaries.

Date: **15 December 2026**, Africa/Addis_Ababa (UTC+03:00). Workspace: `/home/server/fms-saas/employee-finance-service`.

## 1. Conclusion and scope

**BLOCKED — no post-remediation MySQL test was executed.** The documented local MySQL container is stopped, the independent disposable-target inventory file referenced by retained metadata is missing, and no separate writable acceptance target has been established that preserves the retained fixtures. Database execution stopped before any connection or write. This is an environment/readiness outcome, not a failed application test or successful acceptance.

This task addresses only the TI-01 quarantine persistence/authorization/row-count/concurrency/grant gap identified in [Review 03](m1-evidence-review-03-identity-encoding-and-quarantine.md), §§5–7. It does not close that gap, other tenant-isolation findings, T1 or M1. Codex supplies implementation/evidence observations, not independent institutional certification or formal human approval. Prior Codex implementation involvement remains disclosed in Reviews 02/03.

No container was started, restarted, reset, created or removed; no volume was mounted or altered; no database connection, migration, SQL statement, grant change, provisioning, service installation or Git operation was performed. No source or test changes were made. Only this report was created as a repository deliverable. Existing acceptance logs and backup bytes were fingerprinted for preservation; no existing evidence file was overwritten. The sanitized preflight results below are the new evidence record; there is no new test log because tests were not launched.

## 2. Inspection and environment safety verification

Read applicable parent `/home/server/fms-saas/AGENTS.md` and repository `AGENTS.md`, `MEMORY.md`, `PROGRESS.md`, `HANDOFF.md`, relevant implementation-plan Gate 0–4/stopping rules and the planning log. No nested AGENTS file was found. Inspected Reviews 01–03; `docs/m1-acceptance-report.md:64–120`; `docker/mysql-acceptance/README.md`; Compose/helper/client-adapter source; V1–V3; the current quarantine/evidence/audit/context/authorization implementations and both required test classes. Exact implementation references appear in §3.

### Actual preflight commands and observations

Java 21 was selected explicitly. These commands completed with exit 0:

```sh
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
printf 'JAVA_HOME=%s\n' "$JAVA_HOME"
java -version
./mvnw --version
```

Observed `JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64`; OpenJDK **21.0.13.1**, build `21.0.13.1+2-1-24.04.1-Ubuntu`; repository wrapper Apache Maven **3.9.6** using the same JDK. System Maven was not used. No Maven test or migration goal was invoked.

Read-only Docker metadata commands completed with exit 0:

```sh
docker --host unix:///var/run/docker.sock ps --filter label=com.docker.compose.project=efs-m1-acceptance --format '{{.ID}} {{.Names}} {{.Image}} {{.Ports}} {{.Status}}'
docker --host unix:///var/run/docker.sock ps -a --filter label=com.docker.compose.project=efs-m1-acceptance --format '{{.ID}} {{.Names}} {{.Image}} {{.Status}}'
docker --host unix:///var/run/docker.sock volume ls --filter label=com.docker.compose.project=efs-m1-acceptance --format '{{.Name}}'
```

Observed output:

```text
Running project containers: no rows
All project containers:
fc6214287051 efs-m1-acceptance-mysql-1 mysql:8.4 Exited (0) 17 hours ago
Project volume:
efs-m1-acceptance_data
```

The elapsed stop time is the literal Docker observation at preflight, not an independently recorded shutdown date. The volume's existence does not prove its current contents, integrity or server version. No other project's containers, volumes or databases were selected as substitute targets. There was no Docker permission denial to bypass.

Read-only local metadata checks established:

| Check | Actual result / safety interpretation |
| --- | --- |
| `.private` directory, `provisioned`, `uuid`, `inventory-path` | Present; retained provisioning metadata exists |
| `runtime.cnf`, `inspection.cnf`, `migration.cnf`, `ca.pem` | Present; contents/credentials were not printed; presence alone does not prove authentication or TLS |
| Referent of `.private/inventory-path` | Absolute path recorded, but referenced allowlist file **does not exist**; its parent directory also does not exist |
| Historical `.private/uuid` | `c5c0b6cd-f797-11f1-a785-9e06599c232c`; syntactically valid, **not reverified against a running server** |
| `EFS_ACCEPTANCE_URL`, `EFS_ACCEPTANCE_UUID`, runtime/migration password test variables | Unset in this execution environment; no alternate supplied target was used |
| Configured endpoint | Compose/helper document loopback `localhost` / `127.0.0.1`, port **13384**; no live host/port connection was attempted |
| Exact current MySQL patch, current DATABASE()/CURRENT_USER(), TLS session and SHOW GRANTS | **Not observed**; stopped target and absent trusted inventory prevent verified execution |

The first local inventory assertion returned exit 1; a subsequent structured filesystem check confirmed the precise missing file/parent condition. This was a preflight metadata failure, not a JUnit failure. No missing inventory was fabricated or recreated from a live endpoint. The verifier's disposable allowlist and identity protections remain unchanged (`scripts/verify-flyway-mysql.sh:28–33`).

### Why retained targets were not repurposed

The documented fixed schemas are `ef_verify_clean`, `ef_verify_managed`, `ef_verify_unmanaged`, `ef_verify_failure`, `ef_verify_service`, `ef_verify_restore` (`local.py:10`; local README:20). They are migration/sentinel/failure/service/restore evidence fixtures. None is documented as an unused, separately allocated quarantine-verification target. A name containing “clean” does not establish present emptiness or authorization to change retained fixture state.

The task explicitly forbids modifying retained evidence or its underlying retained data, and forbids provisioning/grant changes. Starting the old server would not establish a separate writable target or restore independent inventory authority. No attempt was made to start it, borrow a fixture, create a schema, seed new rows into retained schemas or probe an unidentified listener.

The existing helper is also unsuitable for preserving all evidence automatically: `local.py:119–120` opens old service/restore logs with mode `w`; `run` at lines 11–16 may overwrite `last-command-error.log` on a failure. Therefore `local.py test`, `observations`, `health`, `verify`, backup and provisioning actions were not invoked. Read-only metadata commands above avoid those file-writing failure paths.

## 3. Current application path, SQL, transactions and privileges

### Files/call paths inspected

Java paths are relative to `src/main/java/com/saas/employeefinance/` unless specified:

- `evidence/EvidenceQuarantine.java:19–35`: package-private `mark`, principal/read-role guard, argument validation, owner callback, independent transaction and affected-row check.
- `evidence/EvidenceService.java:65–116`: fixture-relevant upload/attach/detach and guarded retrieve/integrity helper. The only production `quarantine.mark` caller is line 101, reached from retrieve's missing/mismatched-content branches.
- `control/ControlGuard.java:18–37`, `security/TenantSecurityContext.java:8–29`, `control/DomainAccessPolicy.java:6–10`: exact authenticated-principal object binding, existing `EFS_EVIDENCE_READ`, identifier validation and default-deny owner hook.
- `audit/AuditService.java:24–47`: successful-read outcome insert participates in the local transaction; no success event is emitted on the integrity-failure branch.
- `src/test/java/com/saas/employeefinance/evidence/EvidenceQuarantineAuthorizationTest.java:28–125`: H2 fixtures, proxies, denial/state assertions, outer rollback/repeat/missing-content tests.
- `src/test/java/com/saas/employeefinance/mysql/MySqlAcceptanceIT.java:27–145`: fixed local TLS target checks, runtime/migration credentials, manual principals/proxies, historical integrity/grant/concurrency/FK/restore scenarios.
- SQL: `V1__foundation_marker.sql`; `V2__shared_financial_controls.sql:48–70` evidence keys/FKs; `V3__case_sensitive_control_identifiers.sql:1–32` binary collation and rebuilt relationships.

Path: authenticated internal retrieve → principal/read-role check → owner check → same-tenant active-reference check → available-state metadata/BLOB read → compare stored size/SHA-256 → independent guarded quarantine on failure → sanitized integrity exception. Missing/forged argument context must not become a tenant selector. Default production ownership denies; synthetic providers in tests do not approve real domain permissions.

### Exact relevant SQL

The following current statements were inspected, **not executed**. Parameters are bound, not interpolated from request data.

Active-reference check (`EvidenceService:109`):

```sql
SELECT COUNT(*) FROM evidence_reference
WHERE tenant_id=? AND evidence_id=? AND domain_code=? AND resource_id=?
  AND detached_at IS NULL
```

Available content read (`EvidenceService:111`):

```sql
SELECT m.content_type,m.byte_size,m.content_sha256,c.content
FROM evidence_metadata m
JOIN evidence_content c ON c.tenant_id=m.tenant_id AND c.evidence_id=m.evidence_id
WHERE m.tenant_id=? AND m.evidence_id=? AND m.state='STORED_UNSCANNED'
```

Guarded quarantine mutation (`EvidenceQuarantine:31–32`):

```sql
UPDATE evidence_metadata SET state='QUARANTINED'
WHERE tenant_id=? AND evidence_id=?
  AND EXISTS (
    SELECT 1 FROM evidence_reference r
    WHERE r.tenant_id=? AND r.evidence_id=? AND r.domain_code=? AND r.resource_id=?
      AND r.detached_at IS NULL
  )
```

Both tenant parameters are `context.tenantId()` and both evidence parameters are the same evidence ID. Thus target and reference select the same tenant/evidence through bound values. Domain/resource match the active reference and the owner callback must separately approve; SQL alone is not authoritative domain ownership.

A healthy read calls `AuditService.recordOutcome`, whose current insert is:

```sql
INSERT INTO audit_event
(tenant_id,event_id,actor_id,action_code,domain_code,resource_type,resource_id,
 outcome,occurred_at,correlation_id,request_id,summary_code)
VALUES (?,?,?,?,?,?,?,?,?,?,?,?)
```

The event action is `EVIDENCE_ACCESSED`; it is reached after integrity checks, not on quarantine failure. Upload/attachment fixture setup additionally inserts metadata, content and references and records audit events; detachment updates reference history. These are separate operations requiring an expressly approved writable fixture, not safe read-only probes against retained data.

### Transaction/row-count findings from source only

`retrieve` retains `@Transactional(noRollbackFor=IntegrityException.class)`. Quarantine's TransactionTemplate uses `PROPAGATION_REQUIRES_NEW`; the provider check and UPDATE execute inside it. A separate committed quarantine is intended to survive an outer transaction rollback. In production this also depends on the actual transaction manager, connection/lock behavior and reference visibility; none was exercised on MySQL here.

`changed != 1` throws AccessDeniedException inside the independent transaction, so zero or unexpected multi-row counts are rejected in source. The composite `(tenant_id,evidence_id)` primary key should limit a valid target predicate to at most one row; unexpected multi-row behavior is not an observed outcome or a reason to corrupt schema to manufacture one. Actual driver row counts, including a repeated assignment to an already quarantined row, remain unmeasured.

An already quarantined item does not match the available-state SELECT and is sent through the helper again with `MISSING_CONTENT`, even if BLOB bytes remain. Verify eventual row count/exception on the approved driver/settings rather than inferring MySQL behavior from H2. Concurrent corrupt readers and detach/ownership changes may affect visibility/locking; no race outcome is established. The helper authorizes ownership/reference but trusts its internal caller for integrity diagnosis and does not independently inspect bytes/prior state; Review 02 R02-02 remains visible.

V3 sets `utf8mb4_bin` on shared tables and rebuilds tenant-inclusive FKs. No tenant normalization is present in the shown path. This source fact and historical schema evidence do not establish current execution against case-distinct tenants.

## 4. Required test cases and actual results

**Executed MySQL integration classes/methods: none. Executed tests: 0.** Failures, errors and skipped counts are **not applicable: no JUnit run occurred**. This is not a green “0 failures” test suite. No H2 test was substituted or rerun. No full Maven suite was run because no source/test change was made and the required environment was unavailable.

| Required case | Current source/historical assertion reference | Actual result in Verification 01 |
| --- | --- | --- |
| Unauthenticated/null context, role denial, forged/mismatched principal | ControlGuard; H2 test methods at lines 69–89 | **BLOCKED — not executed on MySQL** |
| Cross-tenant references, wrong domain owner/resource, missing/inactive/invalid reference | Guarded UPDATE/provider; H2 methods at 91–107; further MySQL same-ID/wrong-domain fixtures needed | **BLOCKED — no mutation or state-preservation assertion executed** |
| Positive quarantine, healthy bytes/hash, missing/corrupt content and retained integrity evidence | Retrieve/helper; H2 109–124; historical MySQL IT 76–94 | **BLOCKED — no current MySQL state/content/audit observations** |
| Independent commit after outer rollback; failure rollback | REQUIRES_NEW and retrieve annotations; H2 outer TransactionTemplate test | **BLOCKED — no MySQL rollback/persistence evidence** |
| Repeat quarantine; zero/one/unexpected row counts | `changed != 1`; repeat H2 assertion | **BLOCKED — actual JDBC counts/exception outcomes unavailable** |
| Concurrent duplicate/conflicting updates and foreign-tenant protection | New scoped quarantine race assertions are required; old policy/idempotency/correction races do not cover them | **BLOCKED — no workers, barriers, commits or concurrent outcomes observed** |
| Case-distinct tenant-a/tenant-A and matching FK/reference behavior | V3 and historical tenant/FK tests | **BLOCKED — current guarded-query fixture not run** |
| Runtime required operations; denied migration/immutable mutation | Helper grant source and historical IT permission checks | **BLOCKED — no live account/grant query or SQL privilege probe** |

A smallest meaningful future set can group these into authorization/state preservation, integrity/outer rollback/repeat counts, concurrent scoped quarantine, and runtime privilege checks. Exact method names are **not assigned to an unimplemented/executed class** here. Concurrency should use coordinated contenders and bounded completion, inspect both outcomes/final tenant rows and distinguish repeated-safe outcomes from exceptions. No timing SLA or guaranteed winner is invented. This is a test-design outline, not evidence or additional implementation authorization.

## 5. Runtime privilege findings and ownership limits

**Actual runtime account identity/grants: not verified.** Source/historical configuration names `efs_runtime`, separately from `efs_migration`; the reported historic effective identity is `efs_runtime@%`. No current CURRENT_USER(), database identity or SHOW GRANTS was obtained, and no grant was added/revoked.

The current retrieve/quarantine SQL needs SELECT on metadata/content/references, UPDATE of metadata state, and audit INSERT only for successful reads. No DDL, migration-history write, root privilege, BLOB UPDATE/DELETE or audit/published-policy mutation is required by that path. Additional setup/other service operations have their own requirements; do not confuse the quarantine subset with the entire application's minimum account privileges.

`local.py:104–111` defines broader service table grants: SELECT/INSERT on append-oriented tables and SELECT/INSERT/UPDATE on metadata/references/drafts/idempotency, plus database-scoped LOCK TABLES on migrated fixtures. These appear sufficient for the shown SQL on inspection, but are not a fresh runtime verification or an approved least-privilege conclusion. D-E locking-dependency/security review remains pending; quarantine adds no justification for expanding privileges.

**Important boundary:** table grants on a shared service account do not enforce per-user tenant/domain ownership. A credential authorized to UPDATE metadata can issue SQL outside application guards; the existing README explicitly documents this limitation. Application authorization/no unauthorized state change must be verified through the guarded path, while separate SQL probes verify forbidden schema/immutable operations. This task cannot honestly claim direct SQL grants prevent every ownership bypass. No new roles, row policies or grant changes are invented to satisfy that wording. Technical/security review must retain this architecture limitation when accepting the privilege evidence.

## 6. Comparison with historical evidence

Historical results inspected, not re-executed:

- `.private/flyway-verification.2jJ1EgsG:2–15`: MySQL **8.4.13** and UUID above; clean/repeat/history/drift/managed/unmanaged/sentinel/partial-failure PASS records.
- `.private/service-tests.log:27–42`: **3 tests passed**, 0 failures/errors/skips, class 6.946 seconds; finished 14 December 2026 11:31:56 +03:00. Integrity warnings and same-tenant policy/idempotency/correction races/all-nine-FK summaries are present.
- `.private/restore-tests.log:27–38`: **1 test passed**, 0 failures/errors/skips, class 2.617 seconds; finished 14 December 2026 15:30:44 +03:00. Restored service reads append access audit events and are not non-mutating probes.
- `docs/m1-acceptance-report.md:73–120`: historical TLS/grants/schema/backup/restore and Java outcomes/limits. Exact current MySQL patch/account/TLS remains unknown; an image tag is not server-version evidence.

Those migration/schema/grant/restore scenarios remain bounded historical evidence. V1–V3 fingerprint matches do not establish current live identity or execution of the changed helper. Current source was fingerprinted against Review 03; no historical implementation was reconstructed. Reviews 02/03 correctly identify the missing guarded-path MySQL evidence; this blocked attempt does not supersede that conclusion.

## 7. Exact prerequisites to resume safely

All of the following must be supplied/authorized before test writes:

1. **A running documented isolated MySQL 8.4 target**, separately allocated for this verification so retained migration/service/restore fixtures and evidence remain unchanged. Starting the retained container alone does not meet this requirement. The operator must establish actual host/port/schema, patch, UUID, TLS and effective runtime identity through trusted inventory and read-only queries.
2. **Valid independently controlled disposable inventory/allowlist evidence.** The file referenced by `docker/mysql-acceptance/.private/inventory-path` is missing; preserve existing metadata and obtain an authoritative inventory for the approved target. Do not weaken allowlisting or recreate approval from whatever endpoint answers. The local README says missing inventory requires reprovisioning/review, which this task does not authorize.
3. **A preinitialized V1–V3 schema and existing separate restricted runtime/migration identities**, with secure credential/CA/JDBC trust delivery. No source migrations, setup grants or infrastructure changes may be improvised in this verification task. If setup is necessary, it needs separately scoped authorization/operator work first.
4. **Explicit writable-fixture allocation and a safe test selector.** The current MySqlAcceptanceIT URL guard/helper fixes the service/restore endpoint, and helper test actions overwrite old logs. A separately approved target requires a narrowly scoped harness/selector with equally strong identity checks and new result paths; do not weaken existing protections or redirect the old helper blindly. Any source/test changes must follow the authorized verification scope and required Java checks.
5. **Agreed privilege acceptance boundary:** application owner/tenant guards versus table-level SQL restrictions; retain D-E and known shared-account limitations. No grant expansion to turn a failing operation green.

No new target or infrastructure was created. No request is made to bypass the current restrictions. These are precise missing prerequisites for a subsequent authorized step, not approvals or instructions executed by this report.

## 8. Evidence preservation, limitations and final status

Current inspected source SHA-256:

| File | SHA-256 |
| --- | --- |
| `src/main/java/com/saas/employeefinance/evidence/EvidenceQuarantine.java` | `98b5a9c657e9dfdb7356eeb4a2f04429eb90a16bdbe7eca02f6402d194df1cf6` |
| `src/main/java/com/saas/employeefinance/evidence/EvidenceService.java` | `2d7cee9e4420c7bbd227102cf7372a9d3ae1563bb9e0790a6aba09bff6c6d78f` |
| `src/test/java/com/saas/employeefinance/mysql/MySqlAcceptanceIT.java` | `f49e04b587c88665e117d9018e6e53c80eae0253a4aeb3e18ac20845cfd6ee5c` |
| `docs/m1-evidence-review-03-identity-encoding-and-quarantine.md` | `810a51b84d07d1813157a3bf3a0b35e5b1d5dc82be9b691df3c672b946fa4287` |

Existing reports/logs/backup were fingerprinted before work and checked for unchanged bytes at final verification. Hash preservation is file evidence, not a claim of live database integrity. The stopped Docker volume was not inspected internally. No credentials, tokens, private JDBC URLs or real financial data were accessed for test execution or printed.

No code defect was established by an executed MySQL failure, and no fix was attempted. Known source-level limitations and all unverified cases above remain visible. Current server/account/grant identity is unobserved; test results and SQL-state observations do not exist for this run. Historical H2/Java/MySQL results are not relabeled as newly passing checks.

**Final classification: BLOCKED. TI-01 post-remediation MySQL verification remains NOT VERIFIED.** Other Review 03 findings are unchanged. No full tenant-isolation, production-readiness or authority-ratification claim is made.

**T1 remains open. M1 remains open. M2 remains unauthorized.**
