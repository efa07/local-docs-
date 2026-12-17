# Technical Requirements

## Approved initialization baseline

The initialization baseline was Java 21, Spring Boot 3.3.5, Maven wrapper 3.9.6, dedicated MySQL database `employee_finance_service`, environment-provided credentials, Hibernate `ddl-auto: none`, and port 9195. It exposed only minimal public health and carried inactive RabbitMQ settings. These are historical initialization facts. The [implementation plan](implementation-plan.md) records subsequent security, migration and shared-control slices.

## Standalone identity and security boundary

EFS develops and tests as a standalone service through M5. M1 defines a stable, provider-neutral boundary where an authorized identity adapter supplies a verified context to application and domain services. Any concrete provider, token format, claim mapping or fixture mechanism stays behind that boundary. Services use the verified context and a tenant-scoped authorization contract for access to the specific action and resource. All three paths use this same application boundary. Domain logic and financial controls remain independent of how an adapter establishes trust.

The context carries the verified tenant, authenticated actor and exact issuer/subject where applicable, tenant-scoped authorization inputs, and request/correlation identifiers. Correlation is for traceability and grants no permission. Application authorization checks perform action, permission, tenant and resource checks against trusted inputs. Client-supplied tenants, actors, roles, permissions and arbitrary headers are untrusted. A requested tenant or target is usable only after authorization validates it against trusted membership and ownership. Missing, malformed, contradictory or untrusted identity or tenant information fails closed before protected effects.

### A. Controlled development and test placeholder

- Select the placeholder explicitly within an isolated non-production profile or equivalent deployment boundary. Limit identity creation to the fixture harness or other approved isolated adapter trust boundary. Use deterministic, explicitly defined synthetic actors, tenants and scoped roles. A raw HTTP header or client-supplied actor or role is insufficient for authentication.
- Use deployment and composition checks that reject production startup or deployment when the placeholder is selected, including simultaneous adapter selection. Default protected operations to denial if no trusted adapter is available. Test fixture access and identities stay confined to approved non-production environments. The real adapter must reject fixture identity or tokens and must not reinterpret fixture history as production attribution.
- Run the same domain authorization and financial controls under the placeholder. Include missing or malformed identity, unauthorized roles and permissions, invalid or mismatched tenant, cross-tenant access, self-approval and fixture escape rejection. Require auditable attribution for every protected operation. There is no unrestricted privilege mode or generic SYSTEM actor.
- The placeholder and its production fence remain design requirements. A separately authorized M1 implementation plan must specify composition, fixture lifecycle, isolation and failure evidence.

### B. M1 local JWT validation

D-B and M1-07 require independent validation of the signature, issuer, audience, expiration and other applicable timestamps, and required actor and tenant claims. Validate the subject, active tenant and scoped role claims before deriving the shared application identity. Reject missing, malformed, expired or untrusted input and deny by default.

Exercise the actual local JWT decoder and security path with controlled test keys and signed fixtures, including negative cases for each required check. Confine keys and synthetic trust configuration to the verification environment. When local JWT validation is under test, the placeholder cannot supply the caller context in its place. Local fixtures establish local validation evidence only. Applicable assembled local signed-request and MySQL evidence remains separately tracked.

### C. M6 real ERP identity

Verify the deployed issuer and signing-key lifecycle, audience under D-B and the final integration contract, tenant membership and active-tenant authorization, tenant-scoped roles and permissions, token expiration, revocation, key rotation and changes to membership or roles. Verify authenticated gateway forwarding, rejection of forged forwarding or untrusted claims, and service-to-service trust with an explicitly attributed actor where the operation requires one. Require actual positive and negative integration evidence against the deployed chain, including fail-closed behavior for stale or unavailable required trust. Preserve exact issuer and subject, including the approved provisional 255-Unicode-scalar subject ceiling, and preserve historical identity semantics across issuer continuity decisions. Unknown historical provenance stays unknown. No delegation or client-supplied maker attribution is allowed in M1. The [BO-M1-05 technical resolution](m1-technical-decision-resolution.md) and [candidate dossier](m1-bo-05-candidate-tenant-enrollment-provider-dossier.md) retain the production design conditions and missing evidence.

### M1 attribution and M6 provider assurance

M1 must prove exact issuer/subject preservation where used, tenant and maker-checker enforcement, auditable original-maker attribution and fail-closed correction and publication when provenance is unavailable. Use on-engine persistence and applicable assembled application evidence along with the local JWT path and isolated synthetic fixtures. A future enabled correction path must obtain its maker from an authoritative owning-domain record. The test identity path supplies no production maker or enrollment evidence.

M6, after M5, supplies actual ERP adapter compatibility, live tenant-to-issuer enrollment, membership/scoped-role issuance and withdrawal, provider subject continuity, key lifecycle and gateway forwarding. Provider-specific production trust, enrollment custody and status mechanisms do not gate standalone development or M5 functional completion. See the [81-case milestone index](m1-bo-05-verification-milestone-classification.md). M5 completion grants no production release.

## Financial and persistence controls

- Enforce tenant isolation, role- and permission-based authorization, maker-checker and prohibition of self-approval at the application and resource boundaries. Prohibit unauthorized write-offs.
- Preserve original financial records. Corrections and reversals are linked and auditable. Decisions retain actor, source, timestamp, reason, policy version and relevant historical inputs.
- Record payment authorization separately from confirmed payment. A confirmed payment requires confirmation evidence. Repeated, racing and retried actions must not create duplicate financial effects.
- Block calculation if a required policy, rate or formula is unavailable. Exact calculation and eligibility rules come from approved requirements.
- Require reviewed migrations, separate migration and runtime privileges, and actual supported-MySQL acceptance for financial transaction, locking and integrity behavior. Preserve the original acceptance environment and use the separately authorized evidence process.
- Before any messaging integration, establish the owning service, event contract, broker security, topology, delivery and failure handling.
