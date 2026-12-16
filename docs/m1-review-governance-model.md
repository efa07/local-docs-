# EFS M1 adopted AI-assisted review governance model

**Adopted by Business Owner instruction — 14 December 2026.** Individual owner name not provided. This records the governance arrangement, not approval of implementation, evidence sufficiency or milestone closure.

## 1. Roles and accountability

### Business Owner — human decision-maker

The project owner is responsible for business scope and requirements, business decisions D-A through D-F, acceptance of documented business risks, final milestone authorization, and formal approval or rejection of review recommendations. The Business Owner remains the **only current human decision-maker** in this project governance arrangement. No other institutional authority, reviewer identity or delegated mandate is established by this adoption.

### ChatGPT — independent advisory reviewer

ChatGPT assesses enterprise architecture, security and tenant isolation, financial integrity and controls, acceptance criteria and evidence sufficiency. It identifies design weaknesses and missing verification, and challenges previous recommendations rather than automatically defending them.

For each reviewed requirement it issues one explicit advisory recommendation: **ACCEPT**, **ACCEPT WITH CONDITIONS**, or **REJECT**, with rationale, conditions, unresolved risks and evidence references. No recommendation is issued merely by recording this model.

ChatGPT must disclose when a conclusion depends on its own previous design recommendation. It must identify that dependency and challenge the design against actual evidence and alternatives. “Independent” describes its advisory challenge role, not organizational independence, independent human institutional authority, or certification. It must disclose missing access to source, evidence or specialist expertise rather than infer successful verification.

### Codex — implementation and evidence verifier

Codex inspects actual source/configuration, executes only authorized tests and database verification, checks MySQL behavior and migration/runtime privileges, collects reproducible evidence, and reports actual results, technical findings and limitations. It must distinguish source inspection, executed verification, historical reports and missing evidence.

Codex never invents successful tests or approvals. It must not approve its own implementation, issue a fabricated independent authority sign-off, or convert its evidence report into a formal project acceptance decision. ChatGPT's advisory recommendation is not permission for Codex to implement or execute additional work without the applicable owner authorization.

## 2. Requirement-by-requirement workflow

For each mandatory M1 acceptance requirement:

1. Codex inspects the implementation and executes authorized verification. If execution is not authorized or available, it records the gap.
2. Codex reports findings with reproducible evidence references, exact tested artifact/environment/method, expected and actual outcomes, failure cases, limitations and defects.
3. ChatGPT independently evaluates the findings and challenges evidence sufficiency, including any reliance on its own prior design recommendation.
4. ChatGPT records ACCEPT, ACCEPT WITH CONDITIONS or REJECT as an **advisory** recommendation, with rationale and conditions.
5. The Business Owner reviews that recommendation and makes the formal project approval/rejection decision. Business risk acceptance must be explicit and documented; it does not make missing tests pass.
6. Record the decision, rationale, conditions, evidence and provenance separately from Codex's report and ChatGPT's advice.

Use the same workflow with relevant security and infrastructure specialist review criteria for sensitive items. Technical, Security and Infrastructure labels in the existing package remain specialist review categories and historical sign-off placeholders; ChatGPT and Codex do not become those institutional authorities. Any required independent human review must be identified and obtained separately.

## 3. Required record separation

| Record | Issuer / meaning | Required contents |
| --- | --- | --- |
| Verification report | Codex; observations only | Requirement/open-item IDs, source/artifact/environment, method/run, actual result, evidence location, limits and unresolved findings |
| Advisory recommendation | ChatGPT; not formal approval | ACCEPT / ACCEPT WITH CONDITIONS / REJECT; evidence challenged, self-design dependency disclosure, rationale, conditions and remaining risks |
| Formal project decision | Business Owner; human approval/rejection | Actual decision/reference/date, evidence and advisory references, rationale, accepted business risks, conditions and milestone/gate impact |
| External human authority confirmation | Only an actually authorized independent human authority, where required | Identity/mandate, scope, actual outcome/date/reference and evidence; never inferred from AI output or owner role |

An unpopulated record stays PENDING. Missing feedback is not acceptance. Advisory vocabulary must not be silently mapped into APPROVED/APPROVED WITH CONDITIONS/REJECTED authority fields. Formal decision fields use the existing register vocabulary with actual human provenance. Each recommendation/decision must identify scope; approval of governance or D-A–F is not package-wide technical acceptance.

## 4. Governance limitations and safeguards

- AI-assisted review is not equivalent to independent human institutional authority.
- ChatGPT and Codex cannot provide legal, regulatory or organizational certification.
- No Technical Authority, Security Authority or Infrastructure Authority approval may be fabricated.
- Business Owner approval must remain distinguishable from AI recommendations and verification findings.
- Where independent human review is required by organizational policy, regulation, contract or production risk, it remains mandatory. Whether such requirements apply must be evidenced, not assumed absent; this model supplies no legal determination or blanket exemption.
- Material unresolved security or financial-control risks cannot be accepted merely because AI reviewers recommend proceeding. Keep risks and closure restrictions visible; obtain the relevant evidence, remediation and any required human review before accepting the affected requirement.
- Do not waive mandatory tests by documentation, treat design as implementation, or convert deferrals into completed capabilities. Approval does not establish an unperformed test result.

## 5. Existing decisions, pending records and transition

Business Owner D-A through D-F approvals dated 14 December 2026 are preserved exactly in scope and status. Their Technical/Security/Infrastructure and overall ratification fields remain as recorded; this governance adoption does **not** turn pending authority approvals into approvals or invent human authorities.

For current work, use the three-party workflow above, retaining technical/security/infrastructure criteria. Preserve the original pending sign-off registers as historical/current open records. Record AI advice and Business Owner decisions in distinct fields. A future authorized decision must explicitly reconcile any applicable outstanding authority/ratification requirement against the adopted workflow and identify independent human review obligations. No implicit substitution of an AI recommendation for a required authority approval or D-D infrastructure inventory confirmation is allowed.

Existing conclusions, including AI-authored assessments, are advisory/source records, not retrospective institutional certification. D-D deployment applicability, D-E runtime privilege determination, mandatory capacity measurements and other technical/security gaps remain unresolved where currently recorded. The governance change alone resolves none of them.

## 6. Milestone and execution boundaries

**T1 remains open. M1 remains open. M2 remains unauthorized.** Neither adoption nor a future favorable advisory recommendation closes a milestone automatically. Actual mandatory acceptance evidence and an explicit formal Business Owner milestone decision remain required, together with independent human review wherever applicable.

This adoption authorizes documentation only. It does not authorize code/tests/migrations/configuration/grants/infrastructure/database changes, new test execution, privilege changes or M2. Existing planning/approval gates and evidence-integrity controls continue to apply.

## 7. Source records

Adoption authority: explicit Business Owner instruction in the current conversation, dated 14 December 2026. Related records: [decision log](planning-decision-log.md), [acceptance matrix](m1-acceptance-scope-decision-matrix.md), [review package](m1-authority-review-package.md), [feedback register](m1-authority-review-feedback-register.md), [readiness assessment](m1-t1-ratification-readiness-assessment.md), and [project instructions](../AGENTS.md). No reviewer names, signatures, test outcomes or additional approvals are supplied by this model.
