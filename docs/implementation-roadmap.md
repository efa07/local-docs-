# Implementation Roadmap

## Current direction and status

The Business Owner directs EFS to complete standalone functional development first (M1–M5) and integrate ERP authentication and Keycloak afterward (M6). The [planning decision log](planning-decision-log.md#business-owner-direction--standalone-efs-before-erp-authentication--16-december-2026) records the decision. The [technical requirements](technical-requirements.md#standalone-identity-and-security-boundary) define the identity boundary for both phases.

Initialization is complete as historically recorded. The [BRS](business-requirements.md) and [planning log](planning-decision-log.md) retain the approved product and M0 foundation decisions. Detailed domain requirements, policies and implementation plans still need their applicable approvals. Each milestone requires its own authorized scope and evidence. **T1 OPEN. M1 OPEN / BLOCKED. TI-01 MySQL verification NOT VERIFIED. M2 NOT AUTHORIZED.** M3–M6 are planned and execution is unauthorized.

## Product boundary

The seven domains remain payroll management and processing, employee advances, per diem management, travel management, expense claims, expense reimbursements and employee allowances. EFS owns employee-finance cases, entitlement records, decisions, obligations, recovery records and transaction history. HRMS will be authoritative for employee master and employment data. Cash & Banking owns actual payment execution, General Ledger owns formal posting and balances, Budget Management owns official commitments and the budget ledger, and Finance Administration owns shared fiscal configuration and chart of accounts. The [BRS](business-requirements.md#12-ownership-and-deferred-integration-boundaries) retains those boundaries and deferred integrations.

## M1 — Secure Standalone Foundation

- **Scope and deliverables.** Tenant isolation, stable trusted actor and permission context, controlled non-production placeholder, actor attribution, audit history and evidence controls, policy versioning and publication, idempotency and concurrency protection, linked corrections and reversals, and database migrations and acceptance.
- **Dependencies and blockers.** The [M1 scope matrix](m1-acceptance-scope-decision-matrix.md) and [closure assessment](m1-final-closure-assessment.md) retain the existing controls and evidence gaps. These include exact actor persistence and provenance, authoritative original-action maker evidence, quarantine and access-audit behavior, a finite terminal-inspection decision, transaction and tenant isolation evidence, and an authorized separate MySQL target. The placeholder has a proposed boundary and still needs a scoped design and implementation release.
- **Acceptance and evidence.** Satisfy every applicable standalone M1 criterion and record its disposition and current evidence. Include current-source regression and negative authorization results, exact attribution and maker-checker through the adapter, production selection rejection, and authorized MySQL migration, privilege, concurrency, rollback, recovery and capacity evidence. The approved M1-19 smoke scope and conditional populated-upgrade criterion still apply.
- **Deferred work and production implications.** Actual ERP issuer, tenant membership and gateway verification are M6 work and remain protected-production prerequisites. M1 acceptance would establish the standalone foundation within its assessed environment. M2 still requires separate authorization.

## M2 — Claims and Reimbursements

- **Scope and deliverables.** Expense claims and expense reimbursements, including evidence, approval, payment authorization, confirmation, reconciliation and linked correction or reversal paths.
- **Dependencies and blockers.** Accepted M1 foundation, separate M2 authorization, and approved claim, reimbursement, payment-confirmation and role requirements. Resolve applicable eligibility, settlement and exception rules before implementing them.
- **Acceptance and evidence.** Use approved worked examples and workflows, including invalid approvals, missing or mismatched confirmation evidence, concurrent or repeated settlement, and cross-tenant denial. Record test results, audit history, reconciliation and applicable MySQL evidence. Distinguish authorization from confirmed payment.
- **Deferred work and production implications.** Actual bank/cash execution and external payment integration remain deferred. Domain acceptance demonstrates standalone workflows. Protected production admission depends on M6 and all applicable release gates.

## M3 — Travel, Per Diem, and Advances

- **Scope and deliverables.** Travel, per diem and employee advances, with configurable policy, approvals, settlement and recovery records where applicable.
- **Dependencies and blockers.** Accepted preceding controls, approved domain specifications and applicable cross-domain contracts. Rates, eligibility, limits, repayment and recovery terms require approved inputs.
- **Acceptance and evidence.** Demonstrate policy version selection, effective dates, blocked calculation with missing configuration, approved monetary examples, review and approval, reconciliation, duplicate/concurrent requests and recovery or reversal behavior. Retain source inputs, decisions and applicable MySQL evidence.
- **Deferred work and production implications.** External employee, budget, payment and ledger integration remain deferred. Standalone workflow evidence leaves protected production admission pending.

## M4 — Payroll and Allowances

- **Scope and deliverables.** Payroll management and processing, employee allowances and related recovery workflows, including controlled calculations, approval, payment evidence and reconciliation.
- **Dependencies and blockers.** Accepted earlier controls and approved payroll, employment, allowance, period, deduction and statutory requirements. Tax rates, formulas, salary policies and statutory rules require authoritative inputs.
- **Acceptance and evidence.** Reconcile approved worked payroll and allowance examples and verify missing-configuration denial, segregation of duties, concurrent or duplicate processing, protected history, and linked correction and reversal. Retain calculation inputs, policy versions, approvals, confirmations and applicable MySQL evidence.
- **Deferred work and production implications.** External HRMS, shared fiscal configuration, journal posting and cash execution remain deferred. Standalone results do not establish readiness for live payroll or production actor admission.

## M5 — Standalone Functional Completion and Release Readiness

- **Scope and deliverables.** Complete all seven domains and their interactions within EFS. Deliver an end-to-end evidence package, security and financial-control review, operating and recovery documentation, and a standalone release-readiness assessment with explicit open conditions.
- **Dependencies and blockers.** Accepted applicable M1–M4 scope, approved unresolved domain policies, and available authorized database, security and operational evidence. Any remaining gap stays recorded in its own acceptance category.
- **Acceptance and evidence.** Trace all seven domains to accepted requirements, worked examples and end-to-end results. Assess actual database acceptance, security, operational procedures, recovery, reconciliation and known residual risks. Distinguish evidence from pending or deferred work.
- **Deferred work and production implications.** Completion is assessed in the standalone boundary. M6 real identity integration and any remaining production acceptance, evidence and explicit Business Owner release decision are required for protected production access.

## M6 — ERP Identity Integration

- **Scope and deliverables.** Connect the real ERP authentication/Keycloak adapter to the established context boundary. Deliver the verified provider/tenant/client contract, issuer/key and audience validation, membership and active-tenant authorization, scoped role and permission mapping, gateway forwarding and service-to-service trust, continuity handling, and operating procedures.
- **Dependencies and blockers.** M5 functional completion and separately authorized integration. The [BO-M1-05 prerequisite plan](m1-bo-05-prerequisite-architecture-evidence-plan.md) and [candidate dossier](m1-bo-05-candidate-tenant-enrollment-provider-dossier.md) retain missing tenant enrollment, provider configuration and compatibility, custody, status/withdrawal, subject-continuity and freshness evidence.
- **Acceptance and evidence.** Verify actual trusted issuer/signing keys, audience per contract and D-B, tenant/role and gateway boundaries, issuer-plus-subject preservation and historical readback, expiration, revocation, key rotation and membership/role changes. Run independently reviewed positive and negative integration tests against the real trusted chain, including removed membership, wrong tenant, and an unavailable or stale trust source. Verify that deployment rejects the placeholder.
- **Deferred work and production implications.** Other ERP integrations remain separately scoped. M6 evidence is a prerequisite for production release. Final release also requires applicable operational, database, security and financial-control acceptance and explicit Business Owner authorization.

## BO-M1-05 verification across milestones

Use the [81-case milestone index](m1-bo-05-verification-milestone-classification.md) against the unchanged reviewed BO-M1-05 plan. M1 retains standalone identity, local JWT, tenant isolation, exact attribution, original-maker safeguards, maker-checker, audited transactions and applicable MySQL/assembled acceptance. M6 supplies the real enrollment, lifecycle and provider/gateway assurance after M5. Conditional cases require authoritative applicability evidence. The production admission stop and the requirement for a separate release remain in force. The [pending BO-M1-04 decision](m1-technical-decision-resolution.md#business-owner-decision--finite-audit-inspection) is separate from M1 bounded application-history acceptance. Proposed M1 work packages are in the [implementation plan](implementation-plan.md#proposed-m1-implementation-and-verification-packages).

## Acceptance states to record separately

| State | Evidence required |
| --- | --- |
| Functional implementation complete | Approved scope traceable to delivered behavior and known limitations. |
| Tests passed | Executed results for the specified revision, scope and environment. |
| Database acceptance complete | Authorized current supported-MySQL results for applicable migration, data integrity, concurrency, privilege and recovery cases. |
| Security acceptance complete | Reviewed positive and negative evidence for the applicable trust boundary, authorization and financial controls. |
| Operational readiness | Documented ownership and recovery, monitoring, deployment and incident procedures with applicable verification evidence. |
| Production identity integration complete | M6 evidence from the real provider, tenant and gateway trust chain. |
| Production release readiness | Applicable evidence complete and residual conditions explicitly assessed. |
| Production release authorized | Separate Business Owner release decision after review of readiness evidence. |
