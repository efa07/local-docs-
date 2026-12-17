# Proposed M1 acceptance-scope decision matrix — T1

**Status:** Historical scope matrix with D-A–D-F Business Owner approvals and a later **BO-M1-06 Business Owner-approved M1-19 scope update dated 15 December 2026**. Actual M1-19 smoke evidence remains pending. Earlier TA/SA/IA ratification fields are historical and non-operative. Other proposed rows retain their recorded status. **T1 OPEN; M1 OPEN; M2 NOT AUTHORIZED.** See the dated [planning log](planning-decision-log.md) and addendum below.

## Standalone identity scope — Business Owner direction, 16 December 2026

The [M1–M6 roadmap](implementation-roadmap.md) applies D-B to two stages. **M1-07** retains independent JWT validation and trusted tenant/actor, role and permission checks with deny-by-default results. Retain outstanding decisions on applicable local assembled signed-request and MySQL evidence. Use controlled signing keys and signed fixtures through the actual local JWT path for M1-07, including expiration and other applicable timestamp checks. The placeholder cannot stand in for those tests. The proposed non-production adapter adds evidence for explicit selection, fixture isolation, failure on production selection, deterministic attributed actions and negative tests for missing identity, invalid tenant, unauthorized roles, cross-tenant use and self-approval. The [technical requirements](technical-requirements.md#standalone-identity-and-security-boundary) specify the boundary. **M1-24/P8** real issuer, membership, scoped roles, key lifecycle, gateway and negative integration evidence is scheduled for M6 after standalone functional completion. It remains required for protected production access.

Existing rows, evidence gaps, conditions and recorded dispositions apply. The scope decision supplies no new verification, including for M1-19, M1-07 or M1-24, and leaves all M1 controls in force. Legacy reviewer labels are preserved as history. Record current technical/security analysis, evidence and acceptance with the internal roles in the [planning log](planning-decision-log.md). **M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. M2 NOT AUTHORIZED.**

## Current use of historical approval fields — 17 December 2026

Use the following cross-reference when reading the historical reviewer columns and pending approval fields in §§3–8, the retained T1 text in §9, §10 and the M1-19 addendum. The [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026) controls. Any underlying evidence or scope issue remains open until its applicable criterion and disposition are recorded. See the [closure assessment](m1-final-closure-assessment.md#current-closure-workflow--17-december-2026) for the M1 execution and acceptance boundary.

| Controlling decision | Criteria | Current evidence or disposition still needed | Current roles and decision |
| --- | --- | --- | --- |
| D-A | M1-10–12 | Keep bounded, tenant-scoped, role-authorized history and successful-read audit evidence, including target traceability and failure behavior. The Owner-approved deferral of advanced filtering, pagination and export stands. | Codex verifies history and access events; ChatGPT advises. Business Owner offline scope decision PENDING. |
| D-B | M1-07/24; P8 | Verify independent local JWT validation, tenant and actor context, scoped roles and applicable assembled-path cases. Real issuer, membership, role, key and gateway tests belong to M6 before protected production access. Record any unresolved extra local-path scope for the Business Owner. | Codex verifies local M1 and real M6 separately; ChatGPT reviews. Business Owner records any remaining scope and eventual release decisions. |
| D-C | M1-21/22/27 | Preserve functional backup/restore and restored-read evidence. Supply the mandatory measured M1 workload, method, environment, results and limitations. Production workload, retention, recovery targets and responsibilities require separate applicable decisions and evidence. | Codex verifies and measures with authorized operators; ChatGPT reviews. Business Owner decides separate production recovery objectives. |
| D-D | M1-23/31 | Obtain authoritative deployment inventory and an evidence-backed applicability determination for the Business Owner to record. Applicability remains UNRESOLVED. If populated V2 upgrades are supported, verify preservation, failure and recovery. A fresh-deployment exclusion needs recorded evidence and rationale. | Actual operator supplies inventory; Codex verifies applicability, ChatGPT advises, and the Business Owner records the supported rollout scope. |
| D-E | M1-06 | Verify actual SQL, locking need, restricted-grant successes and denials, separate migration/runtime accounts and narrower alternatives. The runtime requirement stays UNRESOLVED. Grant expansion requires separate explicit authorization. | Codex verifies SQL and grants; ChatGPT reviews alternatives. Business Owner authorizes any privilege operation separately. |
| D-F | M1-00 and all applicable rows | Complete classifications, exact criteria, methods, evidence, results, limitations and accountable dispositions. Record the applicable Business Owner decisions. Mandatory M1 acceptance still requires executed evidence. | Codex records evidence, ChatGPT advises, and the Business Owner records scope and acceptance decisions separately from execution permission. |
| BO-M1-06 | M1-19; O-05 separate | Keep the five approved smoke checks and obtain actual authorized normal-profile results on a verified separate MySQL target. The additional positive business route is outside the smoke criterion. The separate O-05 question still requires its own disposition. | Codex verifies approved smoke with separate release; ChatGPT reviews. Business Owner records acceptance after actual evidence. |

The matrix below preserves the original proposals, references and Business Owner scope decisions. Under the [current governance](m1-review-governance-model.md#current-governance--17-december-2026), authority/mandate appointments, external ratification and institutional sign-off fields are historical and non-operative. For T1, keep the requirement classification, measurable outcomes, accountable evidence and open-item dispositions, followed by an explicit Business Owner decision. For M1, retain actual evidence for every applicable mandatory criterion. Technical and security review, authoritative target inventory and applicability, preservation, execution authorization, and operational requirements remain where applicable. The Business Owner decides acceptance after evidence from Codex and independent advice from ChatGPT. The [three identity paths](technical-requirements.md#standalone-identity-and-security-boundary) define what counts as evidence for each path.

## 1. Purpose and scope

Reconcile the proposed Gates 0–4 with authorized implementation, actual evidence and production prerequisites. This document proposes scope decisions for human review; it grants no approval, waives no test and authorizes no implementation. Only this document was created. No tests, database connections, Docker operations or Git operations were performed for this task. The retained environment and data were not changed.

Acceptance class and authorization are independent. Existing test success does not establish approval, and implementation authorization does not automatically ratify every proposed gate sentence. Requirements must not be excluded simply because local verification is difficult.

Proposed classes: **M** = Mandatory M1 foundation acceptance; **C** = Conditional deployment requirement triggered by the stated scenario; **P** = Production prerequisite; **F** = Deferred to a future separately authorized milestone; **U** = Unresolved scope. F is an explicit deferral class supplementing the requested matrix categories. Every class below remains a recommendation until the approval record is completed.

Authorization labels: **A** = approved direction explicitly recorded in repository sources; **I** = implementation authorization recorded; **D** = proposed design detail, not individually ratified; **N** = specific authorization/criterion not established. Combined labels preserve those distinctions. Approval of product direction never supplies missing financial policy values.

## 2. Source and evidence register

References use repository-relative paths and section/line references as inspected; line numbers may move after later edits.

| Ref | Source / location | Authority or evidence boundary |
| --- | --- | --- |
| S1 | [Service AGENTS](../AGENTS.md), “Planning and approval gate”, “Protected work”, “Concurrency and tests”; parent `/home/server/fms-saas/AGENTS.md`, §§7–10 | Owner approval, protected work and milestone boundaries; no business-rule invention. |
| S2 | [Implementation plan](implementation-plan.md), lines 39–67: G0 line 45, G1 line 49, G2 line 53, G3 line 57, G4 line 61, verification line 65 | Original gates explicitly headed **Proposed**. Later implementation records do not explicitly ratify every exit criterion. |
| S3 | [Decision log](planning-decision-log.md), “Business Owner approval of M0 foundation design” (line 92 onward); “Slice 2 active-tenant implementation”; “ERP Keycloak configuration continuation” | Recorded conceptual design approval and active-tenant implementation authorization; live issuance remains external. |
| S4 | [Decision log](planning-decision-log.md), “M1 Slice 3 revised financial-control technical design” (line 132 onward), selected defaults 1–8 | Explicit proposal; source of detailed audit/export, policy, evidence and retry expectations, not independent approval. |
| S5 | [Decision log](planning-decision-log.md), “M1 Slice 3 implementation record” (line 165 onward), “independent-review remediation”, “Local Docker M1 acceptance”; [plan](implementation-plan.md), implementation/remediation/local acceptance records | Records explicit owner authorization of foundation and remediation and subsequent local verification facts. Does not contain a signed per-requirement acceptance decision. |
| S6 | [BRS](business-requirements.md), §§1–3, 11–15; D08/D09/D10b/D10e/D12a–c/D13 and domain policy decisions | Approved direction versus unresolved policy; no numerical capacity, recovery, retention or SLA targets approved. |
| S7 | [Deployment README](../README.md), “Database and deployment” lines 5–21; “Disposable MySQL verification” lines 23–37; “Slice 3 remediation and MySQL acceptance” line 98 onward | TLS, separate credentials, immutable history, partial DDL recovery and populated-V2 preflight requirements. |
| S8 | [README](../README.md), “Active-tenant authentication” lines 43–83; security implementation and [security tests](../src/test/java/com/saas/employeefinance/security/) | Actual JWT contract, trust assertion, caching limitation and external issuer/gateway boundary. Test keys/mocked JWKS do not prove live membership issuance. |
| S9 | [Acceptance report](m1-acceptance-report.md), “Authorized local Docker acceptance” lines 73–118, “Final Java regression verification” line 118 onward | Local results and remaining limitations; preceding blocked-state sections are historical. |
| S10 | [Closure assessment](m1-final-closure-assessment.md), §§4–8, T1–T11 and P1–P10 | Prior proposed gap analysis, not owner approval of a new scope. |
| S11 | [Local instructions](../docker/mysql-acceptance/README.md), [Compose](../docker/mysql-acceptance/compose.yaml), [helper](../docker/mysql-acceptance/local.py), especially `backup`, `verify_restore`, `observations` | Fixed local target, grants, TLS, dump normalization and restored-read procedure. Not a production deployment contract approval. |
| S12 | [Verifier](../scripts/verify-flyway-mysql.sh), lines 1–68 identity/fixtures; 76–134 migration/grant/failure checks; [V1–V3](../src/main/resources/db/migration/) | Executable scope and SQL; V3 rebuilds nine FKs and converts all 12 shared tables. |
| S13 | [MySqlAcceptanceIT](../src/test/java/com/saas/employeefinance/mysql/MySqlAcceptanceIT.java), setup lines 36–54, transaction/evidence 62–99, concurrency 100–122, FKs 123–138, restore 139–145 | Actual proxy-based service assertions, synthetic principals/authorization, small PNG, bounded two-contender races. |
| S14 | [AuditService](../src/main/java/com/saas/employeefinance/audit/AuditService.java), `recordOutcome`/`history`; [RequestTraceFilter](../src/main/java/com/saas/employeefinance/audit/RequestTraceFilter.java); policy/evidence/control/correction source | Actual capabilities, not inferred complete audit querying/export or production monitoring. |
| E1 | Retained `docker/mysql-acceptance/.private/flyway-verification.2jJ1EgsG`, PASS lines 6–15 | Clean/repeat, drift, sentinel, unmanaged refusal, partial failure, runtime mutation denial. |
| E2 | Retained `.private/service-tests.log`, lines 32–39; `.private/restore-tests.log`, lines 28–35 | Final 3 service tests and 1 restored-read test passed, zero failures/errors/skips. Earlier diagnostic failures are described in S9. |
| E3 | `/tmp/efs-m1-docker-final-java.log`, lines 142–149; [H2 control tests](../src/test/java/com/saas/employeefinance/control/ControlServicesTest.java) | 43 tests passed using Java 21.0.13.1 / wrapper Maven 3.9.6. H2 assertions are not real-MySQL evidence. |

Original Gate 0–4 definitions were found in S2. Implementation authorizations were found as repository decision-log records in S3/S5. No separately signed Gate 0–4 acceptance matrix, named reviewer approvals, production inventory, live issuer/gateway evidence or approved workload/RPO/RTO/retention thresholds was found. The original historical owner messages behind S3/S5 are not standalone signed artifacts in the repository; this document relies on those records, without inventing further approval. Current task authorization covers preparation of this proposal only. Historical initialization-only technical/risk/roadmap documents were also inspected and do not supersede S3/S5.

## 3. Proposed Gates 0–4 reconciliation

| Gate | Preserve for standalone M1 | Decision or scenario boundary requiring approval |
| --- | --- | --- |
| 0 | Exact disposable MySQL identity, migration/runtime separation, verified transport, reviewed DDL/grants, unassigned provisional authorities and recoverable fixtures | Split local JWT validation from live token issuance; explicitly resolve the gate's “deployable trusted active-tenant tokens” phrase through D-B. |
| 1 | Explicit context, tenant-safe persistence, transactional sanitized audit writes, restricted history reads and grant denials | Resolve advanced queries/pagination/export through D-A; operational collection is a separate production proposal, not a passed local result. |
| 2 | Immutable versions, maker/checker, historical hashes/effective resolution, no overlapping publication, audit atomicity | Financial policy content and statutory sources remain blocked before calculations; approve locking privilege design separately. |
| 3 | Bounded validated evidence, bytes/hash integrity, tenant/owner access, preserved references/replacements and rollback | D-C separates functional recovery from workload/capacity/operational targets; scanner/business admissibility needs explicit policy. |
| 4 | Same-hash replay, conflict for different hash, atomic rollback, stale-state rejection and correction/reversal uniqueness | Generic linked history does not apply financial reversals or undo external payments. Financial domain effects require a later approved scope. |

No gate is declared passed wholesale. Rows below retain missing evidence even where a gate's basic mechanism passed.

## 4. Detailed acceptance matrix

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. Use the current D-A–F and M1-19 cross-reference for cited rows. All other rows retain their individual criteria, evidence, applicability and open disposition.

**Current fields.** Use the last two columns for live responsibilities and decisions. ChatGPT independently reviews the design and evidence for the applicable row, Codex supplies evidence only under authorization, and the Business Owner records project decisions and releases. Actual operators and evidence custodians supply their operational evidence where applicable. Independently applicable obligations require their own documented source and applicability. See the [BO-M1-05 milestone index](m1-bo-05-verification-milestone-classification.md) and [pending BO-M1-04 decision](m1-technical-decision-resolution.md#business-owner-decision--finite-audit-inspection).

Historical reviewer roles: **BO** business owner; **TA** technical authority; **SA** security authority; **IA** infrastructure authority (including DBA/storage/release responsibilities). These are placeholders; no person or delegated approval authority is inferred.

### Foundation and application acceptance

| ID | Requirement | Source | Recorded authorization | Recorded class | Measurable acceptance criteria | Evidence at recorded date | Historical reviewer | Historical requested decision | Rationale | Current responsibilities | Current decision / evidence boundary |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| M1-00 | Ratify itemized gate scope and evidence standard | S1/S2/S5/S10:T1 | BO D-F reconciliation rules approved; per-item cross-authority ratification absent | M | All rows have disposition, accountable reviewer, evidence requirement and recorded approval; exceptions state trigger/reason | BO scope/procedure approvals D-A–D-F recorded; TA/SA/IA ratification absent | BO with TA/SA/IA | Approve or amend every disposition? | T1 defines closure without silently changing historical scope. | Codex: Reconcile evidence ledger. | Business Owner records T1 scope and dispositions. Mandatory M1 evidence remains open. |
| M1-01 | Approved architecture and immutable release migrations | S2:65; S3/S5; S12 | A direction; I foundation | M | Java 21/wrapper; ddl-auto none; V1–V3 unchanged; only health public; no mandatory broker/integration | S9/E3 and source; artifact-bound evidence package still needed | TA | Accept these as foundation invariants? | Established baseline, independent of production provisioning. | Codex: Check artifact, standalone composition and migration immutability. | Record artifact-bound evidence and any remaining scope gap. |
| M1-02 | Identified MySQL 8.4 disposable target, TLS and separate accounts | S2:G0; S7/S11/S12 | I local setup; D gate details | M | Recorded patch/UUID/database allowlist; verified TLS identity; distinct migration/runtime identities; private synthetic fixtures | S9/E1: local 8.4.13 and fixed targets passed | IA/SA | Accept local environment as engine acceptance target? | Actual supported engine required; production target not implied. | Codex: Check target identity, actual TLS and accounts with operator inventory. | Business Owner releases exact target operations after verified identity and preservation. |
| M1-03 | Clean/repeat migration and history integrity | S2:65; S7/S12 | I migrations/verification | M | Apply V1–V3, validate; repeat changes neither history nor checksums; drift fails; sentinel preserved; unmanaged refused | E1 passed; exact checksums S9 | TA/IA | Accept existing asserted scenarios/evidence? | Preserves deployment safety; no repair/baseline bypass. | Codex: Verify migration and checksum evidence. | Record artifact-specific outcomes and obtain any needed operation release. |
| M1-04 | Partial DDL failure detection and authorized recovery boundary | S7; S12:130–134 | I verification; D recovery details | M | Intentional failure retains partial objects/history; rollout stops; recovery procedure identifies approval and physical-state reconciliation; applicable local restore is evidenced | E1 detects failure; actual same-server restore E2; recovery ownership/partial-failure rehearsal unresolved | IA/TA | Is a partial-failure recovery rehearsal required for M1, and who approves it? | Detection alone does not prove failed-upgrade recovery. | Codex: Define recovery cases and verify authorized rehearsal with actual operators. | Business Owner records applicable recovery scope and operation releases. |
| M1-05 | Case-sensitive tenant isolation and tenant-inclusive FKs | S2:G1; S3/S5; S12/S13 | A tenant direction; I V3 | M | Distinct tenant-a/tenant-A with overlapping identifiers; cross-tenant reads/writes denied; nine FKs reject foreign parents; no orphan relationships | E1/E2 passed selected cases; not every opaque identifier permutation | TA/SA | Accept tested identifier matrix or specify missing required cases? | Core isolation cannot be deferred to production. | Codex: Verify exact tenant isolation and tenant-inclusive keys. | Record missing cases and actual-engine results. |
| M1-06 | Runtime grants and immutable audit/policy records | S2:G0/G1/G2; S5/S11 | I account setup; BO D-E least-privilege policy approved; TA/SA runtime determination pending | M | Required operations work under runtime; schema/history writes and audit/policy UPDATE/DELETE fail with permission errors; privilege inventory reviewed | E1/E2 passed denials; runtime LOCK TABLES risk review pending | SA/IA | TA verifies exact runtime need, restricted-grant tests, script/migration separation and narrower alternatives; SA reviews any expansion under D-E | FOR UPDATE on immutable policies needs a compatible grant model; no UPDATE/DELETE concession. | Codex: Verify effective grants, SQL lock need and narrower alternatives. | D-E approved. Runtime need remains UNRESOLVED; any grant change requires explicit release. |
| M1-07 | Signed JWT validation and immutable trusted context | S3 Slice 2; S8; S13; approved BO D-B record | A active-tenant selection; I security; BO scope approved, TA/SA pending | M (BO-approved scope; ratification pending) | Valid signed claims accepted; bad signatures/issuer/audience/time/tenant/roles denied; missing trust fails closed; input tenant cannot override principal | E3 security tests passed with mocked JWKS; E2 uses manual principals | SA/TA | TA/SA ratification and review of local validation evidence/additional assembled-path criteria pending; D-B BO scope approved | Foundation authentication must work independently of live issuer provisioning. | Codex: Verify actual local JWT validation, tenant/actor context and fixture isolation. | D-B approved. Placeholder implementation NOT AUTHORIZED. O-05 local assembled-path scope remains separate. Actual provider evidence is M6. |
| M1-08 | Atomic state/audit transaction, including audit failure | S2:G1/G2/G3/G4; S4 audit/transactions | I services; D full failure matrix | M | Commit persists state+audit; thrown/injected audit write failure leaves neither state nor audit nor retry reservation across relevant services | E2 caller-exception rollback passed; injected audit INSERT failures across services missing (T2) | TA | Approve explicit fault matrix and require missing cases before closure? | Successful-path rollback is narrower than audit-failure atomicity. | Codex: Verify audit failure and durable rollback. | Authorize the scoped fault cases separately; record known and unknown commit behavior. |
| M1-09 | Sanitized failure tracing and attribution | S2:G1; S4 audit; S5 remediation; S14 | I tracing; D comprehensive event contract | M | Authenticated denials, exceptions and integrity failures produce approved safe identifiers; no token/evidence/secret logging; no failed operation reported as committed success | E3 request IDs/fields tested; security-chain cleanup/exception attribution unresolved (T9) | SA/TA | Which fields and non-HTTP failure paths are mandatory? | Logging code is not evidence of complete attribution or monitoring. | Codex: Verify safe actor attribution and failure traces. | Record required field and coverage evidence; production sink assurance remains applicable to production. |
| M1-10 | Tenant-scoped audit history retrieval | S2:G1; S4 audit; S14:history; approved BO D-A record | I reader; BO scope approved; TA/SA pending | M (BO-approved scope; ratification pending) | Role required; foreign tenant excluded; bounded deterministic history returns stored safe fields and records access; missing/forged principal denied | E2 selected history isolation; E3 fields/role/context; full agreed matrix missing | BO/SA/TA | TA/SA ratification of BO-approved D-A scope and technical/security criteria pending | Event insertion alone does not provide auditable retrieval. | Codex: Verify tenant/object/role checks, positive classification and target linkage. | D-A approved. Require empty-read and audit-failure evidence; offline custody decision remains PENDING. |
| M1-11 | Time/correlation queries and multi-page traversal | S2:G1; S4 audit; approved BO D-A record | BO deferral approved; TA/SA pending | F (BO-approved deferral; ratification pending) | If included: approved filters/cursor semantics; retrieve >100 events without loss/duplication or tenant leakage; reads logged | S14 only resource history+limit; no time/correlation query or continuation cursor | BO/TA/SA | TA/SA ratification of BO-approved deferral pending; no M1 business-scope requirement | Cannot equate a limit with complete pagination or assume proposed features ratified. | Codex: Verify approved audit boundary and its safeguards. | Advanced filtering and pagination deferred under D-A; later scope needs Business Owner authorization. |
| M1-12 | Audit export with independent authorization | S4 audit; S6:D12b/D13 | D technical detail; BO deferral approved, policy and TA/SA pending | F (BO-approved deferral; ratification pending) | If activated later: separate export authority, tenant/resource/masking checks, bounded complete output and export event; unauthorized export denied | No export capability or acceptance evidence | BO/SA | TA/SA ratification of BO-approved export deferral pending | No financial/report API authorized; deferral needs explicit approval, not convenience. | Codex: Track audit export exclusion and existing safeguards. | Export deferred under D-A; later capability needs separate scope and applicable policy. |
| M1-13 | Immutable policy lifecycle and effective resolution | S2:G2; S3/S5; S13 | A direction; I lifecycle; D exhaustive criteria | M | Maker cannot review/approve/publish own candidate; published content cannot mutate; old versions/hash reproducible; zero/ambiguous effective resolution rejected; schema rejected when invalid | E3 H2 lifecycle/hash/schema; E2 concurrent overlapping publication; full MySQL negative/history matrix still needed | TA/BO | Which remaining G2 cases must have MySQL evidence? | Functional lifecycle does not approve policy values. | Codex: Verify lifecycle, exact provenance, maker-checker and effective resolution. | Record required historical/negative and actual-engine evidence; uncertain provenance denies. |
| M1-14 | Concurrent publication serialization | S2:G2; S5; S13:100–107 | I locking; D schedule coverage | M | Two overlapping contenders yield one version and one explicit overlap rejection, no orphan activation/audit; no unhandled duplicate effect | E2 pair passed; broad deadlock/load schedules untested | TA/IA | Accept bounded functional race coverage or specify additional schedules? | No claim of exhaustive scheduling follows from one pair. | Codex: Verify publication serialization and atomic effects. | Record bounded race evidence and justify additional schedules; separate fault execution release. |
| M1-15 | Bounded evidence upload, validation and integrity | S2:G3; S5/S13; S7 evidence | I storage/remediation; D full matrix | M | Accepted technical formats decode; declared-type mismatch, oversize/bounded stream and interrupted writes fail safely; round-trip bytes/hash equal; corrupt/missing bytes unavailable and quarantine persists | E2 tiny PNG/corruption/missing denial; E3 stream/decode tests; MySQL JPEG, boundary and persistent missing-quarantine assertions incomplete | TA/SA | Approve remaining technical evidence case matrix? | Technical validation does not establish business admissibility. | Codex: Verify content bounds, integrity and quarantine. | Actual-engine lifecycle and failure evidence due. TI-01 remains NOT VERIFIED. |
| M1-16 | Evidence ownership and preserved reference history | S2:G3; S5/S13 | I service; D full matrix | M | Tenant/owner checks gate attach/read/detach; replacement retains original bytes; detached history remains; multiple references work; routine metadata paths exclude BLOB | E2 owner denial/replacement creation; E3 sequential lifecycle; full MySQL history and multi-reference assertions missing | TA/SA | Require identified missing MySQL assertions before closure? | Default-deny production owner hook must not be replaced with test authorization. | Codex: Verify owner/tenant checks and reference history. | Use authorized fixtures; keep unsupported owner operations denied. |
| M1-17 | Idempotency replay/conflict and durable atomicity | S2:G4; S4 transactions; S13 | I mechanism; D complete failure matrix | M | Same hash replays committed reference; different hash conflicts; concurrent keys cause one durable synthetic effect; precommit failure leaves no effect/audit/key; lost-response retry returns committed result | E2 supplier counted once/reference replay; E3 sequential conflict/rollback; durable-effect and full MySQL failure matrix missing | TA | Approve durable synthetic fixture and missing retry cases? | Supplier count alone does not prove financial or durable side-effect recovery. | Codex: Verify durable effect, replay, conflict and rollback. | Agree evidence oracle and obtain release for isolated fixtures and faults. |
| M1-18 | Stale revisions and correction/reversal uniqueness | S2:G4; S5/S13 | I mechanism; D exhaustive cases | M | Stale revision rejected; self/unauthorized correction rejected; duplicate correction/reversal contenders create one link; no external cash reversal asserted | E2 duplicate links/reversals and owner denial; E3 sequential rules; MySQL stale-state matrix incomplete | TA/BO | Accept linkage-only scope and require remaining stale-state tests? | Domain effects remain outside M1. | Codex: Verify stale-state, exact original maker and correction/reversal safeguards. | Keep correction denied if the authoritative owning-domain maker is unavailable. |
| M1-19 | Actual assembled application starts with MySQL runtime account | S2:65; S7; S10:T10 | I service baseline; N explicit smoke criterion | M (historical proposal; BO-M1-06 scope APPROVED 15 December 2026) | Normal-profile startup on explicitly authorized/verified separate MySQL target; public health, unauthenticated protected denial, ddl-auto none/no Hibernate DDL, no broker or external ERP startup/health dependency | E3 Spring uses H2; E2 manual service proxies, not full app startup | TA/IA/SA | BO scope approved; TA/IA/SA method ratification, G/X releases and actual result pending. Positive HTTP-to-MySQL business route excluded from M1-19 | Protects integration of existing components; BO approval does not authorize startup, healthcheck or test. | Codex: Verify actual five-part smoke with operator inventory and runtime account. | BO-M1-06 approved. Operations and actual evidence still due; positive business route is separate. |
| M1-20 | Final regression/evidence preservation | S1; S2:65; S10:T11 | A verification practice; N archive ownership | M | Java 21 and wrapper verified; full suite green after authorized technical changes; exact artifact/test inputs/outcomes and sanitized evidence archived with custodian | E3 43 passed; E2 4 separate passed; ignored local logs are not durable archive | TA/IA | Who owns artifact/evidence custody and acceptance review? | Closure must be reviewable beyond one workspace. | Codex: Record authorized regressions and artifacts with real custody. | Record test limits and closure disposition on the accepted artifact. |

### Recovery, conditional upgrades and external prerequisites

| ID | Requirement | Source | Recorded authorization | Recorded class | Measurable acceptance criteria | Evidence at recorded date | Historical reviewer | Historical requested decision | Rationale | Current responsibilities | Current decision / evidence boundary |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| M1-21 | Functional backup/restore of complete foundation | S2:G0/G3; S7/S11; approved BO D-C record | I acceptance execution; BO scope approved, TA/SA pending | M (BO-approved scope; ratification pending) | Actual backup restored; history/schema/audit/policy hashes/evidence bytes/FKs preserved; application services read restored records | E2 restore passed; S11 allows only redundant utf8mb4 annotation normalization and compares column metadata; same server/accounts only | IA/TA | TA/SA ratification and preservation/review of functional restore evidence pending; D-C BO scope approved | Direct local recovery evidence is mandatory, not documentation alone. | Codex: Verify backup/restore and restored reads with responsible operator. | D-C approved. Scope-specific operation releases and actual evidence are required. |
| M1-22 | Measured evidence capacity and recovery envelope | S2:G3/65; S3 evidence; S4 evidence; S9 limits | BO measured-baseline scope approved; technical method/workload and TA/SA pending; production thresholds not approved | M (BO-approved measured baseline; ratification pending) | Explicitly described test workload, environment and method; record workload characteristics, observed measurements, limitations and evidence; identify missing measurements; invent no workload assumptions or production thresholds | Small fixture correctness only; no approved workload, measured capacity or recovery-time target | IA/TA/BO | TA/IA define explicit technical workload/method and obtain required review; TA/SA ratification pending; missing baseline remains a gap | Measured M1 baseline is mandatory under BO D-C; production targets are separate authorized decisions. | Codex: Document workload/method and measure under explicit release. | Mandatory M1 baseline under D-C. Production requirements remain separate. |
| M1-23 | Populated V2-to-V3 upgrade/preflight/recovery | S5 remediation; S7:98; S10:T6; S12 V3 | I V3; BO conditional scope approved; TA/SA/IA confirmation pending | C (BO-approved conditional scope; applicability UNRESOLVED; ratification pending) | If any populated V2 installation/upgrade in scope: test valid populated upgrade; detect byte-different FK matches before migration; preserve history/data; rehearse failure recovery under authority | E1 managed fixture is V1+sentinel, not populated V2; no installation inventory or populated test evidence | IA/TA/BO | IA must supply authoritative deployment inventory and explicit applicability confirmation; TA/SA ratification pending; no exclusion or pass inferred | Trigger is existing data/upgrade support, not ability to test locally. | Codex: Confirm applicability evidence from authoritative inventory; verify upgrade where applicable. | D-D applicability UNRESOLVED. Business Owner records evidence-backed disposition before rollout. |
| M1-24 | Live trusted membership issuance and gateway path | S2:G0; S3 Slice 2; S8; S10:P8 | A signed active-tenant contract; BO production-boundary approval; TA/SA and live evidence pending | P (BO-approved scope; ratification pending) | Actual issuer verifies membership/tenant roles; signed claims, audience and tenant switch/unauthorized cases demonstrated; gateway forwards original bearer and cannot grant header authority | No verified live issuer, membership component or gateway; mocked JWKS/manual principals only | SA/IA/BO | TA/SA ratification pending; real identity-chain verification required before protected production access | External integration is a real security prerequisite; proposal does not declare it passed. | Codex: Verify actual issuer, enrollment, membership, continuity, roles, withdrawal, keys and gateway in M6. | D-B production prerequisite after M5. Actual integration evidence and separate Business Owner release required. |
| M1-25 | Production database, ownership, network and patch lifecycle | S7; S6 §11; S10:P1 | A dedicated database direction; N target provision approval | P | Approved target inventory, owner, maintenance/network/access decisions and actual deployment verification | Local target only | IA/SA | Who provisions/owns production and approves target patch? | Production resources unnecessary for local engine proof. | Codex: Verify target inventory and operation boundaries with actual operator. | Production prerequisite; Business Owner records applicable operation releases. |
| M1-26 | Production TLS, secrets, runtime/migration/inspection accounts | S7/S8; S10:P2/P3 | A separation/trust direction; N production lifecycle decisions | P | Approved trust/secrets storage/rotation/access; exact grants on target tested; identity/grants/secret recovery procedures verified | Local generated credentials/certificates; no production capability verified | SA/IA | Approve provisioning and lifecycle ownership, including M1-06 locking review? | Local test credentials/certs never become production defaults. | Codex: Verify trust, credential lifecycle and effective accounts. | Production prerequisite; operational proofs and releases remain required. |
| M1-27 | Production backups, retention, RPO/RTO and disaster recovery | S6 §11/D12c; S7; S10:P4 | BO production-prerequisite scope approved; numerical values and TA/SA pending | P (BO-approved scope; ratification pending) | Authorized schedule/retention/objectives and protected backup; restore onto agreed recovery infrastructure with access/secret recovery; measured results meet approved objectives | Same-server schema restore only; objectives/owners/off-host recovery missing | IA/BO/SA | Set objectives, schedule, custody and recovery authority? D-C | Functional restore does not establish service continuity targets. | Codex: Verify recovery against applicable approved objectives with actual operator. | Business Owner decides production recovery targets and responsibilities. |
| M1-28 | Audit/security collection, monitoring and incident response | S4 audit integrity; S2:67; S10:P6/P7; S14 | D operations; I log emission only | P | Approved access, collection, alert and response design; exercise synthetic denials/integrity failures; verify grant monitoring, reconciliation and responder ownership | Safe logger/service mechanisms; no verified monitoring service or incident process | SA/IA/BO | Approve collection/response/access/retention responsibilities? | Not implied by audit table or console logs. | Codex: Verify monitoring and response exercises with responsible operational roles. | Production prerequisite; record applicable ownership, access, retention and response evidence. |
| M1-29 | Evidence business policy, scanning and preservation | S6:D10b/D12c; S2:67; S5 | A controls/direction; N policy values | P for evidence use; F for new domain behavior | Approved business types/limits, scan requirement, hold/delete/retention authority; if mandatory scanner absent, evidence cannot satisfy financial acceptance | Technical PNG/JPEG ceiling and STORED_UNSCANNED; no legal/business standards supplied | BO/SA/IA | Approve policies before real evidence use; authorize later required capability separately? | Generic bytes/hash capability does not approve evidence-based financial confirmation. | Codex: Verify approved evidence policy and preservation constraints. | Business Owner decides policy; document independently applicable obligations. |
| M1-30 | Final roles, delegation, employee scope and financial rules | S6:D02–D09/D10e/D12b/D16–D18; S2:67 | A direction; N final catalogue/policies | F for domain implementation; P for activation | Owner-approved permission/state/policy matrix, authoritative sources and worked examples before affected workflow; default-deny hooks retained meanwhile | Provisional identifiers and structural policy schema only | BO/SA/TA | Confirm domain-policy deferral without enabling financial operations? | Shared infrastructure authorization excludes invented calculations or reversal authority. | Codex: Verify approved roles and financial workflow cases. | Business Owner decides applicable product scope, policy and authority before activation. |
| M1-31 | Target migration rollout and recovery authorization | S7 history/recovery; S10:P10 | D target runbook; N operator approval | C for each rollout; P for production | Identify release/DBA/recovery approver; inspect identity/history/backup; migrate then validate before start; stop on failure; no automatic clean/repair or assumed DDL rollback | Local safeguards/failure detection passed; no production staging rehearsal or operator signoff | IA/TA/SA | Approve runbook/authority for each applicable deployment? | Local success cannot approve another target or historical data. | Codex: Verify authorized target-specific preflight and rehearsal with actual rollout operator. | Conditional rollout and production; releases and recovery are separate decisions. |
| M1-32 | Domain APIs, reports, ERP messaging and cash/accounting effects | S3 M0 ownership; S5 exclusion; S6 §§2/12; deferred-integrations.md | A boundary; future implementation N | F | Separately approved contracts, domain rules, scope and tests before implementation; no fake integrations or dependency on unavailable services | No such behavior authorized for M1; no completion claim | BO/TA | Confirm future-milestone boundary and separate authorization requirement? | Intentionally beyond shared foundation; does not excuse infrastructure tests. | Codex: Track deferred product scope and supporting evidence. | Business Owner decisions for future scope are separate. M2 NOT AUTHORIZED. |

## 5. Explicit ambiguity decision records

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. Owner scope approvals retain their original date and substance.

D-A has **Business Owner approval only**, recorded on 14 December 2026; Technical Authority and Security Authority approval and overall ratification remain **PENDING**. D-B also has **Business Owner approval only**, recorded on 14 December 2026; Technical Authority and Security Authority approval and overall ratification remain **PENDING**. D-C also has **Business Owner approval only**, dated 14 December 2026; Technical Authority and Security Authority approval and overall ratification remain **PENDING**. D-D also has **Business Owner approval only**, dated 14 December 2026; Technical Authority, Security Authority, Infrastructure Authority applicability confirmation and overall ratification remain **PENDING**. Applicability remains **UNRESOLVED**. D-E has **Business Owner approval only**, dated 14 December 2026; Technical Authority, Security Authority and overall ratification remain **PENDING**. D-F has **Business Owner approval only**, dated 14 December 2026; Technical Authority, Security Authority, Infrastructure Authority where applicable and overall ratification remain **PENDING**. These partial approvals do not ratify any other decision.

### D-A — Audit query and export

**Current reading.** The dated approval text below is preserved. Its named-authority stages are historical under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Keep bounded, tenant-scoped, role-authorized history and successful-read audit evidence, including target traceability and failure behavior. The Owner-approved deferral of advanced filtering, pagination and export stands.

Sources: S2:G1; S4 audit contract; S6:D12b/D13; S14. Actual implementation records events and reads bounded resource history with `EFS_AUDIT_READ`, returning safe stored fields and appending a read event. It has no time/correlation query interface, continuation cursor or export operation. A row limit is not complete pagination.

**Business Owner decision: APPROVED — 14 December 2026.** Authority: Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The Business Owner approves the proposed D-A business scope:

- Bounded, tenant-scoped, role-authorized, read-only audit history retrieval is mandatory for M1.
- Successful audit-history reads must themselves be recorded as audit events.
- Advanced filtering, pagination, and audit export are deferred and are not required for M1 closure.
- Deferral must not weaken tenant isolation, authorization, audit immutability, or access traceability.
- This is Business Owner approval only. Technical Authority and Security Authority approval remain required.

**Technical Authority approval: PENDING. Security Authority approval: PENDING. Overall ratification: PENDING.**

Read-only refers to retrieval of existing history; recording a successful read as a new access audit event remains mandatory. M1-10 retains mandatory business scope; advanced filtering and pagination in M1-11 and export in M1-12 are deferred under this Business Owner decision, without implementation-completion claims or cross-authority ratification.

Proposed technical acceptance evidence remains subject to TA/SA review: authorized principal/role, tenant isolation, safe stored fields, deterministic bounded output, missing/forged-context denial, and successful-read audit events, demonstrated by specific MySQL assertions. No new test result or technical/security approval is established by this business decision.

Accountable: BO for capability boundary; TA for retrieval completeness; SA for access/redaction/auditability. Rationale: preserve mandatory audit-history access and its traceability while deferring advanced retrieval and export capabilities. Authoritative record: `docs/planning-decision-log.md`, “Business Owner D-A audit query/export scope decision — 14 December 2026”. TA/SA reviewer identities and approval dates: **not provided**.

### D-B — Local JWT validation versus live issuance

**Current reading.** The dated approval text below is preserved. Its named-authority stages are historical under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Verify independent local JWT validation, tenant and actor context, scoped roles and applicable assembled-path cases. Real issuer, membership, role, key and gateway tests belong to M6 before protected production access. Record any unresolved extra local-path scope for the Business Owner.

Sources: S2:G0; S3 active-tenant authorization; S8. Gate 0 asks for deployable trusted tokens, whereas Slice 2 records live issuance as an external deployment prerequisite. Repository settings reference Keycloak and a realm convention, but no verified actual issuer deployment, membership authorization component or gateway contract is supplied.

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

**Technical Authority: PENDING. Security Authority: PENDING. Overall ratification: PENDING.**

This Business Owner decision separates M1-07 foundation validation from M1-24 production integration; it supplies no new technical evidence or technical/security approval. Existing signed test-token/mocked-JWKS results demonstrate only local validation behavior. Manual principals in MySQL tests do not establish real membership eligibility. The extent of any additional assembled signed-request-to-MySQL test remains for technical/security review; this decision does not approve new test criteria by inference.

Accountable: SA with IAM/gateway/IA participation for production verification; TA for foundation validation evidence; BO for the milestone boundary. Rationale: require independent fail-closed validation in M1 while keeping real issuance, membership, tenant-role, key-trust and gateway verification mandatory before protected production access. Authoritative record: `docs/planning-decision-log.md`, “Business Owner D-B live trusted tenant-membership issuance and gateway verification — 14 December 2026”. TA/SA reviewer identities and approval dates: **not provided**.

### D-C — Capacity and recovery

**Current reading.** The dated approval text below is preserved. Its named-authority stages are historical under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Preserve functional backup/restore and restored-read evidence. Supply the mandatory measured M1 workload, method, environment, results and limitations. Production workload, retention, recovery targets and responsibilities require separate applicable decisions and evidence.

Sources: S2:G0/G3/65; S3 evidence; S6 §11/D12c; S9/S11/S13. Existing evidence is a tiny PNG round-trip, corruption/missing-content denial and an actual local dump/restore with normalized DDL, exact column metadata and restored service reads. Technical defaults/ceilings (1 MiB default, configured cap up to 16 MiB, image dimension cap) are implementation limits, not approved business capacity/performance targets. E2 fixture uses a 1 MiB service limit; it does not exercise maximum database volume. No numerical RPO/RTO, business upload allowance, retention, capacity target or SLA is established.

**Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved D-C scope is:

#### Mandatory M1 functional recovery

- Demonstrate functional database backup and restore.
- Verify that the restored database supports successful application reads.
- Preserve the existing acceptance evidence and distinguish a successful functional restore from a complete disaster-recovery capability.
- Do not claim off-host disaster recovery unless it has actually been tested.

#### M1 capacity acceptance baseline

- Establish and document a measured capacity baseline using an explicitly described test workload.
- Record workload characteristics, test environment, measurement method, observed results, limitations and evidence.
- Do not invent performance targets, production capacity thresholds or workload assumptions.
- Where measurements are unavailable, explicitly record the gap rather than claiming acceptance.

#### Production prerequisites

Before production deployment, require approved:

- Expected workload and growth assumptions.
- Capacity and performance thresholds.
- Recovery Point Objective (RPO).
- Recovery Time Objective (RTO).
- Backup retention requirements.
- Disaster-recovery arrangements and responsibilities.

These values must come from authorized business and infrastructure decisions, not assumptions.

**Technical Authority: PENDING. Security Authority: PENDING. Overall ratification: PENDING.**

Evidence assessment: existing S9/E2 evidence supports functional local database backup/restore and successful restored application reads for the tested synthetic records. It must be preserved. It does not demonstrate off-host disaster recovery, production recovery objectives or a measured capacity baseline. The small PNG fixture and test durations are not a documented capacity workload/measurement study. **M1-22 measured capacity evidence remains missing/incomplete**; no new measurement or acceptance pass is established by this approval. Workload characteristics and measurement method must be explicitly described by the responsible technical/infrastructure authority; production thresholds and workload assumptions must not be inferred.

Accountable: IA for workload/environment measurements, recovery capability and custody; TA for method and evidence review; BO for business scope and authorized production expectations; SA for backup access/trust. Rationale: require functional recovery and an honest measured M1 baseline while separating approved production objectives from observed local results. Authoritative record: `docs/planning-decision-log.md`, “Business Owner D-C capacity measurement and recovery expectations — 14 December 2026”. TA/SA reviewer identities and approval dates: **not provided**. D-A, D-B and other decisions are unchanged.

### D-D — Populated V2 upgrade applicability

**Current reading.** The dated approval text below is preserved. Its named-authority stages are historical under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Obtain authoritative deployment inventory and an evidence-backed applicability determination for the Business Owner to record. Applicability remains UNRESOLVED. If populated V2 upgrades are supported, verify preservation, failure and recovery. A fresh-deployment exclusion needs recorded evidence and rationale.

Sources: S5 remediation; S7 populated preflight; S12 V3; E1. V3 implementation and populated-schema safety guidance exist. No separate explicit approval establishing populated-V2 testing as an unconditional M1 exit criterion was found. The managed fixture starts with V1 and a sentinel; V2 control tables are empty when V3 runs. This is not a populated upgrade test.

**Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved D-D scope is:

#### Conditional acceptance requirement

- If existing populated V2 installations are within the supported EFS deployment scope, populated V2-to-V3 upgrade testing is mandatory before accepting that upgrade path.
- Testing must verify preservation of existing tenant data, shared control records, relationships, constraints, and application-readable state.
- Include failure and recovery behavior, particularly around the V3 case-sensitive identifier and foreign-key changes.
- A successful clean V1-to-V3 migration does not establish that a populated V2-to-V3 upgrade is safe.

#### Exclusion for fresh deployments

If EFS is confirmed to be a fresh deployment with no existing populated V2 installations in scope:

- Classify populated V2-to-V3 upgrade testing as conditional and not applicable to that deployment.
- Require an authoritative deployment inventory and explicit Infrastructure Authority confirmation.
- Record the evidence and rationale for exclusion.
- Do not claim populated-upgrade compatibility without testing.

#### Unresolved applicability

Until the deployment inventory and Infrastructure Authority confirmation exist, retain applicability as **UNRESOLVED**. Do not silently classify the test as passed, unnecessary, or excluded.

**Technical Authority: PENDING. Security Authority: PENDING. Infrastructure Authority applicability confirmation: PENDING. Overall ratification: PENDING.**

**Current applicability: UNRESOLVED.** No authoritative deployment inventory or Infrastructure Authority applicability confirmation is recorded. Existing clean/managed-sentinel evidence does not demonstrate populated-upgrade compatibility; no new upgrade test, exclusion or pass is established here.

When applicable, proposed technical evidence includes an approved isolated V2 fixture with valid records across all relationships, byte-different parent/child examples that matched the previous collation, and recoverable backup. Verify preflight detects/refuses mismatches; successful V3 preserves tenant data, control records, relationships, constraints and application-readable state; failed/interrupted upgrade physical state is inspected and recovered under authorized procedures. Technical/security review of these details remains pending. V1–V3 remain immutable; necessary schema corrections require a new separately approved migration. No migrations are executed by this record.

Accountable: IA/DBA owns authoritative deployment inventory, applicability confirmation and recovery; TA owns test completeness; SA reviews tenant/case/FK safety; BO approves the conditional business scope. Rationale: protect supported existing installations without inferring compatibility from clean migrations or excluding scenarios without authoritative evidence. Authoritative record: `docs/planning-decision-log.md`, “Business Owner D-D populated V2-to-V3 upgrade applicability — 14 December 2026”. Reviewer identities and outstanding approval/confirmation dates: **not provided**. D-A, D-B, D-C and all other decisions are unchanged.

### D-E — Runtime database LOCK TABLES privilege

**Current reading.** The dated approval text below is preserved. Its named-authority stages are historical under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Verify actual SQL, locking need, restricted-grant successes and denials, separate migration/runtime accounts and narrower alternatives. The runtime requirement stays UNRESOLVED. Grant expansion requires separate explicit authorization.

Sources: S2:G0/G1/G2; S5/S9 local acceptance; S11 runtime grants; M1-06. **Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved scope is:

#### Least-privilege requirement

- The EFS runtime database account must operate with the minimum privileges required for normal application execution.
- Do not grant `LOCK TABLES` to the runtime account merely to simplify migrations, testing, deployment, or administration.
- Migration and runtime database accounts must remain separate.
- Migration privileges must not leak into the runtime account.

#### Technical verification

Require Technical Authority to establish:

- Whether application runtime code actually requires `LOCK TABLES`.
- Whether any current transaction, concurrency-control, audit, policy, evidence, or idempotency operation depends on it.
- Whether the existing application and acceptance tests pass using the documented restricted runtime grants.
- Whether the Flyway migration process operates independently using its dedicated migration account.
- Whether any test or operational script accidentally relies on privileges unavailable to the runtime account.

Use actual code, SQL behavior, MySQL privilege checks, and acceptance evidence. Do not infer privilege requirements from assumptions.

#### Decision rule

- If no legitimate runtime requirement exists, retain the privilege restriction and explicitly document that `LOCK TABLES` is not required.
- If a legitimate requirement is discovered, document the exact operation, technical justification, security implications, and narrower alternatives.
- Any proposed privilege expansion requires explicit Technical Authority and Security Authority review.
- Do not weaken tenant isolation, transaction integrity, audit controls, or concurrency protections to avoid a privilege requirement.

**Technical Authority: PENDING. Security Authority: PENDING. Overall ratification: PENDING.**

**Runtime privilege determination: UNRESOLVED pending Technical Authority verification and Security Authority review.** Existing local acceptance records report error 1142 for policy `SELECT ... FOR UPDATE` under the initial grants, followed by passing tests after database-scoped `LOCK TABLES` was added. This is historical evidence for review, not a new finding that the privilege is unnecessary or an approval of its expansion. It does not replace the required operation-by-operation dependency review, independent migration-account verification, restricted-grant test evidence and narrower-alternative assessment.

No privileges were granted or revoked, and no new SQL, test or environment operation was executed for this record. The Business Owner approves the least-privilege requirement and verification/decision procedure only; technical need, grant design and any proposed expansion are not ratified by this approval. D-A, D-B, D-C, D-D and all other decisions are unchanged.

Accountable: TA establishes runtime dependencies, SQL behavior, test/script role separation and narrower alternatives; SA reviews privilege implications and any proposed expansion; IA/DBA supplies grant and deployment evidence; BO owns the approved least-privilege business scope. Authoritative record: `docs/planning-decision-log.md`, “Business Owner D-E runtime database LOCK TABLES privilege — 14 December 2026”. Outstanding reviewer identities and approval dates: **not provided**.

### D-F — Final M1 acceptance scope and evidence reconciliation

**Current reading.** The dated approval text below is preserved. Its named-authority stages are historical under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Complete classifications, exact criteria, methods, evidence, results, limitations and accountable dispositions. Record the applicable Business Owner decisions. Mandatory M1 acceptance still requires executed evidence.

Sources: S1; S2:G0–G4/65; S6 acceptance governance; S9/S10; all matrix rows M1-00–32. **Business Owner: APPROVED — 14 December 2026.** Authority: explicit Business Owner decision supplied in the current conversation; individual reviewer name not provided.

The approved scope is:

#### Complete acceptance classification

Every M1 acceptance requirement must have an explicit classification:

- Mandatory M1 requirement.
- Conditional requirement.
- Production prerequisite.
- Deferred requirement.
- Unresolved decision or requirement.

No requirement may be silently omitted, downgraded, or treated as excluded.

#### Evidence and acceptance criteria

For every mandatory M1 requirement, document:

- Exact acceptance criterion.
- Expected behavior and failure conditions.
- Required test or verification method.
- Evidence reference and location.
- Actual result and pass/fail status.
- Known limitations and outstanding defects.

A design decision, documentation update, or approval is not proof of implementation or a successful test.

#### Accountability and unresolved items

For every unresolved item, identify:

- Accountable authority or responsible role.
- Decision or evidence required.
- Dependencies and prerequisites.
- Whether it blocks M1 closure, T1 ratification, or production deployment.
- Explicit disposition: resolve, conditionally accept, defer, or exclude with authorized rationale.

Do not invent reviewer names or approvals.

#### Cross-authority ratification

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. The current T1 criteria are in §9.

Before T1 can close:

- Business Owner approval must be recorded.
- Technical Authority must review technical scope, implementation evidence, test sufficiency, and unresolved technical risks.
- Security Authority must review authentication, tenant isolation, authorization, audit controls, database privileges, and security-related exclusions.
- Infrastructure Authority must confirm applicable deployment, database, recovery, and operational requirements.
- All applicable decisions must have recorded outcomes and evidence.
- Any remaining unresolved item must have an explicitly authorized disposition. Mandatory blockers cannot be silently waived.

T1 may close only after the required authorities formally ratify the reconciled acceptance matrix.

M1 may close only after its mandatory acceptance requirements are actually satisfied and documented.

#### Explicit boundaries

- Approval of D-A through D-F does not itself close T1 or M1.
- Approval does not prove that any unverified implementation or test passed.
- Deferred features do not become implemented capabilities.
- Production prerequisites remain production prerequisites.
- No unresolved technical or security finding may be concealed by documentation changes.
- M2 remains unauthorized until M1 closure and explicit subsequent authorization.

**Technical Authority: PENDING. Security Authority: PENDING. Infrastructure Authority: PENDING where applicable. Overall ratification: PENDING.**

This approval establishes the reconciliation procedure and closure rules only; it does not approve every proposed row, its test sufficiency, or any unverified result. Existing row classifications, evidence and gaps remain visible, subject to recorded technical/security/infrastructure review. No implementation, new test result, authorized exception, or closure is established by this update. D-A through D-E are unchanged.

Accountable: BO owns the business scope approval; TA owns technical traceability and evidence sufficiency; SA owns security-control review; IA owns applicable deployment/database/recovery/operational confirmation. Authoritative record: `docs/planning-decision-log.md`, “Business Owner D-F final M1 acceptance scope and evidence reconciliation — 14 December 2026”. Outstanding reviewer identities and approval dates: **not provided**.

## 6. Proposed exclusions, deferrals and reconciliation notes

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. The 16–17 December scope notes govern identity sequencing. The measured M1 baseline remains mandatory.

M1-24–31 production-specific elements are proposed separate gates because the authorized shared foundation is standalone and deny-by-default, not because integration is inconvenient. Keep local authentication, grant safety, failure atomicity, tenant isolation and functional recovery mandatory. D-C now has Business Owner approval requiring a measured M1 capacity baseline; the measurement gap remains open and TA/SA ratification pending. Populated upgrades are conditional on an expressly reviewed scenario; no assumption that production is empty is allowed.

M1-12 export and M1-30/32 financial workflows/integrations are proposed future scope because final permissions, policies/contracts and implementation authorizations are absent. Their approval requires owner action; a deferral is never labelled Passed. No malware scan, legal archival, production monitoring or external payment reversal is claimed operational.

**Document tensions found (reported here; existing assessment unchanged):** S2 retains a proposal heading and “no authorization” at its historical drafting point, while later S5 records authorized implementation/remediation. Similarly, initialization-era technical/risk/roadmap files describe absent migrations/security/Docker; they are historical baselines. E1/E2 supersede historical “MySQL unavailable” results only for tested local scenarios. Gate 0's token wording and Slice 2's deployment prerequisite are not reconciled by a recorded scope approval; D-B must resolve them. No evidence found that contradicts the recorded final 43+3+1 passing counts. Broader gate completion cannot be inferred from those totals.

## 7. Required evidence and review procedure

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. Record evidence custody as an operational responsibility and use the internal decision workflow.

For each approved M row, retain its exact source, authorization/disposition, test inputs and expected outcomes, code/migration fingerprints, actual runtime/engine identity, command/run identity and sanitized result. Link each criterion to specific assertions, not just a green suite total. Use E1–E3 only for their demonstrated scope; archive sanitized copies under an appointed custodian. Do not expose credentials/raw backups. No technical tests need to run merely to approve T1's scope; execution belongs to separately authorized closure tasks.

Existing evidence can satisfy already-tested criteria after reviewer acceptance. Missing evidence expressly listed in M1-04/07–11/13–20/22–23 remains open until executed or explicitly reclassified with authority and rationale. Proposed new tests or features are not authorized by inclusion in this matrix. After any future approved technical change, run relevant MySQL checks and the required final Java 21 wrapper suite; never weaken assertions or edit applied migrations.

## 8. Approval and decision register

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. The open items and the Business Owner approvals remain tracked individually.

D-A through D-F Business Owner approvals are recorded on 14 December 2026 from the explicit decision supplied in this conversation; the individual reviewer name is not provided. No other approval, reviewer identity or signature is established. Fill remaining fields only from explicit recorded decisions; document date is not an approval date. A reviewer holding multiple roles must have that authority recorded, not assumed.

| Required role | Approval status | Reviewer identity | Approval date | Decision / covered row IDs | Rationale / conditions / authoritative evidence reference |
| --- | --- | --- | --- | --- | --- |
| Business owner | APPROVED for D-A through D-F business scope/procedure only; cross-authority ratification pending | Business Owner role; individual name not provided | 14 December 2026 (Business Owner decisions only) | D-A: M1-10–12; D-B: M1-07/24; D-C: M1-21/22/27; D-D: M1-23/31 conditional scope; D-E: M1-06 least-privilege procedure; D-F: classification/evidence/ratification rules, not individual test acceptance | Explicit conversation decisions; dated D-A through D-F records in planning-decision-log.md; TA/SA and overall ratification pending |
| Technical authority | Pending — Approval required | Not provided | Not provided | Not recorded | Not recorded |
| Security authority | Pending — Approval required | Not provided | Not provided | Not recorded | Not recorded |
| Infrastructure authority | Pending — Approval required | Not provided | Not provided | Not recorded | Not recorded |

| Decision ID | Rows / scope | Status | Approved disposition | Approver identity / date / rationale / evidence |
| --- | --- | --- | --- | --- |
| D-A | M1-10–12: audit history, advanced queries, export | Business Owner: APPROVED; TA: PENDING; SA: PENDING; overall ratification: PENDING | Bounded tenant-scoped role-authorized read-only history and successful-read audit events mandatory; advanced filtering, pagination and export deferred; safeguards preserved | Business Owner role, individual name not provided; 14 December 2026; explicit conversation decision recorded in dated planning log entry |
| D-B | M1-07/24: validation, assembled path, live issuer/gateway | Business Owner: APPROVED; TA: PENDING; SA: PENDING; overall ratification: PENDING | Independent JWT validation, valid actor/tenant context and fail-closed scoped authority mandatory for M1; actual trusted membership/role issuance, key trust/lifecycle and real gateway-chain verification are production prerequisites; no live implementation/verification claim or fabricated integration | Business Owner role, individual name not provided; 14 December 2026; explicit conversation decision recorded in dated D-B planning log entry |
| D-C | M1-21/22/27: functional recovery, capacity and production objectives | Business Owner: APPROVED; TA: PENDING; SA: PENDING; overall ratification: PENDING | Functional backup/restore and restored application reads, preserved evidence and a documented measured workload baseline mandatory for M1; approved production workload/growth, thresholds, RPO/RTO, retention and DR arrangements required before deployment; no invented values or off-host DR claim | Business Owner role, individual name not provided; 14 December 2026; explicit conversation decision recorded in dated D-C planning log entry |
| D-D | M1-23/31: populated upgrade applicability and rollout | Business Owner: APPROVED; TA: PENDING; SA: PENDING; IA applicability confirmation: PENDING; overall ratification: PENDING | Conditional testing mandatory before accepting supported populated V2 upgrades; fresh-deployment exclusion needs authoritative inventory and explicit IA confirmation, recorded evidence/rationale; applicability UNRESOLVED until then; no compatibility/pass claim | Business Owner role, individual name not provided; 14 December 2026; explicit conversation decision recorded in dated D-D planning log entry |
| D-E | M1-06: runtime locking privilege acceptance | Business Owner: APPROVED; TA: PENDING; SA: PENDING; overall ratification: PENDING | Minimum runtime privileges; separate migration account; no LOCK TABLES for convenience; TA must verify actual dependency/restricted-grant tests/account separation and alternatives; expansion needs TA/SA review; runtime requirement UNRESOLVED | Business Owner role, individual name not provided; 14 December 2026; explicit conversation decision recorded in dated D-E planning log entry |
| D-F | All remaining matrix rows, evidence custody and milestone boundary | Business Owner: APPROVED; TA: PENDING; SA: PENDING; IA: PENDING where applicable; overall ratification: PENDING | Explicit classification, per-requirement criteria/method/results/evidence/limitations, accountable unresolved-item dispositions and formal cross-authority ratification required; mandatory M1 requirements must actually pass; no closure or M2 authorization | Business Owner role, individual name not provided; 14 December 2026; explicit conversation decision recorded in dated D-F planning log entry |

### D-F evidence-completeness and unresolved-item snapshot

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. For each row retain the evidence gap, dependencies and gate impact. Record the actual responsible role and Business Owner disposition under §9.

Every mandatory-class row has an identifiable criterion and an evidence/source reference in §4 (including references explicitly describing missing evidence). **This is not a complete per-criterion acceptance record.** Expected failure cases, exact verification methods, actual pass/fail status, limitations and defect dispositions are not uniformly itemized/ratified for every mandatory criterion. The matrix must be reconciled to that level before closure under D-F; missing evidence is incomplete, not a failed test or a pass. No new execution is claimed.

All rows remain subject to TA/SA/IA review within their responsibilities. The following are the remaining unresolved findings/dispositions; grouped IDs retain their individual §4 criteria and evidence references. “Resolve” is a proposed action, not a signed exception or an implementation authorization.

| Requirement / related gap | Missing decision/evidence and dependencies | Responsible role | Gate affected | Disposition to record |
| --- | --- | --- | --- | --- |
| M1-00; T1; D-A–D-F | Named/authorized reviewers, formal outcomes and reconciled per-criterion ledger; depends on authority review, not just BO approval | BO/TA/SA/IA | T1 and M1 | Resolve; no closure granted |
| M1-01–03/05/20 | Review existing artifact/engine/migration/isolation/regression evidence; identify any required extra identifier cases; bind evidence to accepted artifact and appoint archive custodian | TA/SA/IA | T1 review and M1 evidence acceptance | Resolve evidence sufficiency/custody; retain existing tested passes only |
| M1-04; T11 | Partial-failure recovery boundary/rehearsal and recovery approver; depends on agreed applicable recovery scope | IA/TA | T1 and applicable M1 recovery | Resolve scope and missing evidence; no automatic waiver |
| M1-06; T7; D-E | Exact runtime LOCK TABLES dependency, restricted-grant and migration/script separation review, alternatives and security decision | TA/SA with IA/DBA | T1 and M1 | Resolve; no grant expansion approved |
| M1-07; D-B | Local validation evidence sufficiency and any required assembled signed-request path; depends on TA/SA review | TA/SA | T1 and M1 validation | Resolve; do not replace real integration with simulation |
| M1-08; T2 | Audit INSERT failure injection/atomicity across relevant services; needs authorized isolated fault matrix | TA | M1; T1 evidence standard | Resolve/test after separate authorization |
| M1-09; T9 | Authenticated denial/exception attribution and sanitized failure coverage; needs approved event fields and lifecycle verification | TA/SA | M1; T1 criteria | Resolve/test after separate authorization |
| M1-10; T8; D-A | Complete mandatory bounded-history/role/tenant/access-event evidence and TA/SA ratification | TA/SA | T1 and M1 | Resolve required retrieval evidence; advanced capabilities remain deferred |
| M1-11/12; D-A | TA/SA review of BO-approved advanced-filter/pagination/export deferral, preserving safeguards | TA/SA/BO | T1 disposition | Defer under recorded BO scope; no capability-completion claim |
| M1-13/14; T11 | MySQL policy lifecycle/negative/history evidence and sufficiency of bounded race schedules; needs TA/IA criteria review | TA/IA, BO for scope | M1; T1 evidence standard | Resolve missing cases/sufficiency; do not invent load targets |
| M1-15/16; T4 | MySQL JPEG/boundary/incomplete-upload, missing-content quarantine, reference/replacement/detachment history assertions | TA/SA | M1 | Resolve/test after separate authorization |
| M1-17/18; T3 | Durable idempotent effect, mismatch/rollback/replay and stale-revision MySQL evidence | TA, BO for scope | M1 | Resolve/test after separate authorization |
| M1-19; T10 | Assembled normal-profile MySQL runtime startup/health/denial/no-DDL/no-broker evidence; explicit smoke criterion needs ratification | TA/IA/SA | T1 scope and applicable M1 | Resolve scope and missing smoke evidence |
| M1-21/22; T5/T11; D-C | Review preserved local restore/read results; capacity baseline lacks described measured workload/method/results; depends on technical/infrastructure measurement definition | TA/IA/SA | T1 ratification and M1 measured baseline | Resolve baseline; retain functional restore evidence, no DR claim |
| M1-23; T6; D-D | Authoritative inventory and IA applicability confirmation absent; if supported populated V2 exists, upgrade/failure/recovery evidence required | IA/DBA/TA/SA | T1 disposition and conditional upgrade acceptance | Applicability UNRESOLVED; conditional acceptance/exclusion only with authorized rationale and evidence |
| M1-24; P8; D-B | Actual trusted issuer/membership/tenant-role/key/gateway integration and negative tests absent | SA/IA with IAM/gateway roles | Production; T1 boundary ratification | Production prerequisite; resolve before protected access |
| M1-25/26; P1–P3 | Actual production inventory, ownership, TLS/secrets lifecycle and separate restricted accounts not provisioned/verified | IA/SA | Production | Production prerequisite; resolve on approved target |
| M1-27; P4; D-C | Production workload/growth, thresholds, RPO/RTO, retention, DR arrangements/owners and tests need authority decisions | IA/BO/SA | Production | Production prerequisite; no assumed values |
| M1-28; P6/P7 | Audit/security collection, access, grant monitoring, response/incident ownership and retention not verified/approved | SA/IA/BO | Production | Production prerequisite; resolve before activation |
| M1-29/30; P5/P6/P9 | Evidence/scan/retention/preservation/deletion, permissions/delegation/employee scope, correction authority and financial/statutory policies missing | BO/SA and competent policy authorities; IA for capacity | Production and affected domain scope | Production prerequisite / deferred domain requirement as classified; no invented rules |
| M1-31; P10 | Target-specific migration/recovery operators, preflight approvals and staging rehearsal absent; depends on inventory and D-D applicability | IA/TA/SA | Conditional rollout / production | Conditional requirement; resolve before applicable rollout |
| M1-32 | Domain/API/report/ERP/cash/accounting contracts and separate authorization absent | BO/TA | Future milestone / production activation | Deferred; M2 remains unauthorized |

No mandatory blocker is removed by this snapshot. In particular, measured capacity and identified missing technical verification evidence remain unsatisfied. Every exclusion, deferral or conditional acceptance needs the recorded authority/rationale required by D-F; no silent downgrade is authorized.

## 9. Exact T1 closure criteria

**Current criteria.** T1 remains **OPEN** under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026) until all of the following are recorded for an internally consistent scope:

1. Classify every requirement as mandatory, conditional, a production prerequisite, deferred or unresolved. Record conditional triggers and evidence-backed applicability. Give exclusions and deferrals explicit rationale and provenance.
2. For each mandatory requirement, record the exact criterion, expected positive and negative cases, method, artifact and environment, evidence reference, actual result or explicit pending execution status, limitations and defects. Preserve the bounds of earlier results.
3. Give every unresolved item its dependencies, accountable responsibilities, gate impact, and explicit disposition. Record missing evidence and its owner. An authorized disposition of an open item does not establish a passed test or waive a mandatory M1 requirement.
4. Link the reconciled matrix to Codex's evidence, ChatGPT's advisory assessment, and the Business Owner's applicable scope and acceptance decisions. Track execution authorizations and evidenced external obligations separately.

T1 scope disposition does not complete M1. M1 stays **OPEN / BLOCKED** until the applicable mandatory technical and operational evidence is satisfied and the Business Owner records acceptance. **TI-01 MySQL verification NOT VERIFIED. All 81 BO-M1-05 cases NOT RUN. M2 NOT AUTHORIZED. Placeholder implementation NOT AUTHORIZED.**

### Historical T1 closure wording

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope.

Under Business Owner-approved D-F, T1 closes only after the required authorities formally ratify the reconciled matrix within their responsibilities (Infrastructure Authority where applicable), and:

1. Every row has a final approved classification, acceptance criterion and accountable reviewer; no U is silently treated as excluded. Any unresolved matter retained must have an explicit blocking/deferred disposition, trigger and responsible authority.
2. D-A–D-D have explicit decisions, plus D-E/D-F for privileges and overall scope. Each decision identifies source, rationale, conditions, approver identity/date and authoritative approval reference.
3. Mandatory evidence requirements and missing tests are agreed; conditional scenarios have inventory or future pre-deployment verification obligations; production/future requirements remain visible and blocked before their activation.
4. Approval explicitly distinguishes proposal details from prior approved directions and implementation records, without claiming a past gate approval that was never recorded.
5. The resulting ratified matrix is preserved in the decision record through a separately authorized documentation update.

**T1 ratification settles scope only. M1 may close only after mandatory acceptance requirements are actually satisfied and documented.** Approval is not implementation/test evidence; deferred features remain unimplemented and production prerequisites remain prerequisites. No technical/security finding may be concealed. M2 remains unauthorized until M1 closure and explicit subsequent authorization.

## 10. Questions requiring human decisions

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. Use the current D-A–F cross-reference at the top for evidence and actual decisions still needed.

- TA/SA: Review and ratify D-A’s approved business boundary and its technical/security acceptance criteria; Business Owner scope approval does not supply your approvals.
- TA/SA: Ratify D-B’s Business Owner-approved M1/production boundary and review validation evidence; determine any additional assembled signed-request-to-MySQL acceptance criteria without claiming real identity-chain verification.
- TA/SA/IA: Ratify D-C’s Business Owner-approved scope and define the explicitly described technical workload, environment and measurement method; establish the missing capacity baseline without assuming production targets. BO/IA must approve production workload/growth, thresholds, RPO/RTO, retention and DR responsibilities before deployment.
- IA: Supply authoritative deployment inventory and explicit D-D applicability confirmation with evidence/rationale; applicability remains UNRESOLVED meanwhile. TA/SA: Review and ratify the conditional upgrade-testing scope and technical safety criteria.
- TA/SA/IA: Complete D-E’s actual-code/SQL/grant/test verification and narrower-alternative review; runtime LOCK TABLES need and privilege design remain unratified. No expansion is authorized by the Business Owner policy approval.
- All authorities: Who holds each approval role, and are the proposed mandatory checks, explicit deferrals and evidence requirements accepted?

Stop after this proposal. No closure actions have been implemented. **T1 remains Approval required.**


## Dated M1-19 scope disposition — 15 December 2026

**Historical record.** Approval, mandate and ratification language in this section preserves the original record. Those fields are non-operative under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). Technical criteria and evidence gaps retain their recorded scope. The recorded five-part scope is approved. Separate-target allocation, operation releases and actual smoke evidence still remain pending or NOT RUN as recorded.

Business Owner **BO-M1-06 APPROVED** the corrected five-part M1-19 scope: assembled normal-profile startup against an explicitly authorized and verified separate MySQL target; public `/actuator/health`; unauthenticated protected-route denial; no Hibernate schema DDL; and no RabbitMQ/external ERP dependency for startup or health. A positive HTTP-to-MySQL business route is **excluded** from M1-19. [O-05](m1-authority-review-feedback-register.md)/[TA-07](m1-authority-action-package.md) retain the separate additional-positive-path question, which needs its own rationale and Business Owner decision. The [formal dated decision](planning-decision-log.md) and [decision package](m1-business-owner-decision-package.md) control; the earlier proposal wording above is historical. BO-M1-01–05 principles are recorded in those sources without altering D-A–D-F. TA/SA/IA ratification, separate-target allocation and operation-specific connection/startup/healthcheck releases remain **PENDING**; actual M1-19 result **NOT RUN**. **TI-01 NOT VERIFIED; T1 OPEN; M1 OPEN; M2 NOT AUTHORIZED.** This addendum is documentary only; no test, database, container, infrastructure, credential, retained-evidence or Git operation occurred.
