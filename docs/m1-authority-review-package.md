# EFS M1 formal authority review package

> **Governance reconciliation, 17 December 2026.** Named authority, institutional sign-off, mandate and external ratification fields below are historical and non-operative as EFS approval stages. The [current governance](m1-review-governance-model.md#current-governance--17-december-2026) applies. Preserve all recorded Business Owner decisions, substantive evidence requirements, operational controls and applicable execution boundaries.

Prepared: 14 December 2026. **For review — no cross-authority ratification granted.**

## 1. Review purpose and current status

## How to use this record now

The [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026) controls this historical record. For each open item, keep its identifier, substantive requirement, evidence and actual result, dependencies, accountable role, gate impact and disposition. Record Codex's authorized verification, ChatGPT's advisory recommendation and the Business Owner's decision separately. Preserve any independently applicable obligation with its source and evidence. Scope, execution authorization and acceptance remain distinct. Use the [current T1 criteria](m1-acceptance-scope-decision-matrix.md#9-exact-t1-closure-criteria).

O-01 still requires an internally consistent matrix, per-criterion evidence and recorded Business Owner disposition. O-09 retains the approved audit-feature deferral and its safeguards. O-13 retains the approved five-part M1-19 smoke and needs actual evidence. O-15 still needs authoritative inventory and an applicability decision. O-16 is an M6 prerequisite for protected production access. All O-01–O-22 evidence gaps and original dispositions remain visible. Neither the retirement of historical approval fields nor this clarification supplies a result, an operation release or a new decision.

**T1 OPEN. M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. All 81 BO-M1-05 cases NOT RUN. M2 NOT AUTHORIZED. Placeholder implementation NOT AUTHORIZED.**

### Historical review purpose

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable.

Request Technical Authority (TA), Security Authority (SA) and Infrastructure Authority (IA) review of the M1 acceptance scope, evidence sufficiency, conditional applicability and outstanding findings. Business Owner (BO) approved D-A through D-F on **14 December 2026**, limited to the scope/procedures recorded below.

The readiness assessment concluded **READY WITH EXPLICIT OPEN ITEMS**. Authority review may begin; this is not unconditional ratification, technical acceptance of every criterion, production approval or permission to implement remediation. **T1 and M1 remain open. M2 remains unauthorized.**

**Initial preparation (historical):** This package created no new decisions or test results. Only this document was created; no existing documents, implementation, grants, retained data or infrastructure changed. No tests, migrations or Git operations were run. The package is suitable for circulation by the owner; no circulation or external message was sent by its preparation.

**Recovery-scope update — 15 December 2026:** Business Owner D1/D2/D3/D5/D6 APPROVED; D4 APPROVED IN PRINCIPLE. See §10. All Infrastructure/Technical/Security confirmations and operation-specific releases remain pending; no execution is authorized.

**BO-M1 business-decision update — 15 December 2026:** BO-M1-01–06 Business Owner **APPROVED** as principles/scope only; see §11 and the [dated planning log](planning-decision-log.md). No TA/SA/IA/IAM outcome, implementation authorization, database operation, verification result or T1/M1 ratification is inferred. The historical PENDING fields below describe technical/evidence acceptance, not these newly recorded business decisions.

### Adopted governance workflow — 14 December 2026

The Business Owner adopted the [AI-assisted M1 review governance model](m1-review-governance-model.md), recorded in the [decision log](planning-decision-log.md), “Adoption of AI-assisted M1 review governance — 14 December 2026”. The owner is the only current human decision-maker. Codex supplies authorized implementation verification and reproducible findings; ChatGPT independently challenges architecture, security, financial-control and evidence sufficiency and issues **ACCEPT / ACCEPT WITH CONDITIONS / REJECT** as advisory recommendations; the Business Owner then makes the formal project decision, with rationale, conditions and evidence recorded separately.

For each mandatory requirement: inspect/verify under authorization → evidence report → independent advisory challenge → recommendation → Business Owner formal decision → recorded disposition. ChatGPT must disclose reliance on its own prior design and challenge it. Codex cannot approve its implementation or fabricate independent sign-offs. No institutional/legal/regulatory certification is supplied by either AI. Where independent human review is required by policy, regulation, contract or production risk, it remains mandatory; material unresolved security/financial risks cannot be accepted merely on favorable AI advice.

The Technical/Security/Infrastructure briefs below remain specialist review criteria. Their pending authority fields are preserved and do not appoint ChatGPT or Codex as institutional authorities. Record AI advisory outcomes separately from human project decisions using the [feedback register](m1-authority-review-feedback-register.md). Historical cross-authority requirements and pending approvals are not silently waived or converted: any future reconciliation must be explicit and preserve required independent human review. D-A–F and their statuses are unchanged. **T1 and M1 remain open; M2 remains unauthorized.** Governance adoption resolves no technical/security blocker.

| Review stage | Current record | Permitted meaning |
| --- | --- | --- |
| Codex findings/evidence | PENDING for subsequent item-specific verification | Actual authorized observations; no self-approval |
| ChatGPT recommendation / own-design dependency disclosure | PENDING | Advisory ACCEPT / ACCEPT WITH CONDITIONS / REJECT; no authority sign-off |
| Business Owner formal decision on recommendation | PENDING for subsequent technical/evidence acceptance; D-A–F preserved; recovery business decisions recorded in §10 | Explicit human project decision with scope/rationale/conditions/evidence |
| Required external human authority review | PENDING where applicable | Actual independent authority record only; no AI substitution |

## 2. Authoritative inputs and evidence navigation

| Ref | Record and exact review location | Use / boundary |
| --- | --- | --- |
| A | [Acceptance-scope decision matrix](m1-acceptance-scope-decision-matrix.md), §4 M1-00–32, §5 D-A–F, §8 registers/snapshot, §9 closure criteria | Requirement and BO decision baseline; proposed technical details are not automatically approved. |
| B | [Planning decision log](planning-decision-log.md), dated “Business Owner D-A” through “Business Owner D-F” entries; original design/implementation authorizations | Approval provenance; preserve historical decisions rather than infer authority from document editing. |
| C | [Final closure assessment](m1-final-closure-assessment.md), partial D-A–F approvals, T1–T11 and P1–P10 | Technical/operational gap and responsibility references; historical questions read subject to later BO decisions. |
| D | [M1 acceptance report](m1-acceptance-report.md), “Authorized local Docker acceptance”, “Limits and remaining gate work”, “Final Java regression verification” | Recorded local MySQL/Java outcomes and limitations; earlier unavailable-environment sections are historical. |
| E | [T1 readiness assessment](m1-t1-ratification-readiness-assessment.md), §2 evidence register R1–R15, §3 approvals, §4 mandatory row analysis, §§5–8 authority checklists/blockers | Independent readiness analysis and source-to-assertion mapping; not formal authority sign-off. |
| F | [Applicable service instructions](../AGENTS.md); parent `/home/server/fms-saas/AGENTS.md` | Approval boundaries, separation of milestones and integrity requirements. |
| L1 | `docker/mysql-acceptance/.private/flyway-verification.2jJ1EgsG`, lines 2–15, referenced by E:R10 | Prior identity/migration/checksum/grant/failure assertions. |
| L2 | `docker/mysql-acceptance/.private/service-tests.log`, lines 27–39; `.private/restore-tests.log`, lines 28–35, referenced by E:R11 | Prior final service and restored-read results. |
| L3 | `/tmp/efs-m1-docker-final-java.log`, lines 142–149 and per-class summaries, referenced by E:R12 | Prior final Java regression run. |

Direct supporting sources: [verifier](../scripts/verify-flyway-mysql.sh), [MySQL test assertions](../src/test/java/com/saas/employeefinance/mysql/MySqlAcceptanceIT.java), [control tests](../src/test/java/com/saas/employeefinance/control/ControlServicesTest.java), [security tests](../src/test/java/com/saas/employeefinance/security/), [deployment README](../README.md), [local procedure](../docker/mysql-acceptance/README.md), [helper](../docker/mysql-acceptance/local.py), [migrations](../src/main/resources/db/migration/). E identifies relevant methods and assertion limits.

Prior recorded outcomes: Java 21 suite **43 passed**, separate MySQL service suite **3 passed**, restored-read suite **1 passed**, each final run with zero failures/errors/skips. Local engine: MySQL 8.4.13. These results do not cover every outstanding criterion. Local files are not a durable evidence archive; some are ignored or temporary. Circulation should use sanitized copies with controlled custody, never credentials or raw private backups. This package does not claim new access to or execution of those artifacts.

## 3. Decision review register

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Use the [current acceptance cross-reference](m1-acceptance-scope-decision-matrix.md#current-use-of-historical-approval-fields--17-december-2026) for D-A–F and M1-19 evidence and applicable Business Owner decisions.

All six have BO approval dated 14 December 2026. TA/SA approvals and overall ratification remain **PENDING** for each. IA review is pending where applicable; D-D specifically requires pending applicability confirmation. Reviewer identities are not established.

| Decision / rows | Approved business scope, without expansion | Required authority review and outstanding evidence | References |
| --- | --- | --- | --- |
| D-A / M1-10–12 | Bounded tenant-scoped role-authorized read-only history mandatory; successful reads audited. Advanced filtering, pagination and export deferred; isolation, authorization, immutability and traceability preserved | TA/SA ratify mandatory retrieval evidence and protected deferral; IA reviews access/log operations where applicable. No claim deferred capabilities exist | A:D-A; B dated D-A; E §3/§4 M1-10 |
| D-B / M1-07/24 | Independent JWT signature/issuer/audience/expiration/claims, valid actor/tenant and fail closed mandatory. Arbitrary claims/client roles do not prove membership; unscoped roles grant no authority. Real issuer/membership, role/key lifecycle and gateway-chain integration/negative tests before protected production access; no fabricated integration | TA/SA local validation review; IA/IAM/gateway deployment verification pending. No live integration implemented/verified claim | A:D-B; B dated D-B; E §6 |
| D-C / M1-21/22/27 | Functional backup/restore, restored application reads and preserved evidence mandatory; explicitly described measured capacity workload baseline mandatory. Approved production workload/growth/thresholds/RPO/RTO/retention/DR responsibilities required; no invented values or untested off-host DR claim | TA/SA/IA review local recovery evidence and missing baseline; authorized BO/IA decisions needed for production objectives | A:D-C; B dated D-C; D recovery/limits; E §7 |
| D-D / M1-23/31 | Supported populated V2 upgrades require preservation and failure/recovery tests before that path is accepted. Clean migration is insufficient. Fresh-only exclusion needs authoritative inventory, explicit IA confirmation and recorded rationale. Applicability UNRESOLVED until then | TA/SA review upgrade safety; IA applicability confirmation PENDING. No populated-upgrade pass or exclusion recorded | A:D-D; B dated D-D; E §7 |
| D-E / M1-06 | Minimum legitimate runtime privileges, separate migration account, no LOCK TABLES for convenience. TA must establish actual runtime dependency, restricted-grant tests, independent Flyway/script role behavior and narrower alternatives; expansion requires TA/SA review without weakening controls | TA/SA determination PENDING; IA supplies exact grant/deployment evidence. Historical 1142 and grant-enabled success are review evidence, not final justification | A:D-E; B dated D-E; D failure record; E §5 |
| D-F / all rows | Explicit classification; mandatory criterion/method/result/evidence/limitations; accountable unresolved-item disposition; formal cross-authority ratification before T1 closure; actual mandatory acceptance before M1 closure. Approvals do not prove tests; no silent waiver or concealed finding; M2 separately unauthorized | TA/SA and applicable IA review, per-criterion ledger, custodians and formal outcomes PENDING | A:D-F/§§8–9; B dated D-F; E §§8–10 |

BO approval of these scopes does not approve every proposed technical test, its sufficiency or an exception. Formal reviewers must identify the exact rows and decision aspects covered by their outcome.

## 4. Technical Authority review brief

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Retain these technical verification topics.

TA should review E §4's complete analysis of all 21 mandatory-class rows and provide explicit outcomes for:

- **Migrations and compatibility:** clean/repeat/checksum, managed/unmanaged fixtures and partial DDL detection have local evidence. Define recovery sufficiency and review D-D inventory-triggered populated V2 upgrade requirements; no automatic Flyway repair or transactional-DDL assumption.
- **Assembled MySQL startup:** current MySQL tests manually construct proxied services; assembled Spring tests use H2. Confirm M1-19 criterion and identify missing normal-profile runtime-account startup/health/routes/no-DDL/no-broker evidence.
- **Atomicity:** distinguish caller-exception rollback from injected audit INSERT failure across policy, evidence, correction and idempotency operations. Agree exact failure assertions and durable state/audit/key outcomes.
- **Policy lifecycle/concurrency:** review maker/checker negatives in valid states, historical hashes, effective resolution, activation/audit consistency and limited two-contender overlap races. Existing bounded concurrency results do not certify exhaustive scheduling/load/deadlocks.
- **Durable idempotency/stale state:** supplier execution counts are not durable posting evidence. Require appropriate synthetic durable-effect, mismatch/rollback/commit/replay and stale-revision verification, without implementing financial workflows.
- **Privileges:** determine exact SQL operations requiring additional locking privilege, evaluate restricted grants and narrower alternatives with SA/IA, and verify migration/script roles independently. Historical LOCK TABLES use is not an approval or evidence it can be removed safely.
- **Evidence lifecycle/integrity:** review missing MySQL JPEG/boundary/interrupted-upload, quarantine persistence, replacement/detach/multiple-reference tests and production default-deny ownership behavior.
- **Capacity methodology/results:** D-C requires measured observations under an explicit technical workload, not invented production thresholds. No capacity study exists in the current evidence.
- **Reproducibility/custody:** bind source/test/migration versions, exact image digest, environment/method and assertion-level outcomes to the accepted artifact. Appoint evidence custodian and preserve prior successful and failed diagnostic context appropriately.

Requested TA outcome: identify accepted evidence, unsatisfied criteria, additional required methods, proposed-condition owners and unresolved risks. Do not use a suite total as approval of all rows.

## 5. Security Authority review brief

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Retain these security verification topics.

SA should provide row-specific outcomes on:

- **JWT trust boundary:** signatures/issuer/audience/time/required claims and trusted tenant/actor context; strict role scope and fail-closed trust assertion. Signed test tokens/mocked JWKS prove local validation, not real membership. Review any additional assembled-path evidence and cached-key/membership limitations.
- **Tenant/authorization/maker-checker:** case-distinct tenant IDs, composite FKs, principal authenticity, tenant-bound reads/writes, domain owner hooks and valid-state maker/checker denial. Synthetic test authority is not a production permission catalogue.
- **Audit:** runtime UPDATE/DELETE denials and immutable application paths; bounded tenant/role-authorized history and successful-read events; adequate requested-resource/access traceability. Advanced query/export deferrals preserve all safeguards and are not implementation passes.
- **Evidence:** owner/tenant access, bounded decodable formats, hashes, missing/corrupt-content refusal and persistent quarantine; no scanning or business admissibility claim. Review missing lifecycle/negative assertions.
- **Failure handling:** full security-chain denials and exception attribution, context cleanup, safe log fields and information disclosure. E identifies filter-order/context and exception-status timing concerns as unverified risks, not reproduced defects. Need explicit accepted fields and tests.
- **Runtime privilege restrictions:** migration/runtime separation, no privilege leakage, immutable record denial, LOCK TABLES implications and narrower alternatives. Table grants do not enforce tenant rows or prevent privileged DBA mutation.

Requested SA outcome: accept/reject specific control evidence and proposed exclusions, identify security conditions and required verification. No grant expansion or weaker isolation is authorized by this package.

## 6. Infrastructure Authority review brief

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Retain actual target inventories, privilege evidence, custody, recovery and operator responsibilities.

IA should provide explicit confirmation or findings on:

- **Deployment inventory:** authoritative supported-installation inventory and populated-V2 applicability. Retained test fixtures are not that inventory. No fresh-only exclusion without IA confirmation and evidence/rationale.
- **MySQL ownership/account separation:** intended target identity/patch/network/owner, distinct migration/runtime/inspection accounts and exact grants. Review local SELECT-only provisioning stage/final table grants/locking privilege; production accounts and secrets remain separate prerequisites.
- **Backup/restore:** actual local logical restore and application-read evidence, data/schema/FK comparison limits, evidence custody and recovery approver. Same-server restoration reuses accounts; it does not prove off-host recovery, account/key restoration or production objectives.
- **Capacity:** define technical workload/environment/method and resource limits for subsequent authorized baseline measurements; record observed results/limits honestly. Production workload/growth/performance thresholds require authorized decisions, not guessed test assumptions.
- **Production recovery:** obtain approved RPO/RTO, backup schedule/retention, DR arrangements and responsible roles; verify against those objectives before production.
- **Operations:** migration/recovery release ownership, monitoring/grant-change/event reconciliation, incident escalation/responders, backup access/trust lifecycle and real IAM/gateway capabilities. No capability is established merely by documentation or log statements.

Requested IA outcome: confirmed applicability, reviewed local-versus-production boundaries, accountable operational roles and evidence/conditions. Record any NOT APPLICABLE decision with its inventory-backed scenario and authority; never use it to conceal a mandatory blocker.

## 7. Explicit open-item register

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. The 22 original items remain traceable to their evidence and gate impact.

Status values below preserve the readiness assessment. Missing evidence means incomplete verification, not a newly executed failing test. Reviewer outcome for every item is **PENDING**. “Resolve” indicates the proposed next disposition; it is not permission to implement or a signed exception.

| ID / requirement link | Description and required decision/verification | Evidence required / dependency | Accountable authority | T1 / M1 / production impact | Current status | Reviewer outcome |
| --- | --- | --- | --- | --- | --- | --- |
| O-01 / M1-00, D-F | Ratify reconciled classifications, criteria and authorized dispositions | A §§4/8/9 and E §4; actual reviewer mandate/identity/date, per-criterion method/results/limits and formal references | BO/TA/SA/IA | T1 and M1 closure | Cross-authority ratification absent; resolve | PENDING |
| O-02 / M1-01/02/03/05/20 | Accept artifact/engine/migration/isolation/regression evidence and appoint custodian | D/E:R7/R10–12; artifact-bound sanitized archive, exact image/code/test fingerprints, applicable extra identifier assertions | TA/SA/IA | T1 evidence review; M1 evidence custody | Bounded prior successes; custody/sufficiency partial | PENDING |
| O-03 / M1-04/21, T11 | Define partial-failure recovery boundary and accept local restore evidence | L1 partial DDL/history; L2 restored reads; helper comparison and retained comparison record; operator/approver; applicable recovery rehearsal | IA/TA with SA | T1 scope; M1 functional recovery | Local recovery supported; partial-failure recovery/ownership incomplete | PENDING |
| O-04 / M1-06, D-E | Determine legitimate runtime LOCK TABLES need and alternatives; verify least privilege/account/script separation | A:D-E; D failure record; E §§5–7; actual SQL/dependency/grants/identity and restricted-grant positive/negative outcomes | TA/SA with IA/DBA | T1 and M1; target provisioning production | Runtime determination UNRESOLVED; no expansion approval | PENDING |
| O-05 / M1-07, D-B | Review authentication/tenant-context evidence and additional assembled-path needs | E:R9/R14 and L3 signed-token/negative cases; identify any missing request-to-MySQL checks; real issuer remains production | TA/SA | T1 and M1 local validation | Component evidence passes bounded cases; sufficiency partial | PENDING |
| O-06 / M1-08, T2 | Verify failure atomicity beyond caller exceptions | L2 rollback assertions; separately authorized audit INSERT fault matrix for policy/evidence/correction/idempotency; durable state/audit/key assertions | TA with SA | T1 evidence standard; M1 | Injected-failure evidence incomplete | PENDING |
| O-07 / M1-09, T9 | Verify sanitized attributed denial/exception/integrity tracing | E §§4/6 and source; approved safe fields, full-chain captured-log negative tests, no secrets; investigate filter lifecycle risks | SA/TA | T1 criteria; M1 failure tracing | Partial evidence; risks not reproduced defects | PENDING |
| O-08 / M1-10, D-A | Verify mandatory audit-read role/tenant/bounds/access-event coverage | A:D-A; E §4; explicit MySQL negative roles/limits/order/safe output/read-audit assertions, including access-audit failure and resource traceability review | TA/SA | T1 and M1 | Implementation/subset tests present; full evidence partial | PENDING |
| O-09 / M1-11/12, D-A | Review safe advanced-filter/pagination/export deferral | A/B:D-A approval; safeguards and unavailable-capability boundary | TA/SA; BO scope preserved | T1 disposition; future authorized feature scope | BO deferral approved; authority ratification pending; not implemented | PENDING |
| O-10 / M1-13/14 | Complete policy lifecycle and concurrency review | E:R8/R9/R15, L2/L3; valid-state maker negatives, old hashes/effective resolution, version/activation/audit consistency; agreed race schedules | TA/SA with IA | T1 test sufficiency; M1 | Sequential H2/bounded MySQL successes; full MySQL matrix partial | PENDING |
| O-11 / M1-15/16, T4 | Complete evidence lifecycle/ownership/integrity evidence | L2 PNG/hash/corruption/missing-content; E §4; JPEG/boundary/incomplete upload/persistent quarantine/replacement/detach/multi-reference assertions | TA/SA | M1; T1 evidence criteria | Partial; scoped synthetic owner checks do not establish production permissions | PENDING |
| O-12 / M1-17/18, T3 | Verify durable idempotency and stale revisions | E:R8/R9/R15; durable synthetic effect, concurrent unequal hash, rollback/retry, committed response-loss replay, stale revisions and authorized correction negatives | TA with SA; BO domain boundary | M1; T1 method/scope | Supplier count/reference and duplicate links pass; durable/retry/stale evidence incomplete | PENDING |
| O-13 / M1-19, T10 | Ratify and verify assembled MySQL application startup | E §4/§5; approved smoke method, actual normal-profile runtime-account health/routes/no-DDL/no-broker evidence | TA/IA/SA | T1 criterion; applicable M1 smoke | No execution evidence; source matrix calls test a new proposal | PENDING |
| O-14 / M1-22, D-C | Establish measured capacity baseline | A/B:D-C; explicit described workload/environment/method, sizes/measurements/results/limits and evidence; technical workload review first | IA/TA with BO/SA | M1 mandatory baseline; T1 method/disposition | UNSATISFIED; no measured study; no production thresholds inferred | PENDING |
| O-15 / M1-23, D-D | Determine populated-upgrade applicability and required tests | Authoritative inventory and IA confirmation; if supported populated V2 exists, preserved data/control records/FKs/case-sensitive IDs/application reads plus failure/recovery proof | IA/DBA/TA/SA | T1 applicability; conditional upgrade path | Applicability UNRESOLVED; no populated-upgrade pass/exclusion | PENDING |
| O-16 / M1-24, P8 | Verify real production identity/membership/tenant-role/key/gateway chain | A/B:D-B; actual configured identity-chain integration/negative tests, key lifecycle and forwarding evidence | SA/IA with IAM/gateway owners | Production access; T1 boundary review | External prerequisites blocked/unverified; not local simulation acceptance | PENDING |
| O-17 / M1-25/26, P1–P3 | Provision/review production database, TLS/secrets and distinct restricted accounts | C P1–P3; approved target/inventory/owners/network/patch, secret lifecycle, exact grants and negative checks | IA/SA | Production; T1 boundary review | Production capability/ownership evidence absent | PENDING |
| O-18 / M1-27, P4 | Approve production workload/growth/thresholds and recovery/retention/DR arrangements | A/B:D-C; authorized numerical decisions, schedules, RPO/RTO/retention, responsibilities and actual recovery against objectives | BO/IA with SA | Production; T1 boundary review | Decisions and verification outstanding; no invented values | PENDING |
| O-19 / M1-28, P6/P7 | Establish audit/security monitoring and incident response | C/E; access/retention, ingestion/alerts/grant monitoring/event reconciliation, named responsible roles and synthetic incident exercise | SA/IA with BO policy authority | Production; T1 operational disposition | Collection/response capabilities not verified | PENDING |
| O-20 / M1-29/30, P5/P6/P9 | Resolve evidence business/scan/preservation policies, permissions and financial authority rules | C P5/P6/P9 and A §4; authorized business/legal/statutory sources, domain scope, worked rules and infrastructure constraints as applicable | BO/SA and competent policy roles; TA/IA support | Production use and affected future domain implementation | Policy approvals absent; technical defaults are not business policy | PENDING |
| O-21 / M1-31, P10 | Approve target-specific migration/recovery execution | C P10, A:D-D; deployment identity/history/preflight/backup checks, release/recovery operator, staged rehearsal and stop conditions | IA/TA/SA | Conditional rollout and production | Target runbook/ownership/rehearsal incomplete | PENDING |
| O-22 / M1-32 | Preserve domain/API/report/ERP/cash/accounting milestone boundary | A/B authorizations and C exclusions; future approved contracts/rules/scope/test evidence before implementation | BO/TA with SA/IA where applicable | Future milestone; production activation | Deferred; no M2 authorization | PENDING |

This register covers all open findings in E and A's D-F snapshot. Related criteria remain individually identified in A/E; grouping does not omit, lower or waive them. Every mandatory-class row has criterion/reference fields, but a complete ratified per-criterion ledger is still missing. Missing measurement and verification blockers remain unsatisfied.

## 8. Formal review and sign-off register

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Preserve recorded Business Owner decisions. Use the current workflow above for new decisions.

Each reviewer must record the exact decision/row/open-item IDs covered, accepted evidence, remaining conditions and gate impact. Allowed outcomes: **APPROVED / APPROVED WITH CONDITIONS / REJECTED / NOT APPLICABLE**. Pending means no outcome yet; it is not a fifth approval. NOT APPLICABLE requires evidence, applicability trigger and authorized rationale. Conditions must identify owner, required evidence and release/closure restriction; they cannot silently waive a mandatory M1 requirement.

### Business Owner

| Field | Record |
| --- | --- |
| Reviewer identity | Business Owner role; individual identity not provided |
| Review/approval date | 14 December 2026 for D-A–F; 15 December 2026 for recovery D1–D6 and BO-M1-01–06; package-wide review date PENDING |
| Decision | APPROVED for D-A–F business scopes, recovery D1/D2/D3/D5/D6 and BO-M1-01–06 principles/scope; recovery D4 APPROVED IN PRINCIPLE. No operation release, package-wide technical acceptance or ratification inferred |
| Conditions/findings | All pending cross-authority approvals and open items retained; prior decisions unchanged |
| Evidence | A §5/§8; B dated D-A–F, recovery D1–D6 and BO-M1-01–06 entries; §§10–11 below |
| Signature/formal approval reference | Explicit Business Owner decisions transcribed in B; individual signature not provided; any additional package endorsement PENDING |

### Technical Authority

| Field | Record |
| --- | --- |
| Reviewer identity | PENDING |
| Review date | PENDING |
| Decision | PENDING — select one allowed outcome when formally reviewed |
| Conditions/findings and covered IDs | PENDING |
| Evidence references accepted / missing | PENDING |
| Signature/formal approval reference | PENDING |

### Security Authority

| Field | Record |
| --- | --- |
| Reviewer identity | PENDING |
| Review date | PENDING |
| Decision | PENDING — select one allowed outcome when formally reviewed |
| Conditions/findings and covered IDs | PENDING |
| Evidence references accepted / missing | PENDING |
| Signature/formal approval reference | PENDING |

### Infrastructure Authority

| Field | Record |
| --- | --- |
| Reviewer identity | PENDING |
| Review date | PENDING |
| Decision | PENDING — select one allowed outcome when formally reviewed |
| Conditions/findings and covered IDs | PENDING; D-D applicability confirmation specifically PENDING |
| Evidence references accepted / missing | PENDING; authoritative deployment inventory not supplied |
| Signature/formal approval reference | PENDING |

A person holding multiple authority roles must have that mandate explicitly recorded; no identity or delegated power is assumed. No package sign-off is populated by its authoring.

## 9. Ratification rules and requested review sequence

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Apply the [current T1 criteria](m1-acceptance-scope-decision-matrix.md#9-exact-t1-closure-criteria) and the current workflow above.

1. Review the approved BO boundaries and A/E's criterion-level evidence before issuing outcomes. Authority review is not equivalent to ratification.
2. Record each finding and its affected T1/M1/production gate. Mandatory M1 requirements cannot be silently waived, downgraded or recast as deferred merely because verification is difficult.
3. Conditional requirements require documented applicability decisions. D-D stays UNRESOLVED until authoritative inventory and explicit IA confirmation exist; clean migration success is not populated-upgrade compatibility.
4. Production prerequisites remain prerequisites, not completed M1 evidence. Deferred features remain unimplemented. Neither mocked identity validation nor small-fixture restore proves live identity integration or full disaster recovery.
5. Every unresolved blocker needs an authorized disposition with accountable role, rationale, dependency and evidence obligation. An APPROVED WITH CONDITIONS outcome does not itself satisfy an unmet mandatory acceptance criterion.
6. T1 closes only after required formal cross-authority ratification of the reconciled matrix, including recorded outcomes and applicable IA confirmation. This package grants no such ratification.
7. M1 closes only after its mandatory acceptance requirements are actually satisfied and documented. Tests/artifact evidence must remain traceable and defects visible. No untested result may be invented.
8. M2 remains unauthorized until M1 closure and explicit subsequent authorization. No implementation, new verification execution, infrastructure changes or remediation is authorized by circulation/review of this package.

**Final status: review package prepared; readiness remains READY WITH EXPLICIT OPEN ITEMS. Technical, Security and applicable Infrastructure approvals remain PENDING. T1 and M1 remain open. M2 remains unauthorized.**


## 10. Business Owner MySQL recovery decisions — 15 December 2026

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Actual operational evidence and explicit execution releases remain required.

Review reference: **EFS-M1-MYSQL-RECOVERY**. Source: [recovery authorization package](m1-mysql-acceptance-recovery-authorization.md), §§3/5–9, and [planning decision log](planning-decision-log.md), “Business Owner approval of MySQL acceptance recovery decisions D1–D6 — 15 December 2026”. Approver: **Business Owner**; personal identity/signature not supplied. This records actual supplied business decisions only, separately from institutional feedback and T1 ratification. The D4 outcome is the supplied business allocation-in-principle decision, not a completed allocation or an authority approval.

| Decision | Business Owner status / date | Approved scope (full terms in source) | Infrastructure confirmation | Technical review | Security review |
| --- | --- | --- | --- | --- | --- |
| D1 | APPROVED — 15 December 2026 | Preserve original container/volume and matching backup; do not restart/restore/modify originals. Pursue separate MySQL 8.4 target; original recovery needs a separate future decision. | PENDING | PENDING | PENDING |
| D2 | APPROVED — 15 December 2026 | Authoritative allowlist source/custodian and authenticity/integrity required; no reconstruction from assumptions/logs/guesses. No source means original recovery blocked. Separate target needs independently approved access controls; no custodian or replacement creation authorized. | PENDING | PENDING | PENDING |
| D3 | APPROVED — 15 December 2026 | Preserve original volume, backup, fixtures, logs and reports; no retained fixtures used as writable data. Verified preservation evidence before separately authorized potentially affecting operations; new synthetic fixtures on separate target. | PENDING | PENDING | PENDING |
| D4 | APPROVED IN PRINCIPLE — 15 December 2026 | Separate disposable MySQL 8.4 allocation in principle, with image digest/inventory, isolated storage, dedicated schema, separate migration/runtime accounts, synthetic fixtures and network isolation. Infrastructure establishment/verification pending; no target allocation, writability or provisioning claimed. | PENDING | PENDING | PENDING |
| D5 | APPROVED — 15 December 2026 | Distinct approvals for metadata inspection, connections/automatic healthchecks, initialization, migrations, integration writes and destructive tests. Separate-target test writes only in principle after verified allocation and operation approvals; no original writes or current execution permission. | PENDING | PENDING | PENDING |
| D6 | APPROVED — 15 December 2026 | BO: objectives/preservation/final decisions; Infrastructure: inventory/custody/isolation/authorized execution; Technical: schema/migration/SQL/test design; Security: authentication/TLS/credentials/privileges. Actual named reviewers and institutional approvals pending; AI not a substitute. | PENDING | PENDING | PENDING |

**Dependencies and disposition:** Authoritative allowlist source/custodian **UNRESOLVED**; separate disposable target allocation and verification **PENDING**; all operation-specific approvals, including connections and automatic healthchecks, **PENDING**, with execution **NOT RELEASED**. Original recovery needs a separate future decision. The existing responsibility model does not appoint named institutional reviewers or waive their reviews. Infrastructure must establish target identity/isolation/custody; Technical must review schema/migrations/current SQL and test design; Security must review authentication/TLS/credentials/privilege boundaries before applicable operations can be released.

The 22 baseline open items, individual authority outcomes, conditions, objection/resolution fields and cross-authority ratification statuses are preserved. These business scope decisions resolve no technical evidence gap and supply no passing test or authority sign-off. D-A–D-F remain unchanged. **TI-01 MySQL verification: NOT VERIFIED. T1: OPEN. M1: OPEN. M2: NOT AUTHORIZED.**

This update changes documentation only. No environment metadata inspection, container operation, database connection/healthcheck, SQL, migration, test, recovery, provisioning, allowlist reconstruction or Git operation was performed; no environment or retained evidence/data was changed. No execution permission is inferred.


## 11. Business Owner BO-M1-01–06 decisions — 15 December 2026

**Historical approval record.** Requests, roles, responses, dates and pending fields below preserve the original record. The authority and ratification fields are non-operative approval stages under the [17 December governance decision](planning-decision-log.md#governance-and-identity-reconciliation--17-december-2026). The underlying criteria and evidence requirements remain applicable. Preserve the recorded scope decisions and evidence gaps.

Source: [dated planning decision log](planning-decision-log.md), “Business Owner approval of BO-M1-01 through BO-M1-06 — 15 December 2026”, and [decision package disposition](m1-business-owner-decision-package.md). Approver role: Business Owner; individual name/signature **UNASSIGNED**. Each is **Business Owner APPROVED** for its stated business principle/scope, not an institutional review, exact design, operation release or evidence acceptance. The original O-01–O-22 questions and statuses in §7 and [feedback register](m1-authority-review-feedback-register.md) remain open.

| ID / linked finding or item | Approved Business Owner scope | Required human review and evidence still pending |
| --- | --- | --- |
| **BO-M1-01 — APPROVED** / F-01; O-11; TA-06 | Never serve integrity-failed bytes. Shared record quarantine applies to all active same-tenant references without altering another domain's financial decision; repeated outcome idempotent **after fresh authorization**; no foreign owner/tenant disclosure; durable traceable integrity events | TA/SA first/repeat/race/stale-owner/transaction/count/event design and current MySQL proof; IA target/driver/grant facts. No row count, SQL or event implementation approved |
| **BO-M1-02 — APPROVED** / F-03; O-07/O-19; SA-07 | `efs-u16-v1` is format, not authenticity; provenance plus complete parse precedes exactly one decode; uncertain/malformed/truncated/duplicate/unknown legacy stays uncertain. M1 requires verified producer safety; deployed consumer compatibility is a deployment prerequisite wherever consumers exist | TA/SA parser/failure/attribution review; IA and actual custodians inventory/provenance/limits/compatibility. No deployed result or identity-size contract approved |
| **BO-M1-03 — APPROVED** / F-10/IR-05; O-08 | Every successful, including empty, history read independently links requested tenant/type/stable ID/domain where needed to reader/action/event ID/time/request ID or fallback, within D-A bounds; filters/pagination/export remain deferred | TA/SA privacy-safe link, domain/reader/query design and proof; IA authorized inspection custody. No schema/SQL choice or accepted traceability result |
| **BO-M1-04 — APPROVED** / RV-01; O-08 | Useful bounded business history and authorized access-event discovery without silent displacement; option 3 **preferred for evaluation**, compare option 1, which must prove traceability/nonconcealment; define recursion and bounded-result meaning | TA/SA category/order/recursion/tenant/privacy design and tests; IA any migration/grant/inspection feasibility. Neither option is an approved implementation design |
| **BO-M1-05 — APPROVED** / RV-02/FR-01; O-07/O-08 | No actor silently truncated, ambiguous or merged; option 1 **preferred for evaluation** across JWT, internal callers, jobs and audit writer. No arbitrary 255-character `sub` limit | TA/SA/IAM actor repertoire/Unicode/identity design; IA database/log limits and consumer evidence. If option 1 cannot admit legitimate identities, evaluate option 2; option 3 needs justified reversible mapping |
| **BO-M1-06 — APPROVED** / F-09; O-13/M1-19; O-05 separate | M1-19 is normal-profile startup on authorized/verified separate MySQL target, public health, unauthenticated protected denial, no Hibernate DDL, no broker/external ERP startup or health requirement. Positive HTTP-to-MySQL business route **excluded** from M1-19 | TA/SA/IA method ratification and actual smoke evidence; G/X startup/probe/connection releases. O-05/TA-07 additional positive-path question remains a separate scope decision |

**Shared boundary:** TA/SA/IA/IAM outcomes **PENDING** where applicable; actual reviewer/custodian names **UNASSIGNED**. Implementation authorization **NONE**; target **NOT ALLOCATED OR VERIFIED**; operation-specific releases **PENDING**; original allowlist custody **UNRESOLVED**. All 22 open items, 33 authority requests and 21 acceptance-criteria entries remain for technical/verification disposition. D-A–D-F and recovery D1–D6 statuses remain unchanged. **TI-01 NOT VERIFIED; T1 OPEN; M1 OPEN; M2 NOT AUTHORIZED.** Documentation only; no test, database, container, infrastructure, credential, retained-evidence or Git operation occurred.
