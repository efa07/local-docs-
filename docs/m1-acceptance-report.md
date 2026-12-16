# M1 final acceptance gate — 14 December 2026

Current decision: **Local Docker acceptance checks passed as recorded below. M1 remains open for unverified acceptance limits; production readiness is not approved.**

The original environment-readiness assessment below is historical and superseded by the local Docker results appended at the end.

The owner authorized acceptance verification only. Reviewed applicable AGENTS instructions, BRS, planning records, README, V1–V3, the disposable verifier, Slice 2 authentication/context, and shared audit/policy/evidence/idempotency/correction code. No application, test, configuration, script or migration changes were made. No Git commands, database connections, Docker operations, infrastructure provisioning, Flyway migration/repair, or M2 work were performed in this acceptance task.

## Environment readiness: observed facts

All required inputs are unset: `VERIFY_HOST`, `VERIFY_PORT`, `VERIFY_UUID`, `VERIFY_ALLOWLIST`, `VERIFY_CLEAN_DB`, `VERIFY_MANAGED_DB`, `VERIFY_UNMANAGED_DB`, `VERIFY_FAILURE_DB`, `VERIFY_LOGIN_PATH`, `VERIFY_RUNTIME_LOGIN_PATH`, `VERIFY_CA`, `VERIFY_EVIDENCE_DIR`, `FLYWAY_USER`, `FLYWAY_PASSWORD`.

`mysql`, `mysqld`, `mysqldump`, and `mysql_config_editor` are absent from PATH; the standard MySQL login-path file is absent. Docker CLI exists but was not invoked; previous access denial was not bypassed. No approved target identity or inventory was supplied. This establishes that an approved usable acceptance environment is unavailable to this session, not that no MySQL server exists elsewhere.

Server patch, UUID, database identity, TLS negotiation/cipher/certificate and account identities/grants: **not observed**. No unidentified endpoint was probed.

## Acceptance classification

“Java-test verified” below applies only to the listed existing assertions, not full production acceptance. No row achieved Real-MySQL verified or Operationally verified status.

| Requirement | Classification and evidence | Remaining acceptance |
| --- | --- | --- |
| V1 marker, V2 shared schema, V3 binary collations and rebuilt FKs | Implemented; inspected SQL | Clean V1–V3 execution and validation not run |
| Repeat migration/checksums; managed sentinel preservation; unmanaged refusal; checksum drift; partial DDL failure | Implemented in shell verifier; `bash -n` passed | Every database scenario not run |
| `tenant-a` versus `tenant-A` | Java-test verified on H2 | V3 collation metadata and actual MySQL comparison/uniqueness behavior not run |
| Tenant-inclusive foreign keys | Implemented: nine relationships; H2 policy cross-tenant FK assertion passed | All nine MySQL FK constraints and cross-tenant negative fixtures not run |
| Audit/policy/evidence tenant boundaries and trusted principal | Java-test verified for existing service/security assertions | Real-MySQL cross-tenant access suite, including correction relationships, not run |
| Audit atomic rollback | Java-test verified using explicit H2 transaction | MySQL application-proxy transaction and local-state rollback not run |
| Policy publication overlap prevention | Implemented definition lock and locking overlap query; sequential Java tests passed | Concurrent MySQL publication not run |
| Idempotency | Implemented unique key, request hash, locking replay; sequential Java tests passed | Concurrent MySQL duplicate effects and rollback/retry outcomes not run |
| Correction/reversal links | Implemented uniqueness and domain guard; sequential Java tests passed | Concurrent MySQL duplicate correction/reversal tests not run |
| Runtime grants and denied audit/published-policy mutation | Implemented deployment requirement and selected script assertions | Distinct accounts, exact grants, required INSERT/UPDATE operations and permission-specific denial evidence not verified |
| Evidence upload/retrieval/hash/corruption quarantine | Java-test verified for existing PNG round-trip and corrupt-content cases; missing-content branch implemented | MySQL LONGBLOB integrity, missing-content fixture, quarantine and capacity not run |
| Backup/restore and restored application reads | Operationally verified: **no** | No backup or restoration performed; schema/history, audit, hashes, BLOB bytes, FKs and application reads all pending |
| Full Java regression suite | Java-test verified | 43 passed; zero failures/errors/skips |
| Identity issuance, permissions, evidence policy, retention, correction authority, financial sources | Business approval pending and external operational verification pending | Technical acceptance cannot approve these prerequisites |

## Script and test review limitations

The script requires four distinct `ef_verify_` names and exact `hostname port uuid database` allowlist lines, verifies identities/version before migrations, uses VERIFY_IDENTITY TLS, checks repeat history/sentinels, and retains failed DDL/history. It does not automatically repair history. The CA supplied to the mysql client is not automatically the JVM trust store; both trust paths must be provisioned.

The verifier checks 12 tenant-column collations, but does not exercise case-differing records or all foreign-key relationships. Its four runtime mutation probes accept any nonzero client exit rather than asserting a permission-specific error; those results alone cannot prove grants. Separate login-path names do not prove distinct authenticated database accounts. Record actual CURRENT_USER identities and grants securely during acceptance. No script change was made because database execution is blocked and no database acceptance failure was observed.

The current control suite constructs services directly and wraps calls in explicit transactions against H2 using V2. It does not apply V3, exercise Spring transaction proxies for those services, or run concurrent contenders. Its test-only domain access provider permits synthetic fixtures; production providers default to deny. An isolated MySQL harness must exercise actual service transaction boundaries and explicitly scoped synthetic authorization. No dedicated MySQL concurrency/restore harness was found in this service.

## Exact environment required to resume

1. An operator-approved dedicated disposable Oracle MySQL 8.4 instance, exact patch and independently obtained server UUID, direct TLS hostname/port, CA/certificate matching the hostname, and approved network access. Supply the endpoint and trusted read-only inventory through the verifier inputs; do not use production/shared databases.
2. Four distinct preprovisioned allowlisted databases: CLEAN and FAILURE empty; UNMANAGED containing only `verification_sentinel(id, payload)` with synthetic rows; MANAGED containing that sentinel plus successful V1 history from these exact migration bytes. No other fixture objects. Keep the failure database for inspection after its intentional DDL failure.
3. Separate restricted migration and runtime identities, plus inspection and separately controlled fixture/backup/restore authority. Securely provision mysql login paths and migration secrets; provide actual grants needed by V2/V3, including ALTER/FK operations. Runtime must support required application operations while denying audit/published-policy UPDATE/DELETE, schema DDL and history mutation.
4. An authorized runner with Oracle mysql client, login-path configuration tooling, compatible backup/restore tools, Bash/core utilities, Java 21, Maven wrapper dependencies, mysql CA trust and JVM CA trust. No tools were installed here.
5. An existing private evidence directory and independently approved isolated service-test and restore targets, with equivalent explicit identity/allowlist protections. The existing four-fixture script does not create a concurrency or restore environment.
6. Execute an isolated service harness with tenant-a/tenant-A and overlapping local identifiers, all nine cross-tenant FK failures, audit/local-state rollback, simultaneous policy publications, idempotency and correction contenders, PNG/JPEG byte/hash round trips, and corrupt/missing BLOB cases. Record exact fixture inputs, committed rows, errors, transaction outcomes and relevant server settings.
7. Perform an actual backup and restore to the approved restore target. Compare schema and Flyway history/checksums, audit rows, policy content hashes, exact BLOB bytes/hashes and relationships; verify restored records through application services. Record duration and capacity. Preserve failures; never automatically repair Flyway history.

## Java verification evidence

`JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64`, OpenJDK 21.0.13.1. Executed `./mvnw -B clean test`: BUILD SUCCESS, **43 tests, 0 failures, 0 errors, 0 skipped**, 23.636 seconds; finished 2026-12-14 11:06:15 +03:00. Local log: `/tmp/efs-m1-java-acceptance.log`; detailed reports: `target/surefire-reports/`. These generated artifacts are local, not durable deployment evidence. No financial domain money-flow tests exist because domain financial behavior remains outside M1.

## Independent production prerequisites

Trusted membership/token issuance and live identity verification; approved permission/delegation/resource-scope catalogue; accepted evidence types and business limits; approved retention/preservation/deletion rules; domain correction/reversal authority; authoritative statutory and financial policy sources where applicable. None is supplied or approved by this technical check.

## Migration file fingerprints

SHA-256 fingerprints below identify inspected local files; they are **not** Flyway history checksums or evidence of applied migrations.

- `V1__foundation_marker.sql`: `4f0dcac23ccf8a824cd8d9502c6cfae43f994634d396480a15d8a213cb8334dd`
- `V2__shared_financial_controls.sql`: `0b0ed8d01176dce7c9594b09dca6421135adce3f1ba9380de624c3a61436a609`
- `V3__case_sensitive_control_identifiers.sql`: `17984f693a9d55ca6979cd92736d83eafb91c861d1afce7e7566f56f6877392f`


## Authorized local Docker acceptance — 14 December 2026

The owner subsequently authorized provisioning local Docker infrastructure and executing acceptance. Docker's initial socket denial was a sandbox restriction; an approved outside-sandbox check succeeded. Docker Engine/CLI 29.10.1, Compose v5.8.1; image `mysql:8.4`, downloaded digest `sha256:32e5836cf9530d670b55a27114f647c7d6bca27efacb87b47f83b41e7362c378`. Observed MySQL 8.4.13 (startup update 8.4.13.1), UUID `c5c0b6cd-f797-11f1-a785-9e06599c232c`, InnoDB REPEATABLE-READ, secure transport enabled, TLS cipher `TLS_AES_128_GCM_SHA256`. Compose publishes only `127.0.0.1:13384`, uses a dedicated project bridge and named persistent volume. Credentials and 30-day localhost certificates are generated locally, ignored, and separate from ERP services. No host packages or permissions were changed.

Six fixed databases: `ef_verify_clean`, `ef_verify_managed`, `ef_verify_unmanaged`, `ef_verify_failure`, `ef_verify_service`, `ef_verify_restore`. A private read-only inventory outside the checkout records exact local endpoint, UUID and names. Oracle client and mysqldump run inside the container; no host package installation was needed. Instructions: `docker/mysql-acceptance/README.md`.

| Acceptance area | Observed outcome and classification |
| --- | --- |
| Clean V1–V3 and repeat | Real-MySQL verified; 13 tables; repeat history unchanged; validation succeeded |
| Migration checksums | Real-MySQL verified: V1 `-473570687`, V2 `-1174689237`, V3 `-1959940183`; all successful |
| Managed and unmanaged schemas | Real-MySQL verified; managed V1 plus sentinel became V1–V3 with sentinel preserved; unmanaged migration refused without history creation |
| Sentinel | SHA-256 `25d6b608c2ca49f102bb80ad5892c18d5dc716f7e84caa79f9afd7aa070da70a` unchanged |
| Checksum drift | Real-MySQL verified; temporary migration copy rejected, original history unchanged |
| Intentional partial failure | Real-MySQL verified; failed disposable V2 history and empty `verification_partial` table retained; no repair invoked |
| V3 collation | Real-MySQL verified; verifier asserted all 12 tenant columns use utf8mb4_bin; services independently created tenant-a and tenant-A with the same policy key |
| Foreign keys | Real-MySQL verified; all nine relationships rejected cross-tenant row copies with error 1452 and the expected constraint name; metadata and zero-orphan checks passed on clean, managed, service and restored schemas |
| Runtime grants | Real-MySQL verified; separate migration/runtime/inspection accounts; actual runtime identity `efs_runtime@%`; audit and policy UPDATE/DELETE, history UPDATE and CREATE TABLE explicitly denied with MySQL permission errors |
| Transaction atomicity | Real-MySQL verified through Spring transaction proxies; throwing after policy creation rolled back both state and audit, and explicit audit rollback left no event |
| Tenant service access | Real-MySQL verified for audit reads, policy reads/drafts, evidence ownership/retrieval and correction original-action authorization under synthetic scoped test providers |
| Policy concurrency | Real-MySQL verified; two concurrent approved drafts with overlapping effective intervals produced exactly one version and one overlap rejection |
| Idempotency concurrency | Real-MySQL verified; same tenant/operation/key/hash in two simultaneous commands returned the same reference and executed the effect supplier once |
| Corrections and reversals | Real-MySQL verified; simultaneous duplicate corrections and separate reversal requests each allowed one link and rejected the competitor with a duplicate-key exception |
| Evidence | Real-MySQL verified; generated 2x2 PNG bytes persisted/retrieved with matching SHA-256; deliberate corrupt bytes and deleted content both failed retrieval; corruption quarantine persisted |
| Backup/restore | Operationally verified locally; actual single-transaction mysqldump restored to the empty restore schema; all data and normalized DDL matched, exact column metadata matched, nine FK relationships had zero orphans |
| Restored application | Real-MySQL verified; one opt-in test passed reading restored policies and hashes, healthy evidence bytes/hashes and audit history through services |

Opt-in `MySqlAcceptanceIT` service run: **3 tests, 0 failures, 0 errors, 0 skipped**, 6.946 seconds. Restored-read run: **1 test, 0 failures/errors/skips**. Each concurrency pair used a start barrier, a 30-second completion bound and unique synthetic fixture IDs. The test source records the exact JSON, dates, tenant strings, hashes and predicates; runtime-generated UUIDs remain in local test data. The healthy backup includes data accumulated during failed fixture/test diagnostics; it contains synthetic data only.

Backup SHA-256: `d7b88abfd8c65404da7e5edfc85c136e88f3723c279a499042dcecd5c8d52680`. Raw SHOW CREATE text initially differed because MySQL added redundant column character-set annotations during restoration. Verification permits only that exact annotation difference and compares complete column types/defaults/charsets/collations separately; data and other DDL must match. Restored service reads occur after the dump comparison and append access audit events.

### Failures investigated and corrected within infrastructure scope

- MySQL refused table grants before table creation: provisioning now uses temporary SELECT-only runtime visibility for migration verification, then revokes schema SELECT and applies table grants on migrated schemas.
- Flyway correctly rejected an early synthetic sentinel in the unmanaged managed-fixture setup: fixture ordering now migrates V1 first, then inserts the sentinel. Only that synthetic unmigrated sentinel was removed; history was never fabricated, baselined or repaired.
- A local initialization was interrupted during setup; its disposable volume was explicitly recreated before acceptance. The final verified volume and failed migration fixture were retained.
- Both initial concurrent publications failed with error 1142: MySQL FOR UPDATE requires SELECT plus UPDATE, DELETE or LOCK TABLES. Database-scoped LOCK TABLES was added only to the migrated disposable schemas, preserving published-policy UPDATE/DELETE denial. This permits explicit table locking and needs an availability/privilege review for production. Source: [MySQL locking-read privileges](https://dev.mysql.com/doc/refman/8.4/en/innodb-locking-reads.html).

### Limits and remaining gate work

Local functional migration, grant, transaction, concurrency, evidence and recovery checks above passed. This does not certify sustained load, exhaustive lock schedules/deadlocks, measured large-BLOB capacity, production backup duration/RPO/RTO, off-host disaster recovery, or V3 conversion of a populated V2 database with historical case-mismatched parent/child data. Those scenarios were not executed. The concurrency idempotency fixture counts supplier execution and checks returned references; it is not a financial-domain posting workflow. JPEG round-trip was not included in this MySQL fixture. M1 remains open wherever these required operational acceptance items have not been resolved or explicitly accepted by the owner.

Production prerequisites remain separate: trusted tenant-membership/token issuance and live identity verification; permission/delegation/resource-scope catalogue; evidence business standards/limits and scan policy; retention/preservation/deletion; correction/reversal authority; statutory and financial policy sources. All remain Business approval pending or external operational verification pending. No M2 work, application changes, migration changes, or Git operations occurred.

Private local evidence resides in `docker/mysql-acceptance/.private/` (verifier report, service/restore logs, backup). Secrets and raw backups are intentionally excluded from source control. V1–V3 SHA-256 fingerprints above remain unchanged. Preserve evidence before explicit cleanup.

### Final Java regression verification

Explicit `JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64`; OpenJDK 21.0.13.1; repository Maven wrapper 3.9.6. Final `./mvnw -B clean test`: **43 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS**, 01:19 minutes, finished 2026-12-14 15:32:16 +03:00. Log `/tmp/efs-m1-docker-final-java.log`. The 3 MySQL service tests and 1 restored-read test ran separately through the opt-in selector and are not included in that 43. Python syntax and Bash syntax checks passed. Local MySQL remains provisioned with data retained; see the helper's `stop` and explicit `destroy DELETE_DISPOSABLE_DATA` commands. This task stops here.
