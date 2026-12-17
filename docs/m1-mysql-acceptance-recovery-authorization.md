# EFS M1 MySQL acceptance environment — recovery authorization package

> **Governance reconciliation, 17 December 2026.** Named authority, institutional sign-off, mandate and external ratification fields below are historical and non-operative as EFS approval stages. The [current governance](m1-review-governance-model.md#current-governance--17-december-2026) applies. Preserve all recorded Business Owner decisions, substantive evidence requirements, operational controls and applicable execution boundaries.

Prepared: **15 December 2026**. Package reference: **EFS-M1-MYSQL-RECOVERY**. Business Owner decisions recorded: **15 December 2026**. **Business scope approved as below — no recovery, provisioning, connection or write execution release granted.**

## 1. Purpose, authority and current status

Obtain separate, evidence-backed decisions on the blocked MySQL acceptance environment so an explicitly authorized operator can eventually perform only the approved recovery/target preparation and post-remediation TI-01 verification. Preparing or circulating this document authorizes no execution. Business Owner decisions D1, D2, D3, D5 and D6 are **APPROVED**; D4 is **APPROVED IN PRINCIPLE**, all dated **15 December 2026**. Infrastructure confirmation, Technical review, Security review and all operation-specific approvals remain **PENDING**; all execution releases remain **NOT RELEASED**. These identifiers are local to this package and do not amend Business Owner decisions D-A–D-F or other project decision identifiers.

Under the [adopted governance model](m1-review-governance-model.md), the Business Owner is the only current human decision-maker. Codex supplies evidence verification; ChatGPT supplies independent advisory challenge and recommendations. Neither becomes an institutional Infrastructure, Technical or Security Authority, approves its own implementation, or provides certification. Reviewer identity, mandate and any required independent human participation must be established explicitly. A person covering multiple roles must have each mandate recorded; no role consolidation or exemption is inferred.

**Environment readiness remains BLOCKED. TI-01 MySQL verification remains NOT VERIFIED. T1 and M1 remain open. M2 remains unauthorized.** Prior Business Owner D-A–D-F approvals dated 14 December 2026 remain limited to their recorded scope. They do not supply any new recovery approval.

## 2. Source register and established facts

| Ref | Source / precise review location | Use and limit |
| --- | --- | --- |
| S1 | [MySQL recovery readiness](m1-mysql-acceptance-environment-readiness.md), §§1/3–9 | Exact inventory, missing authority/allowlist, protected assets, operation dependencies and blocked status |
| S2 | [Review 04](m1-evidence-review-04-mysql-quarantine-verification.md), §§1–2/4–8 | Blocked current-quarantine verification, zero executed MySQL tests and exact prerequisites |
| S3 | [M1 acceptance report](m1-acceptance-report.md), “Authorized local Docker acceptance”, “Limits and remaining gate work” | Historical engine/grant/migration/recovery evidence and limitations; not current readiness |
| S4 | [Formal authority review package](m1-authority-review-package.md), §§1–2/6–9 | Pending specialist authority reviews, evidence obligations and milestone boundaries |
| S5 | [Authority feedback register](m1-authority-review-feedback-register.md), §§1–3/7–8/10 | Independent outcomes, conditions, resolution evidence and ratification fields; no missing feedback interpreted as approval |
| S6 | [Review governance](m1-review-governance-model.md), §§1–5 | Human decision versus AI evidence/advice and required independent-human limitations |
| S7 | [Local MySQL README](../docker/mysql-acceptance/README.md), §§Privileges/Tests and recovery, inventory/preservation paragraphs | Fixed target conventions, separate accounts, data/log side effects and no default destructive cleanup |
| S8 | [Implementation plan](implementation-plan.md), Gate 0–4/stopping rules; [planning log](planning-decision-log.md), local acceptance, D-D/D-E/D-F and adopted governance entries | Technical acceptance obligations, pending decisions and historical authorizations; no new execution mandate |
| S9 | [Planning decision log](planning-decision-log.md), “Business Owner approval of MySQL acceptance recovery decisions D1–D6 — 15 December 2026” | Explicit supplied Business Owner decisions only; no institutional approval or operation release |

Applicable parent/service AGENTS instructions and persistent project memory were inspected. Historical evidence and prior decision history are preserved; only the four governance records identified in §9 are updated. This task inspected documents only: it did not recheck Docker metadata, artifacts, credentials, server health or database state. The following facts reproduce S1/S2 observations rather than claim a new environment inspection:

- The original container **`efs-m1-acceptance-mysql-1` is stopped**. Its matching image digest `mysql@sha256:32e5836cf9530d670b55a27114f647c7d6bca27efacb87b47f83b41e7362c378` and named volume **`efs-m1-acceptance_data` exist** in the recorded inspection.
- The retained `.private/backup.sql` SHA-256 **`d7b88abfd8c65404da7e5edfc85c136e88f3723c279a499042dcecd5c8d52680` matches the acceptance report**. This is a logical service-schema backup, not a complete six-schema/physical/account/secret/inventory recovery package.
- The allowlist referenced by `.private/inventory-path`, **`/tmp/efs-m1-inventory-elb_58vr/allowlist`**, is missing. **No authoritative allowlist copy or appointed human custodian has been established.** Source code and historical endpoint/UUID/schema fields are not a recovered authorization artifact.
- **No independently allocated writable TI-01 target is established.** The six old schemas are retained migration/service/restore/failure fixtures, not automatically reusable test space.
- At the S1/S2 inspections, recovery mandates and preservation decisions were unresolved. The Business Owner has now recorded the D1–D6 scope below: preserve originals and pursue a separate target. **Operational mandates, authority confirmations and connection/write approvals remain unresolved.** Restarting the original MySQL container cannot be assumed to preserve the read-write volume byte-for-byte. Startup may change engine state and automatically initiates configured healthcheck database connections.
- During blocked Verification 01, its subsequent recovery-readiness assessment and this package preparation, **no database connection, restoration, testing or environment change occurred**. Earlier historical acceptance tests/restores remain recorded in S3; this statement does not deny those earlier executions.

No current server patch, effective database/account identity, TLS session, actual grants or recoverability is newly verified. No authority approval follows from the existence of container/image/volume, possession of credentials, a backup hash match or a filename containing “disposable”.

## 3. Business Owner decisions — 15 December 2026

Authority: explicit Business Owner instruction in the current conversation, formally recorded in S9. Approver: **Business Owner**; no personal identity or signature supplied. These are Business Owner decisions only, not institutional Infrastructure, Technical or Security approvals. D4 retains the distinct supplied outcome **APPROVED IN PRINCIPLE**; it is not a completed allocation or an authority review outcome.

### D1 — Recovery mandate

**Business Owner: APPROVED — 15 December 2026.**

- Do not restart, restore, or modify the original acceptance container or volume.
- Preserve the original volume and matching backup as retained evidence.
- Authorize pursuing a separate disposable MySQL 8.4 target.
- Original-environment recovery requires a separate future decision.

**Required evidence and responsibility:** Infrastructure must identify the separate-target owner/operator and preservation procedure; Technical and Security must review its effects. Original recovery has no mandate under this decision. Any future original-environment operation requires a separate decision as well as applicable reviews and operation releases.

**Infrastructure confirmation: PENDING. Technical review: PENDING. Security review: PENDING.**

### D2 — Allowlist custody

**Business Owner: APPROVED — 15 December 2026.**

- The missing allowlist must come from an authoritative source.
- Infrastructure must identify its custodian and verify authenticity and integrity.
- Reconstruction from assumptions, logs, or guessed values is prohibited.
- If no authoritative copy exists, original-environment recovery remains blocked.
- The separate target must have independently documented and approved access controls.

This approval establishes the custody requirement only. It does not identify an actual custodian or authorize creating a replacement allowlist. **Authoritative allowlist source and custodian: UNRESOLVED.**

**Required evidence and responsibility:** Infrastructure must supply authoritative provenance, custodian mandate and integrity/authenticity evidence; Security must review trust/access and Technical must review guard compatibility. A pointer, generator, historical UUID or expected tuple format is not an authoritative allowlist. Separate-target access controls need their own documented approval and do not recover the missing historical artifact.

**Infrastructure confirmation: PENDING. Technical review: PENDING. Security review: PENDING.**

### D3 — Retained-data preservation

**Business Owner: APPROVED — 15 December 2026.**

- Preserve the original volume, backup, fixtures, logs, and reports as retained evidence.
- Do not use retained fixtures as writable test data.
- Require verified preservation evidence before any separately authorized operation that could affect retained data.
- Use newly generated synthetic fixtures for the separate target.

**Required evidence and responsibility:** Infrastructure must document asset boundaries, custody, fingerprints and a verified preservation method; Technical and Security review completeness and access. The appropriate copy/snapshot method and any operation permission remain pending; no copy or snapshot is claimed. A logical backup hash match does not prove full physical recovery.

**Infrastructure confirmation: PENDING. Technical review: PENDING. Security review: PENDING.**

### D4 — Writable verification target

**Business Owner: APPROVED IN PRINCIPLE — 15 December 2026.**

- Approve allocation of a separate disposable MySQL 8.4 verification target in principle.
- Require documented image digest, environment inventory, isolated storage, dedicated schema, separate migration/runtime accounts, synthetic fixtures, and network isolation.
- Infrastructure must establish and verify the target before it is used.

**Allocation and verification: PENDING.** The target is not established as allocated, provisioned, writable, or verified. This decision supplies no provisioning or execution release.

**Required evidence and responsibility:** Infrastructure supplies actual target/owner/credential-custodian and isolation inventory, expected endpoint/server/schema identity and MySQL 8.4 image digest. Security reviews TLS, credentials and account boundaries; Technical reviews immutable V1–V3 compatibility, synthetic fixtures and harness selectors. Existing helpers may hardcode old targets and overwrite logs; their suitability must be reviewed before use. No new target identity is invented.

**Infrastructure confirmation: PENDING. Technical review: PENDING. Security review: PENDING.**

### D5 — Connection and write authorization

**Business Owner: APPROVED — 15 December 2026.**

- Environment metadata inspection, database connections, healthchecks, schema initialization, migrations, integration-test writes, and destructive test operations require distinct applicable approvals.
- No database connection, including automatic healthchecks, is authorized without explicit permission.
- Test writes are permitted in principle only against the separately allocated and verified disposable target, after required operation-specific approvals.
- No writes to the original environment are authorized.

This decision is **not** authorization to connect, initialize, migrate, or execute tests now. All operation-specific approvals and execution releases remain **PENDING / NOT RELEASED**.

**Required evidence and responsibility:** Each §5 operation needs its own actual approver mandate, operator, target/account scope, procedure, prerequisites, expected/prohibited effects, stop conditions and new evidence path. Infrastructure, Technical and Security reviews remain required. Startup with automatic healthchecks requires prior explicit connection permission. Unexpected failures do not authorize repair or privilege expansion.

**Infrastructure confirmation: PENDING. Technical review: PENDING. Security review: PENDING.**

### D6 — Recovery and acceptance ownership

**Business Owner: APPROVED — 15 December 2026.**

- **Business Owner:** acceptance objective, preservation expectations, and final business decisions.
- **Infrastructure:** environment inventory, custody, isolation, and authorized recovery execution.
- **Technical:** schema compatibility, migration safety, SQL verification, and test design.
- **Security:** authentication, TLS, credentials custody, and privilege boundaries.

Actual named reviewers and their institutional approvals remain **PENDING**. AI-assisted reviews are not substitutes for those approvals.

**Required evidence and responsibility:** Infrastructure reviews inventory/custody/isolation/preservation; Technical reviews schema, migrations, current SQL ownership predicates, row counts, independent transactions, rollback and concurrency tests; Security reviews authentication, TLS, secrets and least privilege. Required mandates, actual reviewer identities and formal review outcomes remain pending. TI-01 remains NOT VERIFIED until post-remediation MySQL tests actually pass and evidence/limitations receive recorded review.

**Infrastructure confirmation: PENDING. Technical review: PENDING. Security review: PENDING.**

## 4. Protected-asset baseline for D3

The Business Owner approved preservation of every original asset below under D1/D3. Preservation-method verification and applicable authority reviews remain pending. Record any separately authorized verified working copy separately; no potentially altering operation is released. No retention period or deletion entitlement is introduced.

| Protected original | Required decision/evidence before any handling with possible changes |
| --- | --- |
| `efs-m1-acceptance_data`, mapped read-write to `/var/lib/mysql`; original stopped container configuration/identity | Physical versus logical preservation requirement; source/destination/storage identities; verified preservation method and named recovery supervisor. No in-place startup is presumed safe. |
| All six schemas: `ef_verify_clean`, `ef_verify_managed`, `ef_verify_unmanaged`, `ef_verify_failure`, `ef_verify_service`, `ef_verify_restore` | Preserve history, sentinel, failed DDL/history, controls, relationships and accumulated synthetic diagnostics. No migration repair, cleanup or reused restore destination is implied. |
| `.private/backup.sql` and `.private/restored.sql` | Keep distinct byte identities and provenance. Backup hash match is preserved; service dump is not full accounts/inventory/physical-state recovery. Do not replace an original with a comparison artifact. |
| `.private/flyway-verification.2jJ1EgsG`, `service-tests.log`, `restore-tests.log`, `last-command-error.log`, existing run reports | Separate new result paths and custody; preserve failed and successful evidence. Current helper can overwrite old files, including on failure. |
| `.private/{uuid,inventory-path,provisioned}` and missing inventory's recorded provenance | Preserve original metadata; missing file remains unresolved, not recreated from inferred historical fields. New-target records must not masquerade as old provisioning state. |
| `.env`, account files, credentials material, CA/server keys/certificates and trust store | Security-approved restricted custody/access and secure delivery only; no secret values in approval records, logs or circulated package. No permission change/rotation is authorized here. |
| Existing reviews, acceptance/planning/governance/feedback records; immutable V1–V3 artifacts | Preserve history and evidence binding. Historical evidence and prior approvals are preserved; this documentation update records only the supplied recovery Business Owner decisions and their pending dependencies. |

Any future authorization to handle a working copy must identify that copy and explicitly exclude the original. Original-volume alteration cannot be authorized implicitly by approving a new target, test run, copy or preservation recommendation.

## 5. Per-operation permission and release register — D5

All operation-specific approvals remain **PENDING** and execution releases **NOT RELEASED**, notwithstanding the Business Owner scope decisions above. Original-container/volume recovery is prohibited under D1 pending a separate future decision. The listed evidence is required for review, not an execution recipe. Applicable operation approvals must identify actual approver mandate, operator, target/artifact, allowed effects, conditions, decision date and formal reference; none is prefilled. NOT APPLICABLE needs an explicit rationale, not an empty cell.

| Operation ID | Separate permission requested / boundary | Required evidence and dependency | Required review/authorization | Status |
| --- | --- | --- | --- | --- |
| OP-01 | Inspect specified environment/filesystem/container metadata without DB connection | Named read-only scope; no secret/configuration dump, helper connections or error-log overwrites | BO scope; IA/SA boundary review | PENDING / NOT RELEASED for future environment work; this task only prepares documentation |
| OP-02 | Preserve evidence by approved offline copy/archive/snapshot | D3 approved source/destination, original exclusion, integrity/custody/access method | BO and IA execution mandate; TA/SA evidence review | PENDING / NOT RELEASED |
| OP-03 | Handle an authenticated recovered allowlist copy | D2 authoritative source/custodian/authenticity/integrity and approved handling path; no reconstruction or metadata overwrite | IA custodian, SA trust, TA guard review; formal BO scope | PENDING / NOT RELEASED; original source UNRESOLVED |
| OP-04 | Start the separately approved target/working instance only; original-container/volume recovery excluded by D1 | D1/D3 exact mandate/procedure, D4 where applicable; preservation controls; OP-06 granted **before** any automatic healthcheck connection | BO formal mandate; IA execution/supervision; TA/SA review | PENDING / NOT RELEASED |
| OP-05 | Provision an independently allocated MySQL 8.4 environment | D4 target/ownership/storage/network allocation and approved setup plan; no retained resource reuse | BO allocation/provisioning scope; IA operator; TA/SA design review | PENDING / NOT RELEASED |
| OP-06 | Connect to the named database for specified read-only identity/TLS/grant/history inspection | Trusted expected endpoint/inventory, secret/CA handling and effective-account scope. Includes any automatic root healthcheck; no application reads that append audit, DDL or test writes | BO explicit connection scope; IA/SA target/access confirmation; TA query-purpose review | PENDING / NOT RELEASED |
| OP-07 | Initialize a schema or synthetic setup fixtures | Approved writable target, expected starting objects, setup account and fixture effects; OP-06 plus specific write authorization, not runtime connection permission alone | BO explicit setup scope; IA executor; TA/SA review | PENDING / NOT RELEASED |
| OP-08 | Restore an approved backup into an approved working destination | D3 recovery artifact/provenance and validated target separation, expected effects and recovery stop plan; SQL restore writes explicitly covered | BO restore/write scope; IA recovery mandate; TA/SA review | PENDING / NOT RELEASED |
| OP-09 | Execute specified V1–V3 migrations/validation | Exact immutable files, target/history/backup preflight and dedicated migration identity. No inferred clean/repair or transactional-DDL rollback | BO migration scope; IA operator; TA compatibility and SA account review | PENDING / NOT RELEASED |
| OP-10 | Create/change target credentials, accounts, grants or trust/configuration, if actually needed | Separate exact setup request, credential custodian and least-privilege justification; D-E and migration/runtime separation retained. No grant expansion to make tests pass | BO explicit scope; IA setup mandate; SA/TA review | PENDING / NOT RELEASED; not supplied by provisioning/test approval alone |
| OP-11 | Run destructive TI-01 integration tests on allocated synthetic fixtures | Live identity/schema/grant checks already passed; exact code/method/fixtures, intentional corrupt/delete/conflict mutations, transaction/concurrency assertions, new logs and stop conditions | BO explicit test-write release; IA target confirmation; TA/SA verification criteria review | PENDING / NOT RELEASED |
| OP-12 | Independently review and record actual recovery/test results | Sanitized run evidence, exact target/account/artifact/method/results and unresolved defects; custodial references | Independent advisory review plus BO formal outcome; required human authorities separately | PENDING; no verification/acceptance outcome recorded |

No operation above includes deleting the original volume, resetting/repairing retained migration history, overwriting old backups/logs, production/shared access or unrelated M1/M2 implementation. Cleanup, expanded privileges or changed targets require a separate explicit decision; an unexpected failure is a stop condition, not permission to repair it automatically.

## 6. Required sequential decision and execution workflow

Stages are distinct. A completed review stage is not an implied execution release. Missing evidence/authority stops the affected path; approving a later stage cannot silently cure an unmet earlier dependency.

| Stage | Required actor and action | Required output before advancing | Current status |
| --- | --- | --- | --- |
| 1 | **Business Owner confirms the acceptance objective and preservation expectations.** | D1/D3 preserve originals and pursue a separate target; no execution release | BO APPROVED — 15 December 2026 |
| 2 | **Infrastructure identifies the recovery owner, authoritative allowlist custodian and available target.** | Actual mandates; D2 source/custody; D4 target/allocation/protection evidence. If no authoritative original copy exists, retain D2 UNRESOLVED and stop original-target release | PENDING |
| 3 | **Security reviews identity, access and secret-handling arrangements.** | Recorded scoped review of inventory/TLS/credentials/account boundaries, protected originals and required independent-human participation | PENDING |
| 4 | **Technical Authority reviews database isolation, schema, migrations and test design.** | Accepted procedure/selector/artifact and test-effect/evidence plan; no historical result substituted for current MySQL tests | PENDING |
| 5 | **Explicit approvals are recorded.** | BO D1–D6 outcomes recorded; actual authority mandates/reviews, satisfied conditions and per-operation releases still required | BO decisions recorded; authority/operation approvals PENDING |
| 6 | **Only then may an authorized operator provision the separately approved target. Original recovery requires a separate future decision.** | Evidence of only released actions, preserved originals and target identity/readiness; first connections/healthchecks and setup/restore/migrations require their own applicable permissions | NOT RELEASED |
| 7 | **Post-remediation TI-01 verification runs against the authorized target.** | OP-11 release after live preflight; actual MySQL version/identity/accounts, named methods/counts, row-count/transaction/race/grant assertions and limits in new logs | NOT RELEASED; TI-01 NOT VERIFIED |
| 8 | **Results are independently reviewed and recorded.** | Codex evidence; independent advisory sufficiency challenge and recommendation; required human reviews and BO formal decision, rationale/conditions/evidence references | PENDING; no milestone closure inferred |

The AI-assisted workflow does not waive institutional human review requirements. All unresolved mandatory blockers and any conditional applicability must retain explicit disposition; scope approval is not a passing test.

## 7. Approval record — Business Owner decisions only; operation releases pending

### Individual decisions

Fill only from actual supplied human decisions. The supplied Business Owner approval date is 15 December 2026; the preparation date alone would not establish approval. Record authority-specific opinions separately; one approver's outcome cannot populate another's field.

| Decision | BO outcome/reference | Infrastructure outcome/reference | Technical outcome/reference | Security outcome/reference | Accountable operator/custodian | Actual approver identity/mandate and decision date | Decision, rationale, conditions, dependencies and evidence |
| --- | --- | --- | --- | --- | --- | --- | --- |
| D1 | APPROVED — 15 December 2026; S9 | PENDING | PENDING | PENDING | PENDING | Business Owner role; 15 December 2026; no personal signature supplied | §3 D1; required authority evidence and all OP releases pending |
| D2 | APPROVED — 15 December 2026; S9 | PENDING | PENDING | PENDING | UNRESOLVED custodian | Business Owner role; 15 December 2026; no personal signature supplied | §3 D2; required authority evidence and all OP releases pending |
| D3 | APPROVED — 15 December 2026; S9 | PENDING | PENDING | PENDING | PENDING | Business Owner role; 15 December 2026; no personal signature supplied | §3 D3; required authority evidence and all OP releases pending |
| D4 | APPROVED IN PRINCIPLE — 15 December 2026; S9 | PENDING | PENDING | PENDING | PENDING | Business Owner role; 15 December 2026; no personal signature supplied | §3 D4; required authority evidence and all OP releases pending |
| D5 | APPROVED — 15 December 2026; S9 | PENDING | PENDING | PENDING | PENDING | Business Owner role; 15 December 2026; no personal signature supplied | §3 D5; required authority evidence and all OP releases pending |
| D6 | APPROVED — 15 December 2026; S9 | PENDING | PENDING | PENDING | PENDING | Business Owner role; 15 December 2026; no personal signature supplied | §3 D6; required authority evidence and all OP releases pending |

### Per-operation execution release template

For **each** OP ID, create a separate actual record covering the fields below; this unpopulated template releases none:

| Field | Record |
| --- | --- |
| OP ID / exact proposed procedure and artifact reference | PENDING |
| Human authorizer identity, mandate and actual date | PENDING |
| Executing operator / supervisor / responsible reviewer | PENDING |
| Exact allowed target/inventory/account scope and excluded original assets | PENDING |
| Required D1–D6/authority decisions and conditions satisfied | PENDING |
| Authorized effects, prohibited effects and stop conditions | PENDING |
| Credential custody / secure delivery reference, without values | PENDING |
| New evidence path, custodian and preservation references | PENDING |
| Formal approval/signature reference and outcome | PENDING |
| Execution release and subsequent actual execution evidence | NOT RELEASED / PENDING |

All 22 S5 baseline open-item entries remain unchanged. S4/S5 receive linked records of these Business Owner decisions only; existing institutional approval and ratification fields remain pending. Related recovery work concerns evidence custody/recovery/grants/evidence integrity/target execution (including O-02/O-03/O-04/O-11/O-21), but no item is marked resolved here. This package is not an amendment to pending T1 ratification or a package-wide sign-off.

## 8. Exact prerequisites before any recovery or database write

**Original recovery is not authorized:** D1 requires a separate future decision before that path can be reconsidered.

**Before separate-target provisioning:** BO scope and preservation expectations are recorded; actual responsible authorities/operator/custodians established; applicable D1–D4/D6 outcomes and evidence accepted; original assets protected by an approved D3 procedure; target/source/inventory boundaries authoritative; exact D5 recovery/provisioning/copy/first-connection operations released. Automatic healthcheck connections must be authorized before a start that enables them. If the original allowlist has no authoritative source, that dependency remains unresolved and blocks the affected original-target path. No inferred file reconstruction is an acceptable workaround.

**Before any database test write:** the above relevant conditions remain satisfied; an explicitly writable, disposable nonproduction/nonshared TI-01 target is allocated; separately authorized read-only preflight confirms actual MySQL 8.4 patch, host/port, UUID, DATABASE(), CURRENT_USER(), TLS, V1–V3 history/schema/collations/FKs and applicable runtime/migration separation. Any schema initialization, SQL restore, account change or migration must have its own prior permission and evidence. Technical/Security reviews must accept exact current-code authorization/owner/reference, integrity, independent-transaction, rollback, repeated/zero-row and concurrent-update test assertions. Then OP-11 needs a specific recorded test-write release with new evidence paths and preserved originals. No live check or required result is claimed in this document.

Fresh output paths must avoid old helper overwrite behavior. Application “reads” may append access audit events and therefore are not covered by read-only SQL inspection permission. Any unexpected target, privilege, history or preservation discrepancy stops execution; it does not authorize provisioning, repairs, schema/grant changes or broader testing.

No recovery approval can mark TI-01 VERIFIED without actual passing post-remediation MySQL evidence and recorded review. Passing TI-01 later will not resolve external log-consumer compatibility, concurrent HTTP mixed-tenant/assembled-path coverage, broader authorization/error-disclosure or other M1 gaps automatically.

## 9. Preparation history, approval update and final status

**Initial package preparation (historical):** Created only `docs/m1-mysql-acceptance-recovery-authorization.md`. Existing required sources, planning/acceptance/governance/feedback decisions and technical files were left unchanged. No database or infrastructure operation, Docker command, allowlist reconstruction, SQL, test, backup restoration, volume copying, credential/grant/configuration change or Git command occurred. No new environment observation, test result, reviewer identity, approval date or signature is invented. The package was prepared, not circulated through an external messaging tool.

**15 December 2026 approval update:** Recorded the explicitly supplied Business Owner decisions in this package and the planning decision log, with corresponding references in the authority review package and feedback register. No historical report, acceptance conclusion, D-A–D-F decision, baseline open item, technical file or retained artifact was changed. No environment operation, database connection/healthcheck, SQL, test, recovery, allowlist reconstruction or Git operation was performed. No execution permission is inferred.

| Current status | Record |
| --- | --- |
| Business Owner D1 / D2 / D3 / D5 / D6 | APPROVED — 15 December 2026 |
| Business Owner D4 | APPROVED IN PRINCIPLE — 15 December 2026 |
| Infrastructure confirmation | PENDING |
| Technical review | PENDING |
| Security review | PENDING |
| Authoritative allowlist custodian | UNRESOLVED |
| Separate disposable target allocation and verification | PENDING |
| Operation-specific connection/write approvals | PENDING; all execution releases NOT RELEASED |
| Environment execution readiness | BLOCKED |
| TI-01 MySQL verification | NOT VERIFIED |
| T1 / M1 | OPEN / OPEN |
| M2 | NOT AUTHORIZED |
