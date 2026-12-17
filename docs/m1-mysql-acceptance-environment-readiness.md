# EFS M1 MySQL acceptance environment — recovery readiness

> **Governance reconciliation, 17 December 2026.** Named authority, institutional sign-off, mandate and external ratification fields below are historical and non-operative as EFS approval stages. The [current governance](m1-review-governance-model.md#current-governance--17-december-2026) applies. Preserve all recorded Business Owner decisions, substantive evidence requirements, operational controls and applicable execution boundaries.

Assessment date: **15 December 2026**, Africa/Addis_Ababa (UTC+03:00).

## 1. Decision and scope

**Final status: BLOCKED.** The documented stopped container, matching image and named volume remain present, and the retained logical backup matches its recorded SHA-256. These facts support a possible recovery investigation, not permission or sufficient evidence to restore the environment. The authoritative allowlist file is absent; its human custodian/approval authority is not established; a separate writable verification target is not allocated; preservation and restoration/connection/write approvals remain unresolved.

Only this assessment was created. Inspection used repository/private-artifact metadata, hashes, public certificate metadata and selected read-only Docker container/image/volume metadata. No database connection, SQL, test, migration, helper action, container/volume change, allowlist reconstruction, backup restoration, credential/grant change or Git operation occurred. No fixture, backup or log was moved, overwritten or deleted. No passwords, tokens, private key contents or private connection strings are reproduced.

The assessment does not close [Review 04](m1-evidence-review-04-mysql-quarantine-verification.md), TI-01, T1 or M1. It does not approve restoration or appoint institutional authorities. Codex's prior implementation/evidence involvement supplies no independent human certification.

## 2. Evidence sources and inspection boundary

| Reference | Exact source / location | What it establishes |
| --- | --- | --- |
| R1 | [Review 04](m1-evidence-review-04-mysql-quarantine-verification.md), §§1–2/7 | Stopped environment, missing inventory, protected retained fixtures and blocked verification; no prior test writes |
| R2 | [M1 acceptance report](m1-acceptance-report.md), lines 64–120 | Historical MySQL 8.4.13 identity/TLS, six schemas, migration/checksum/grant/race/restore outcomes and backup fingerprint; not current server state |
| R3 | [Local README](../docker/mysql-acceptance/README.md), lines 16–36/54–60; [Compose](../docker/mysql-acceptance/compose.yaml) | Fixed project/endpoint, persistent data, secret/TLS mounts, grant conventions, healthcheck and preservation rules |
| R4 | [Local helper](../docker/mysql-acceptance/local.py), lines 8–26/28–74/86–128/131–189 | Actual inventory generation, setup, target guards, credentials separation and commands that write logs/data/grants |
| R5 | [Flyway verifier](../scripts/verify-flyway-mysql.sh), lines 12–37/43–68/92 onward; [client adapter](../docker/mysql-acceptance/bin/mysql), lines 6–11; [deployment README](../README.md), lines 23–37 | External read-only inventory contract, exact tuple matching, TLS/identity-before-migration, fixed adapter endpoint and fixture requirements |
| R6 | `docker/mysql-acceptance/.private/{uuid,inventory-path,provisioned}`; file metadata for `.env`, account files, certificates, logs and SQL artifacts | Current local metadata presence/owner/modes; missing inventory referent; no database authentication proof |
| R7 | `.private/flyway-verification.2jJ1EgsG`; `service-tests.log`; `restore-tests.log`; `backup.sql`; `restored.sql` | Retained local evidence and file identities. Backup bytes were hashed, not restored or printed. SQL artifact provenance limits remain explicit below. |
| R8 | Docker metadata for `efs-m1-acceptance-mysql-1`, its exact image ID and `efs-m1-acceptance_data` | Current stopped status, configured loopback binding, mount identities and image digest; not live SQL/TLS/account evidence |
| R9 | [Decision log](planning-decision-log.md), lines 185–189/272–337/383–422; [governance](m1-review-governance-model.md), lines 7–9/19–23/36–56; [closure assessment](m1-final-closure-assessment.md), T11/P1–P3/P10; [authority package](m1-authority-review-package.md), Infrastructure sign-off section | Historical authorization versus pending recovery/operational/accountability decisions; no named Infrastructure Authority or evidence custodian |
| R10 | `src/test/java/com/saas/employeefinance/mysql/MySqlAcceptanceIT.java:36–50,62–98,139–144` | Existing selector hardcodes service/restore endpoint; tests mutate fixtures, and application reads may append audit events |

Applicable parent `/home/server/fms-saas/AGENTS.md`, repository `AGENTS.md`, `MEMORY.md`, `PROGRESS.md`, `HANDOFF.md` and relevant implementation-plan/stopping rules were read. No nested AGENTS file was found. Historical memory does not supersede newer acceptance records or authorize new operations.

Commands executed were limited to selected-format `docker --host unix:///var/run/docker.sock inspect`, `image inspect`, `volume inspect`, local filesystem/hash reads, and `openssl x509 -noout` metadata reads of the public server/CA certificates. Full Docker/Compose configurations and secret-bearing environment values were not dumped. No `local.py` action was executed, including actions named health/inspect/observations, which connect to MySQL and may overwrite a failure log.

## 3. Exact environment inventory

### Container, image, network and storage

| Item | Documented / currently inspected value | Evidence boundary |
| --- | --- | --- |
| Compose project / service | `efs-m1-acceptance` / `mysql` | R3/R4 |
| Container | `efs-m1-acceptance-mysql-1`; ID `fc62142870518c332dc94bf015500a339a600350a3a800c9586e3ab79735f906` | Docker metadata; current status **exited**, running false, exit code 0 |
| Last recorded container start/finish | `2026-12-14T12:30:13.365632988Z` / `2026-12-14T14:10:21.55381769Z` | Docker State metadata; not a database shutdown-integrity check |
| Configured image | `mysql:8.4` | Explicit LTS tag; current tag declaration is not an immutable patch guarantee |
| Container image ID | `sha256:32e5836cf9530d670b55a27114f647c7d6bca27efacb87b47f83b41e7362c378` | Current Docker metadata |
| Local repository digest | `mysql@sha256:32e5836cf9530d670b55a27114f647c7d6bca27efacb87b47f83b41e7362c378` | Exact image inspection matches R2's recorded digest; Linux/amd64, image Created `2026-12-07T23:11:39.905639033Z` |
| Historical server version / identity | MySQL **8.4.13**, reported startup update **8.4.13.1**; UUID `c5c0b6cd-f797-11f1-a785-9e06599c232c` | R2/private UUID/logs; **no current VERSION()/UUID query** |
| Host/container port | Host `127.0.0.1:13384` → `13384/tcp`; clients use TLS hostname `localhost` | Compose plus current HostConfig binding; not a listening-service check |
| Network | `efs-m1-acceptance_isolated`, documented dedicated bridge | Current container network mode plus Compose definition; no other ERP network selected |
| Data volume | `efs-m1-acceptance_data`, driver/scope `local`, Compose volume label `data` | Exists; CreatedAt `2026-12-14T11:24:21+03:00` |
| Docker data mount | `/var/lib/docker/volumes/efs-m1-acceptance_data/_data` → `/var/lib/mysql`, **read-write** | Docker mount metadata only; directory was not accessed/mounted for inspection |
| Private-artifact mount | Repository `docker/mysql-acceptance/.private` → `/acceptance`, read-only | Current mount metadata; host helper can still write this directory independently |
| TLS mounts | `.private/ca.pem`, `server.pem`, `server-key.pem` → `/tls/ca.pem`, `/tls/server.pem`, `/tls/server-key.pem`, individually read-only | Current Docker mounts match Compose |
| Server options | Port 13384, secure transport ON, named CA/cert/key, MySQL X protocol OFF | Compose command; no current server-variable verification |
| Healthcheck | Oracle mysql client with root option file, TLS VERIFY_IDENTITY, localhost:13384, `SELECT 1`; 3-second interval/timeout, 40 retries | **Definition only, not executed here.** Starting the existing Compose environment enables database connections through health checks. |

### Databases and retained fixture roles

All six are documented on the same original instance. No schema contents were inspected through a connection in this task.

| Schema | Historical purpose / retained state to protect |
| --- | --- |
| `ef_verify_clean` | Clean V1–V3/history/checksum/collation/grant evidence. “Clean” is a historical fixture role, not proof it is now empty or available for writes. |
| `ef_verify_managed` | Managed V1/sentinel upgraded to V1–V3; preserved sentinel/history evidence |
| `ef_verify_unmanaged` | Unmanaged sentinel and migration-refusal evidence; must not be initialized as a normal service schema |
| `ef_verify_failure` | Intentionally failed V2, partial `verification_partial` object and failed history; must not be repaired/cleaned |
| `ef_verify_service` | Shared-control test records, audit, healthy/corrupt/missing evidence, policy/idempotency/correction fixtures and diagnostic history |
| `ef_verify_restore` | Restored service snapshot and subsequent application-read audit additions; already-used restore evidence, not an empty destination |

The application database name `employee_finance_service` is not substituted for an approved acceptance fixture. No production/shared-development database was contacted.

### Account configuration

Existing option files were inspected for their configured **user name only**; credential values were not output. Current server accounts/effective identities/grants cannot be verified offline.

| Role / client file | Configured user and documented privileges | Qualification |
| --- | --- | --- |
| Setup/backup administration / `root.cnf` | `root`; setup and backup/restore only, not routine application or Flyway execution | No current root authentication tested; Compose healthcheck also uses this file |
| Migration / `migration.cnf` | `efs_migration`; SELECT/INSERT/UPDATE/DELETE/CREATE/ALTER/INDEX/REFERENCES/DROP on the six escaped database names, no GRANT OPTION/global administration in helper setup | R3/R4 configured direction, not fresh SHOW GRANTS |
| Inspection / `inspection.cnf` | `efs_inspection`; SELECT on the six fixture schemas | Raw SQL inspection, not application methods that append audit |
| Runtime / `runtime.cnf` | `efs_runtime`; source creates `@'%'` with REQUIRE SSL; historical effective identity `efs_runtime@%` | No current identity or privilege validation |

Final-grant source gives runtime SELECT/INSERT on append-oriented tables and SELECT/INSERT/UPDATE on drafts, metadata/references and idempotency in clean/managed/service, with database-scoped LOCK TABLES. Restore setup separately gives SELECT/INSERT only across its control tables; it does **not** establish metadata UPDATE capability there. Unmanaged/failure fixtures are not provisioned as ordinary application-write targets. D-E's least-privilege/locking review remains pending. Neither preserved historical success nor a matching client user name approves a grant expansion or proves database-level per-tenant ownership enforcement.

### Public TLS material

Inspected server certificate: subject `CN=localhost`, issuer `CN=EFS disposable CA`, SAN `DNS:localhost, IP:127.0.0.1`. Server and CA metadata show validity from **14 December 2026 08:19:50 UTC** through **13 January 2027 08:19:50 UTC**. That window includes the assessment date; no clock/handshake/key-pair/chain/JDBC trust test was performed. Public fingerprints:

- Server SHA-256: `4D:80:CD:DB:49:1C:B9:20:7F:1D:8D:70:75:83:18:88:78:D5:3A:28:FB:F4:B1:01:53:D5:C5:FF:0E:0C:6C:DA`.
- CA SHA-256: `52:64:A1:40:37:A5:8F:A1:1F:36:A5:0E:8F:A1:83:0D:69:D5:1A:D3:DC:6A:7F:24:37:5C:08:60:17:3B:25:97`.

Presence of `.private/trust.p12` and certificate files is not sufficient evidence of client trust/lifecycle readiness. No certificate/key was renewed or permissions changed.

## 4. Missing allowlist — provenance, owner and recoverability

### Exact dependency

The existing pointer `docker/mysql-acceptance/.private/inventory-path` identifies:

`/tmp/efs-m1-inventory-elb_58vr/allowlist`

Both that file and its parent directory are absent. The pointer remains owned by OS user/group `server:server`, mode **0664**, inside `.private` mode **0700**. The missing file's actual ownership/mode/content cannot now be inspected. No cause or date of its disappearance was established; use of `/tmp` creates a persistence concern but is not evidence of how it was lost.

### Source versus authority

The actual creation procedure is `local.py:66–72`: after provisioning, query server UUID, store it in `.private/uuid`, create an outside-checkout temporary `efs-m1-inventory-*` directory, write `allowlist` for the fixed `DBS` list, chmod it **0400**, and record its path. The file is owned by the OS process user creating it; the procedure does not appoint a human approval authority. The local README/deployment README require a **trusted read-only inventory outside the checkout** and an independently obtained expected identity.

Expected line format is exactly `hostname port uuid database`, one space-separated target per line. The verifier requires explicit readable absolute inventory, `ef_verify_` names and exact tuple membership before its server checks/mutations (`verify-flyway-mysql.sh:17,28–33,54–68`). It checks readability and tuple equality, **not** a human mandate, signature or full filesystem ownership/permission chain. File presence alone would not establish approval.

Historical endpoint, UUID and six schema names are corroborated by source, R2, private UUID and verifier logs. This establishes expected **semantic fields**, not recovery of the original inventory file, its original bytes/hash or its authority for new writes. No surviving authoritative copy, separately recorded allowlist fingerprint, approved replacement or named inventory custodian was found in the inspected records. The logical service backup does not contain this external file.

**Answer to whether it can be recovered without reconstruction: not established.** Source and reports could be used to infer replacement entries, but doing that would be reconstruction, not discovery of an authoritative preserved copy. No replacement entries/file were generated here. A recovered authenticated original copy, or a newly and explicitly approved inventory issuance after independent confirmation, is required in a separately authorized task. A new issuance must not masquerade as the historical original.

**Accountable owner: UNRESOLVED by identity/mandate.** The intended responsibility is the authorized infrastructure/database operator and evidence/inventory custodian, with Security review of trust/access and the Business Owner's formal project authorization. OS ownership `server` and ability to operate Docker do not confer institutional Infrastructure Authority. No such named human authority or delegation is recorded.

## 5. Retained data, backup and evidence protection

| Artifact / location | Current read-only observation | Required protection / limitation |
| --- | --- | --- |
| Original named data volume and its six schemas | Volume exists and original stopped container maps it read-write | Leave original offline/untouched until a preservation plan and explicit authorization exist. No internal volume consistency/completeness assertion is made. |
| `.private/backup.sql` | **42,248 bytes**; SHA-256 `d7b88abfd8c65404da7e5edfc85c136e88f3723c279a499042dcecd5c8d52680`, matching R2 | Preserve raw bytes and custody. Helper backs up **ef_verify_service only**, not the six-schema server, MySQL accounts/grants, physical data directory, TLS/credentials or external inventory. Hash match does not establish fresh restore success. |
| `.private/restored.sql` | **44,030 bytes**; SHA-256 `82d1f9cd2eae2fa23eb9d2aabf4da228d3573af49ae5c92212b3b613c633935b` | Retain as a separate existing SQL artifact. Its filename/presence is not authority to replace `backup.sql`; the current helper does not establish its full creation provenance. No content equivalence or restoration is newly claimed. |
| `.private/flyway-verification.2jJ1EgsG` | Existing PASS/history/sentinel/partial-failure report, 916 bytes | Preserve successes and intentional failure context; do not rerun used migration fixtures or repair their history |
| `.private/service-tests.log`, `restore-tests.log`, `last-command-error.log` | Present; historical service/restore counts are recorded in R2/R1 | Preserve all byte-for-byte, including diagnostic failures; do not replace them with a new run |
| `.private/{uuid,inventory-path,provisioned}` | Present; historical identity/pointer/setup marker | Preserve originals even when incomplete. Never combine old setup markers with a new volume as if identity were unchanged. |
| `.env`, account `.cnf` files, `credentials.json`, CA/server keys/certs, trust store | Present; secret values not reproduced | Keep protected and separate from circulated sanitized evidence. No credential import from other ERP services, rotation or permission change is authorized. |
| Existing source/migrations/review records and local test evidence | Inspected sources/evidence remain intact | Preserve artifact/test binding and custody; do not silently substitute newer code for an earlier execution result |

Observed modes: `.private` **0700**, `.env` and credential/CA-private-key/trust-store files **0600**; public CA/server certs and the server key **0644**; several later evidence/metadata files, including backup and pointer, **0664**. Parent directory permissions restrict ordinary traversal, but ACL/group/access and independent custody were not audited. These observations neither authorize chmod nor establish archival immutability. Security must review any preservation/transfer access separately. No private key or password contents are in this report.

The current helper has preservation side effects: `run` can overwrite `last-command-error.log`; test actions open service/restore logs with `w`; backup overwrites `backup.sql`, restores into the old restore schema and changes grants; verify invokes migrations and modifies fixtures; init/provision create secrets/accounts/schemas/inventory; `destroy DELETE_DISPOSABLE_DATA` deletes the volume. Even health/observations/inspect establish database connections. Those actions were **not run**.

## 6. Disposable-target status and restoration feasibility

**No independently allocated writable TI-01 target is established.** The six historical disposable schemas are now retained evidence fixtures. “Disposable” originally authorized testing in that environment; it is not continuing permission to alter preserved data under the current restrictions. Matching container/volume/UUID metadata is identity evidence, not a write allocation.

Original service availability might be recoverable from the stopped container and named volume, but this is **unverified**. Exit code 0, matching image and backup hash do not prove recoverability, complete schema state, grant usability, SQL health or compatibility of a future run.

**Can it be restored without modifying retained evidence?** No such guarantee is established for an in-place restart. MySQL startup must be treated as potentially writing its read-write data directory/recovery/metadata/log state; Compose also schedules root TLS healthcheck database connections. It is not a read-only preservation action. Starting the original cannot be assumed to preserve all evidence bytes even if application records are intended to remain logically unchanged. The host helper's log/backup overwrites add a separate risk.

A possible preservation-oriented approach is an authorized offline snapshot/copy with verified custody, leaving the original untouched, followed by recovery/testing on an independently approved clone or a fresh target restored from an approved artifact. **No approach is selected or executed here.** The logical service dump alone is insufficient to reconstruct the original full six-fixture environment, accounts, failed-schema evidence and inventory. Any new endpoint/schema/project/volume, trust setup, credentials, identity or harness changes require their own approval and evidence; current helpers hardcode the old target.

The authority must explicitly decide the preservation requirement (original physical state versus logical recovery), recovery source, original-versus-copy access, identity/inventory issuance, target allocation, evidence custody and recovery ownership. No retention period, recovery objective or provisioning capability is assumed.

## 7. Required confirmations and who can authorize them

The [adopted governance](m1-review-governance-model.md) establishes the Business Owner as the only current human decision-maker. Technical/Security/Infrastructure labels remain review responsibilities and pending sign-off placeholders, not appointments of ChatGPT/Codex as institutional authorities. Prior owner authorization of local provisioning on 14 December 2026 does not supply the new recovery/write approvals. This task explicitly authorizes inspection only.

| Responsibility | Exact confirmation needed | Current status |
| --- | --- | --- |
| Business Owner / formal project authority | Appoint or identify authorized operator/inventory/evidence/recovery roles; approve precise preservation/restoration and later verification scopes, boundaries and conditions | **PENDING**; no restoration/provisioning/write authorization in this task |
| Infrastructure Authority / authorized DBA/operator | Establish mandate; certify nonproduction/nonshared ownership, exact target and protected original; validate recoverable source/storage/port/network/identity; own startup/recovery/rollback and separate writable fixture allocation | **PENDING — identity/mandate not established** |
| Technical review | Review immutable artifact/schema history and target/harness compatibility; prevent old helper log overwrites/fixture reuse; define exact TI-01 tests, row-count/transaction/concurrency evidence and stop conditions | **PENDING**; no execution authorization inferred |
| Security review | Confirm inventory provenance, custodial access, TLS/key/secret handling, separate accounts/grants, D-E disposition as applicable and allowed database connection/write boundaries | **PENDING**; file modes/client names are not approval |
| Evidence/inventory custodian | Recover authenticated original inventory or obtain explicit new issuance; preserve original logs/backup/volume and record fingerprints/access/recovery decision provenance | **UNASSIGNED / PENDING** |
| Required external human authority | Supply actual identity/delegation and review if organizational policy, contract, regulation or production risk requires it | **Applicability/confirmation unresolved**; AI advice is not a substitute |

No particular named infrastructure authority can be cited from the repository. The Business Owner must establish the relevant mandate or record the required authority participation explicitly. This assessment cannot silently merge pending roles into Business Owner approval or waive required independent human review. All D-A–F decisions and pending statuses remain unchanged.

## 8. Ordered restoration and preflight checklist — not executed

Each stage is conditional on explicit authorization; inclusion here grants no permission. **Before any database connection**, complete stages 1–6 and approve stage 7. **Before test writes**, complete stages 7–11 and obtain the specific write release in stage 12.

| Order / boundary | Required check and evidence | Fail/stop condition |
| --- | --- | --- |
| 1. Authority and allocation, offline | Record authorized human mandate, preservation goal, exact recovery action scope and responsible operator/custodian. Identify original protected assets and a proposed separate verification allocation. | Missing authority, unclear original-versus-copy boundary or shared/production use: stop. |
| 2. Preserve originals before startup | Approve and evidence an offline preservation/archive/snapshot method with hashes, access controls and recovery source provenance. Leave original volume, logs, backups, keys and metadata intact. | No verified preservation method/custody: no in-place start or restore. No snapshot/copy is performed by this assessment. |
| 3. Inventory authority | Recover a trustworthy original copy with provenance, or explicitly approve a **new** inventory issuance based on independent target ownership/identity evidence. Validate expected format, exact target scope, ownership, read-only permissions and directory-chain control outside the checkout. Choose durable custody; no path/default is invented here. | No authority/copy/new issuance: do not reconstruct tuples from source or an answering server. Existing readable-file/grep checks alone are insufficient custodial proof. |
| 4. Offline target identity/configuration | Match approved container/project, exact image digest, dedicated volume mapping, loopback endpoint, separate network and designated schemas to the inventory/allocation. Check that the selected plan cannot write the original data path or another ERP service. Review current hardcoded helper/IT endpoint restrictions. | Unknown/overlapping data path, endpoint, inventory mismatch or attempted guard weakening: stop. |
| 5. TLS, credentials and runner readiness | Inspect public certificate validity/SAN/CA and approved secret/trust-store access without exposure. Review how a new target obtains separate migration/runtime/inspection access. For later Java verification, explicitly check JDK 21/JAVA_HOME and repository wrapper/dependencies. Use new protected evidence paths. | Expired/mismatched/untrusted material, unsafe secret handling or unapproved account changes: stop. No installation/configuration change is implied. |
| 6. Startup/recovery approval | Approve the exact recovery source/destination, storage/identity handling and stopping/recovery procedure. Account for automatic writes on startup and Compose healthchecks that connect as root. | Do not treat helper `up --wait` as a connection-free read-only action; any startup/health connection needs scope authorization. |
| 7. Authorize first read-only connections | Authorize the specified identified-target health/inspection/TLS/identity/grant/history connections **before** executing approved startup/recovery actions that initiate them. Only then may the separately authorized startup/recovery procedure and its defined healthchecks proceed. Independently expected endpoint/identity must precede contact; credentials use secure option files/secrets. Any SQL restore/setup writes need their own explicit authorization; a read-only connection release does not permit them. | No first-connection approval or expected identity: no connection, including automatic healthchecks. Do not use application retrieval/history methods as “read-only SQL” probes. |
| 8. Live identity/TLS comparison | In the future approved session, observe exact MySQL 8.4 patch, server UUID, DATABASE(), CURRENT_USER(), TLS identity/session and isolation/driver settings; match all to the authoritative inventory and allocated container/volume/schema. | Any discrepancy, absence of TLS verification, unexpected account or unidentified database: disconnect/stop before writes. No such values are freshly observed here. |
| 9. Schema/history integrity | Read migration history/checksums and schema metadata on the approved target; verify V1–V3 and binary tenant collations/FKs. Preserve failed-history/partial-DDL evidence on the original. | Drift, unknown objects or failed migration state outside approved recovery expectations: stop; no clean/repair/automatic migration. |
| 10. Actual grant separation | Read effective grants/identities and review the plan for later positive/negative runtime and migration/immutable-operation probes. Mutating test probes wait for stage 12; reading grants is not execution evidence that those probes pass. Retain D-E locking review and shared-account/application-ownership distinction. | Do not add privileges to make a probe pass or assume restore-schema read grants authorize quarantine UPDATE. |
| 11. Test isolation and evidence plan | Confirm a separately allocated writable fixture/schema/instance; seed only synthetic approved data after write release. Review exact current-code test selector, independent transaction/concurrency assertions, new output files and side effects. Avoid helper actions that overwrite old logs/backup. | Borrowing “clean”/restore/service fixtures without allocation, writing original evidence or invoking old destructive/setup flows: stop. |
| 12. Specific database write release | Record human authorization tying verified target/inventory, allowed fixture mutations, runtime/setup identity boundary, test cases and evidence paths to TI-01 verification. A signed/readiness decision is not a successful test. | Any missing prior check, authorization or preservation condition: writes prohibited. Current task provides **no** release. |

Stages involving recovery or setup remain outside the blocked verification task unless separately authorized. An approved restoration stage does not automatically authorize migrations, grants or application/test writes. Successful future execution must record its own results; no preflight checklist converts Review 04 into VERIFIED.

## 9. Conditions for future writes and remaining unresolved facts

Database writes are permitted only after an explicit authorized target allocation, authoritative inventory and approved preservation/recovery/first-connection process exist, live checks match them, restricted-account/schema readiness is evidenced, and the precise test write scope is formally released. The old UUID/name, presence of credentials, historical test passes, readable backup or a container with a “disposable” label cannot supply that authority.

Still unresolved: human Infrastructure Authority/inventory custodian and mandate; authoritative recovery or new issuance of allowlist; complete recovery/preservation approach; independent writable TI-01 target; current live patch/schema/history/TLS/accounts/grants; whether full original-environment recovery is possible from preserved assets; fixture/harness changes and exact future approval boundaries. This assessment establishes no new organizational, statutory, financial or retention policy.

The original backup SHA-256 match and image/volume presence are positive recovery inputs. They do not overcome the known authority/inventory/allocation blockers. Therefore the final classification is **BLOCKED**, rather than READY FOR AUTHORIZED RESTORATION.

## 10. Preservation verification and project status

Selected retained evidence fingerprints:

| Artifact under `docker/mysql-acceptance/.private/` | SHA-256 |
| --- | --- |
| `backup.sql` | `d7b88abfd8c65404da7e5edfc85c136e88f3723c279a499042dcecd5c8d52680` |
| `restored.sql` | `82d1f9cd2eae2fa23eb9d2aabf4da228d3573af49ae5c92212b3b613c633935b` |
| `flyway-verification.2jJ1EgsG` | `146dfbed51244a194adf782fd4a0d752dcd7d7caaa24a7bf743fa42150c05a12` |
| `service-tests.log` | `939983feda66442fd2507fd6feff8b9b6b9efbb3f35d71aa7f585425e71dc06c` |
| `restore-tests.log` | `aada53490f9b6c57f906351f8ffa4eb0029e16d3ce2c0ec913405aef0786bde5` |

Source/document/evidence fingerprints were compared before and after this task; only this requested document was created. Hashing preserves file identity evidence, not live database consistency or institutional custody. No database was contacted, no test was run, no restoration was attempted and no infrastructure/credential/grant/volume/allowlist change occurred. Public certificate/selected Docker metadata inspection does not establish server readiness.

**Status: BLOCKED. TI-01 remains open and its MySQL verification NOT VERIFIED. T1 and M1 remain open. M2 remains unauthorized.**
