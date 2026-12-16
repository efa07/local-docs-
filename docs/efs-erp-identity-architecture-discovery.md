# ERP Identity Architecture Discovery — EFS BO-M1-05 Gate 1

## 1. Executive summary

The implementation is **hybrid**: Keycloak 25 is the authentication provider and token issuer, while Spring Boot services are OAuth2 resource servers that validate Keycloak JWTs and make authorization decisions from JWT claims plus local `Resource`/role policy data. The ERP application itself does not create access or refresh JWTs in Java code.

Verified static findings:

- Password login, token refresh, and logout are delegated to Keycloak through `/realms/saas-erp/protocol/openid-connect/*` endpoints.
- The login request contains only `username` and `password`; no tenant ID or organization selection is accepted at login.
- Keycloak issues RS256 JWT access tokens and refresh tokens. The realm default is RS256; access-token lifetime is 1800 seconds in the realm import.
- Keycloak user records contain an ERP `tenantId` attribute and `employeeId` attribute. The access-token mappers include both attributes as custom claims.
- `sub` is the Keycloak user UUID. It is stable while the Keycloak user representation is retained, but deletion and recreation can produce a new subject.
- Tenant membership is represented as a single `tenantId` attribute on a Keycloak user, plus the ERP tenant/employee records. There is no dedicated ERP user-membership relationship table.
- Roles are tenant-qualified realm roles in Keycloak, such as `<abbreviation>_<roleName>`. The same Keycloak user has only one `tenantId` attribute and therefore no source-defined multi-tenant membership model.
- The API gateway is a route proxy only in this source. It has no Spring Security resource-server dependency or JWT filter and does not validate or transform tokens.
- Downstream Spring services independently validate JWT signatures and expiration through issuer/JWKS configuration.
- Logout calls Keycloak's refresh-token logout endpoint. It does not blacklist access tokens. Existing access JWTs remain cryptographically valid until expiration unless Keycloak/runtime introspection or an additional downstream check is introduced.
- Disabling/deleting users, removing roles, and tenant deletion are not represented in access-token validation state. The source does not implement a local revocation or blacklist table or checked token/session cache.

Overall, the architecture is **partially suitable** as an identity source, but it is not yet sufficient for EFS without runtime confirmation of issuer/audience behavior and explicit EFS membership, role-freshness, and isolation controls.

## 2. Actual authentication architecture

**Static source finding**

Keycloak is the external identity provider and actual token issuer. Spring `auth-service` acts as a backend-for-frontend adapter:

1. `AuthController.login()` receives `/api/auth/login` or `/auth/login`.
2. `AuthService.login()` posts `grant_type=password`, username, password, client ID, and client secret to Keycloak's OpenID Connect token endpoint.
3. Keycloak verifies credentials and issues `AccessTokenResponse`.
4. `AuthController` returns that response unchanged.

Relevant source:

- [AuthController.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/controller/AuthController.java:21-54)
- [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:23-75), [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:102-156)
- [KeycloakProperties.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/KeycloakProperties.java:6-35)
- [KeycloakConfig.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/KeycloakConfig.java:15-75)

The supported mechanisms visible in source are:

- Password grant for login.
- Refresh-token grant.
- Refresh-token logout.
- Keycloak admin client with `client_credentials` for user/role administration.
- Fayda OIDC verification as a separate authenticated-user verification flow, not as login/token issuance.

The Fayda flow starts at [FaydaController.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/controller/FaydaController.java:18-42), uses an external Fayda authorization server, and updates an existing Keycloak user representation. It does not issue ERP login tokens itself.

There are no in-source custom JWT creation utilities. The only JWT handling is as an OAuth2 resource server or by forwarding the token received from Keycloak.

Endpoints:

| Endpoint | Behavior | Source |
|---|---|---|
| `POST /api/auth/login` and `/auth/login` | Password grant to Keycloak | [AuthController.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/controller/AuthController.java:27-36), [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:25-46) |
| `POST /api/auth/refresh-token` and `/auth/refresh-token` | Refresh grant to Keycloak | [AuthController.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/controller/AuthController.java:38-44), [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:48-75) |
| `POST /api/auth/logout` and `/auth/logout` | Keycloak refresh-token logout | [AuthController.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/controller/AuthController.java:46-52), [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:101-156) |
| Fayda authorize/callback/status | External identity verification for an authenticated ERP user | [FaydaController.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/controller/FaydaController.java:18-42) |
| Introspection endpoint | **Not found** in application source | — |
| Access-token blacklist/revoke endpoint | **Not found** | — |

The public login/refresh/logout routes are permitted in Spring Security; all other auth routes require a JWT unless individually exempted. See [SecurityConfig.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/SecurityConfig.java:25-50).

## 3. Authentication and JWT issuance sequence

```mermaid
sequenceDiagram
    participant C as Client
    participant G as API Gateway
    participant A as Auth Service
    participant K as Keycloak
    participant O as Organization Service
    participant E as Employee Service
    participant D as Downstream Service

    C->>G: POST /api/auth/login (username, password)
    G->>A: Route unchanged
    A->>K: password grant + client credentials
    K-->>A: access token + refresh token
    A-->>C: AccessTokenResponse
    C->>G: request with Bearer access token
    G->>D: route + forward request/headers
    D->>K: fetch JWKS / validate issuer and signature
    D-->>C: authorization result

    Note over C,K: Login has no tenant ID; tenantId is mapped from the Keycloak user attribute.
    Note over A,O,E: Tenancy/user attributes are resolved by ERP admin APIs, events, and Feign calls.
```

**Login form fields:** `grant_type=password`, `username`, `password`, `client_id`, `client_secret`. The tenant is not submitted. Source: [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:128-145).

**Refresh:** `grant_type=refresh_token`, `refresh_token`, `client_id`, `client_secret`. Source: [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:132-156).

**Organization resolution:** Keycloak resolves custom claims from server-side user attributes during token issuance. The client cannot set `tenantId` in the login request. However, token issuance also depends on the realm/client mapper configuration.

## 4. JWT claim inventory

The claim inventory below distinguishes source-proven custom mappings from standard Keycloak/JWT claims that are represented in the realm or common verifier configuration. Runtime token inspection was not performed.

| Claim | Value source | Issued by | Mandatory/runtime status | Client controllable? | Server-derived? | Access/ID/refresh |
|---|---|---|---|---|---|---|
| `iss` | Keycloak realm issuer URL | Keycloak | Required by the realm issuer configuration; exact host is deployment/env dependent | No login field; realm hostname controls it | Yes | Access/ID; refresh opaque in this application |
| `sub` | Keycloak internal user UUID | Keycloak | Standard OIDC user subject | No | Yes | Access/ID |
| `aud` | Realm/client configuration | Keycloak | No explicit ERP EFS audience mapper/policy found | Not established | Keycloak may derive normal client audiences | Access/ID, runtime/realm dependent |
| `iat` | Keycloak token issuance time | Keycloak | Standard JWT claim | No | Yes | Access/ID |
| `exp` | Keycloak + access-token lifespan | Keycloak | 1800 seconds in realm import | No | Yes | Access/ID |
| `nbf` | Keycloak standard behavior | Keycloak | NOT FOUND explicitly in realm/source | No | Yes | Runtime/realm dependent |
| `jti` | Keycloak standard behavior | Keycloak | NOT FOUND explicitly in source/realm import | No | Yes | Runtime/realm dependent |
| `tenantId` | Keycloak user attribute `tenantId` | `oidc-usermodel-attribute-mapper` | Mapper exists; runtime absence possible for malformed/missing user attributes | Login payload cannot set it | Yes; but attribute mutation is controlled by admin APIs | Access and ID; not included in refresh as a JWT claim inventory by source |
| `employeeId` | Keycloak user attribute `employeeId` | `oidc-usermodel-attribute-mapper` | Mapper exists; admin claims view/edit restrictions | Login payload cannot set it | Yes | Access and ID |
| `username` | Keycloak user attribute/username mapper | Custom client mapper plus standard mappers | Runtime profile dependent | Login payload supplies input credential but not token claim | Yes | Access/ID |
| `realm_access.roles` | Assigned Keycloak realm roles | Keycloak default realm role scope | Keycloak standard token behavior; source converter consumes it | No direct login claim | Yes | Access/ID/runtime dependent |
| `resource_access` | Assigned client roles | Keycloak | Consumed if present | No direct login claim | Yes | Access/ID/runtime dependent |
| `preferred_username` | Keycloak profile | Standard Keycloak/OIDC | Used by `RoleConverter` fallback and `SecurityUtil` | No direct login claim | Yes | Access/ID/runtime dependent |
| `name` / `given_name` / `family_name` | Keycloak profile | Standard Keycloak | Used by some utilities | No direct login claim | Yes | Access/ID/runtime dependent |
| `client_id` | Keycloak session note | Client session mapper | Configured in realm | No | Yes | Access/ID |
| `clientHost`, `clientAddress` | Keycloak session notes | Client session mappers | Configured; source utility does not use them for authorization | No | Yes | Access/ID |

Evidence:

- Realm and RS256 settings, token lifetimes, refresh settings: [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:1-28)
- `saas-client`, custom claims, `tenantId`, `employeeId`, `username`, session mappers: [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:728-828), [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:830-890)
- Declarative user profile permits tenant and employee attributes: [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:1686-1691)
- Spring JWT role extraction: [RoleConverter.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/RoleConverter.java:20-62)
- Tenant claim extraction: [TenantFilter.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/TenantFilter.java:20-43)
- Spring issuer/JWKS configuration: [application.yml](/home/server/dpi-saas-backend-main/config-repo/application.yml:8-15)

Issuer and audience must not be treated as EFS-compatible merely because the classes exist:

- A stable issuer URL is configured with `KEYCLOAK_ISSUER_URI` and fallback.
- A JWKS URI is configured separately for internal retrieval.
- There is no repository finding that `aud` is pinned to `saas-client`, EFS, or another specific EFS audience.
- No repository source mints or verifies a tenant-specific EFS audience.

## 5. Actor identity and subject continuity

**Verified static behavior**

- `sub` is delegated to Keycloak and is therefore the Keycloak user UUID.
- Employee mappings set `tenantId`, `employeeId`, username, email, names, and initial credentials in a `UserRepresentation`.
- [UserMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/UserMapper.java:20-43), [UserMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/UserMapper.java:98-118)
- Employee user creation uses the employee ID as username and an employee UUID as `employeeId`.
- [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:48-72)
- The source-level profile prohibits username editing (`editUsernameAllowed=false`) and does not change the username during normal employee updates. Source: [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:30-44), [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:206-231)
- Email can change in place and the existing Keycloak user representation remains the same subject.
- [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:240-259)
- Deleting a Keycloak user deletes that user representation. Recreating the same username or email is not shown to preserve an existing subject; it creates a new Keycloak UUID.
- [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:397-409)
- A dedicated account-merging or identity-migration API is **not found**.

**Continuity limitations**

- The user is realm-global. Tenant is only a custom attribute, not a separate membership record.
- The employee `employeeId` attribute is the employee UUID for the user's tenant.
- The source prevents duplicate usernames/emails at some create/update paths, but search behavior and cross-tenant consistency are not proven tenant-scoped.
- There is no demonstrated “same human across organizations” identifier. A user may have an employee record in another tenant, but no account-linking or merge flow establishes one person across those records.
- Duplicate user records for the same human across tenants are possible only if future/runtime behavior permits it; no source merge policy establishes that they are prohibited or linked.

## 6. Tenant/organization membership flow

**Authoritative sources**

- Organization tenant entity: `tenants` table, UUID `tenant_id`, status `ACTIVE/SUSPENDED/TRIAL`, and `owner_id`.
- [Tenant.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/model/Tenant.java:14-48)
- Employee membership context: `employees` table, UUID `tenantId`, employee ID, email, and employee status.
- [Base.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/model/Base.java:14-30), [Employee.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/model/Employee.java:14-74)
- Keycloak user `tenantId` attribute is the token-visible membership/binding claim.
- ERP role `tenantId` attributes also tie realm roles to organizations.
- [UserMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/UserMapper.java:20-43)
- [RoleMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/RoleMapper.java:20-28)

There is no dedicated membership table or membership status field. `EmployeeStatus` is `ACTIVE/INACTIVE`, but no source login or resource-server path checks it. Tenant status exists but the source does not validate it during login or resource request.

**Login and selection**

- Login accepts no organization/tenant field.
- The server is expected to issue the `tenantId` that is already stored on the Keycloak user.
- After login, tenants are selected by embedding `tenantId` in the tenant-specific URL/path.
- Downstream utilities compare the JWT `tenantId` claim to that path parameter. Example: [PermissionUtil.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/utility/PermissionUtil.java:92-103).
- The organization service includes an owner exception for tenant self-create: if the JWT lacks `tenantId`, `ownerId` can authorize the tenant. This exception is server-side, not client-submitted. [PermissionUtil.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/utility/PermissionUtil.java:75-95)

The API gateway does not verify tenant membership and does not create or rewrite tenant claims/headers.

Arbitrary tenant IDs are **not accepted by login**, but a client can submit tenant IDs in URL/path payloads. Their acceptance depends on downstream `isTenantUser`/permission checks, not on gateway validation.

## 7. Role and permission model

### Roles

Roles are Keycloak realm roles. Tenant-specific names are generated as `<tenant-abbreviation>_<role-name>`, and each role has a `tenantId` attribute.

- Role creation/mapping: [RoleMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/RoleMapper.java:20-28)
- Default/admin role creation: [RoleService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/RoleService.java:56-81)
- Role assignment/removal: [RoleService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/RoleService.java:128-162)
- Role deletion: [RoleService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/RoleService.java:171-199)

The role model is **tenant-qualified**, although Keycloak realm roles are stored in one realm. A user can potentially have roles with different tenant attributes only if those assignments exist and all remain in the one realm; there is no dedicated per-user tenant-membership entity.

### Permissions

Permissions are ERP `Resource` records. A resource is tenant scoped and has a set of required role names.

- Resource permission checks: [PermissionUtil.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/utility/PermissionUtil.java:25-61)
- Tenant/user and self checks: [PermissionUtil.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/utility/PermissionUtil.java:92-103)
- The resource role model is replicated through event creation across services.

Clients cannot submit roles or permissions directly to login. Role and permission changes are server/admin operations. However, the JWT role claim is a snapshot at issuance/refreshed token time.

**Role freshness**

- Assigning/removing a realm role changes Keycloak state.
- An already-issued access token may continue to contain old realm roles until it expires or is refreshed.
- There is no source check that reconstructs current role assignments before authorization.
- Existing refresh tokens may obtain updated roles on refresh, but that behavior is Keycloak-dependent and not asserted by the ERP source.
- There is no source-defined way to force downstream revalidation except JWT expiration, logout/Keycloak session operations, or future runtime configuration.

## 8. Revocation and freshness behavior

| Event | Owner | Source mutation | Existing access token | Refresh token | Downstream current-state check |
|---|---|---|---|---|---|
| User disable | Auth service → Keycloak Admin API | `UserRepresentation.enabled=false` | NOT FOUND; no ERP blacklist/session check | NOT VERIFIED; Keycloak behavior/runtime dependent | No |
| User enable | Auth service → Keycloak Admin API | `enabled=true` | No ERP invalidation logic | N/A | No |
| Password reset/change | Auth service → Keycloak Admin API | Keycloak credential updated | NOT FOUND; no invalidation call | NOT VERIFIED | No |
| Logout | Auth service → Keycloak logout endpoint | Keycloak refresh session | Likely remains JWT-valid to `exp`; source does not invalidate it | Logout refresh-token call | No |
| Refresh | Auth service → Keycloak token endpoint | Keycloak issues new token | Old access token remains valid until expiry | Keycloak validates/reissues refresh | No |
| Role assignment/removal | Auth service → Keycloak Admin API | Realm role assignment | Old roles remain in old access token | Refresh behavior not verified | No |
| Employee delete | Employee service event → auth consumer | Employee row deleted; Keycloak user deleted | No ERP invalidation | NOT VERIFIED | No |
| Employee termination/separation | Employee and separation services | Employee status/history data may change; no common source path found to disable Keycloak or revoke refresh | No ERP invalidation found | No ERP revocation found | No |
| Tenant delete | Organization event → auth consumer | Tenant row deleted; all tenant users/roles/resources deleted | No ERP invalidation | NOT VERIFIED | No |
| Tenant suspend/status change | Tenant entity field update | `Tenant.status` changed | No source invalidation or login check | No source invalidation | No |
| Membership removal | No dedicated membership operation found | Employee/user deletion may occur via events | No ERP invalidation | No ERP revocation | No |
| Signing-key rotation | Keycloak | RSA/HMAC providers/JWKS | Old-key validity is Keycloak/runtime dependent | N/A | Resource servers fetch configured JWKS |

Evidence:

- Disable/delete/password operations: [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:260-281), [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:397-409)
- Employee delete event: [EmployeeService.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/service/EmployeeService.java:228-235), [EmployeeEventConsumer.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/event/EmployeeEventConsumer.java:32-43)
- Tenant delete event: [TenantEventConsumer.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/event/TenantEventConsumer.java:30-43)
- Logout: [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:101-156)
- Realm refresh and revoke settings: [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:7-18)

**Revocation distinction**

- Access-token expiration: 1800-second realm setting.
- Refresh-token revocation: `/logout` sends the refresh token to Keycloak.
- Account/session revocation: no application API beyond Keycloak disable/delete and no ERP session table.
- Membership/role revocation: mutates ERP/Keycloak state but does not invalidate already-issued access JWTs.
- Signing-key revocation: no application key lifecycle implementation; delegated to Keycloak/JWKS.

## 9. Signing-key and cryptographic trust model

- Keycloak uses RS256 by default in the realm import.
- Keycloak exposes realm JWKS at `/realms/<realm>/protocol/openid-connect/certs`.
- Spring resource servers configure `issuer-uri` and `jwk-set-uri`.
- Spring resource-server implementation may retrieve public keys over JWKS and validate signatures/issuer/expiration. The source repository does not show a custom trust store.
- The API gateway does not perform JWT verification.
- The realm import includes an RSA key provider and no explicit public key distribution code in Spring.
- A HMAC-generated HS512 provider is also present in the realm import, but the realm default signing algorithm is RS256. It is not established that HS512 is used for ERP access tokens.

Evidence:

- [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:1-28)
- RSA/HMAC provider entries: [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:1718-1750)
- Auth/resource issuer and JWKS: [application.yml](/home/server/dpi-saas-backend-main/auth-service/src/main/resources/application.yml:8-17), [application.yml](/home/server/dpi-saas-backend-main/config-repo/application.yml:8-15)
- K8s/production environment passes issuer URL and Keycloak server URL; no private/signing secret is read by Spring services.

Sensitive configuration locations (values redacted):

- Keycloak admin/client secret configuration keys: `keycloak.client-secret`, `KEYCLOAK_CLIENT_SECRET`.
- Realm import client secret field in [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:728-741).
- Database and RabbitMQ credential keys in deployment compose/config files.
- K8s Keycloak admin secret keys `KEYCLOAK_ADMIN` and `KEYCLOAK_ADMIN_PASSWORD`.

No private key value or bearer token appears in this report.

## 10. API gateway and service-to-service security

**API gateway**

- The gateway pom has no Spring Security or OAuth2 resource-server dependencies.
- Routes are path-based proxies to Eureka service IDs.
- No gateway `SecurityFilterChain`, JWT decoder, tenant filter, authorization filter, or header rewrite appears in source.
- [application.yml](/home/server/dpi-saas-backend-main/api-gateway/src/main/resources/application.yml:25-174)
- [pom.xml](/home/server/dpi-saas-backend-main/api-gateway/pom.xml:13-67)

Therefore:

- The gateway does not verify issuer, audience, signature, expiration, tenant, or roles.
- It forwards the incoming `Authorization` header normally because no remove/rewrite filter is configured.
- Spring Cloud Gateway does not currently add a server-generated identity header.
- A client-supplied identity header would not be relevant unless a downstream service trusts that header; no such identity-header trust was found in the sampled auth/employee/organization utilities.

**Downstream services**

- Auth, organization, and employee services configure OAuth2 JWT resource servers and independently validate inbound tokens. See [SecurityConfig.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/config/SecurityConfig.java:16-37), [SecurityConfig.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/config/SecurityConfig.java:16-38), [SecurityConfig.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/SecurityConfig.java:25-50).
- Downstream authorization uses JWT roles and tenant claims.

**Feign/service-to-service**

- Feign interceptors propagate the current inbound bearer token rather than using a separate service credential.
- [FeignClientConfig.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/FeignClientConfig.java:10-27)
- [FeignClientConfig.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/config/FeignClientConfig.java:10-23)
- Keycloak admin client uses separate client credentials only for admin operations.
- No mutual-TLS or dedicated service-to-service OAuth client was found in the inspected Feign flows.
- Internal employee `/api/employee/internal/**` endpoints are permitted by the employee resource-server security config and the internal controller explicitly bypasses `PermissionEvaluator`.
- [SecurityConfig.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/config/SecurityConfig.java:20-27)
- [InternalEmployeeController.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/controller/InternalEmployeeController.java:19-38)

This is a significant isolation risk: “internal” is not protected by a dedicated service credential or network-policy evidence in source.

## 11. Relevant database entities and relationships

### ERP/JPA persistence

| Entity/table | Key/relationships/status fields | Source |
|---|---|---|
| `Tenant` / `tenants` | UUID `tenant_id`, unique tenant name/abbreviation checks, `owner_id`, `status`, `plan`, one-to-many tenant business entities | [Tenant.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/model/Tenant.java:14-48), [TenantRepository.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/repository/TenantRepository.java:1-100) |
| `Employee` / `employees` | UUID base `id`, tenant `tenantId`, unique employee ID per tenant, unique email per tenant checks, `employeeStatus`, end date | [Base.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/model/Base.java:14-30), [Employee.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/model/Employee.java:14-74) |
| `Resource` / service-specific resources | Tenant ID, resource name, active/inactive status, role set | [Resource.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/model/Resource.java:1-100) |
| `Invitation` / invitations | Invitation email/tenant/employee linkage; activation state in its fields | [Invitation.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/model/Invitation.java:1-160) |
| Tenant event | Tenant create/delete durable outbox-style event payload | [TenantEvent.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/model/TenantEvent.java:1-100), [TenantEventService.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/service/TenantEventService.java:20-73) |
| Employee event | Employee create/update/delete event persisted/replayed through RabbitMQ | [EmployeeEvent.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/model/EmployeeEvent.java:1-100) |

No migration files were found under the inspected auth, organization, or employee modules. JPA `ddl-auto=update` is enabled in auth and likely service patterns; exact database migration coverage is not established.

### Keycloak persistence

The authoritative account, credential, session, role assignment, and token state are in Keycloak's `keycloak_db`; this repository does not inspect SQL tables or live data.

No ERP JPA entity for:

- Refresh-token records.
- Access-token revocation/blacklist.
- User-session records.
- Keycloak subject-to-human merge.
- Dedicated organization membership/active status.
- Membership-specific roles.

## 12. EFS compatibility matrix

| Requirement | Status | Evidence/gap |
|---|---|---|
| Trusted issuer | **PARTIALLY VERIFIED** | Keycloak is issuer; issuer URI and JWKS are configured. Runtime issuer equality, external DNS, JWKS reachability, and key policy require verification. |
| Subject | **PARTIALLY VERIFIED** | `sub` is Keycloak UUID and stable for an existing representation. Delete/recreate, merge, reassignment, and cross-tenant identity migration are not source-defined. |
| Tenant binding | **PARTIALLY VERIFIED** | `tenantId` is mapped into access tokens and server utilities compare it to path tenant IDs. No dedicated membership table or runtime current-membership check exists. |
| Audience | **NOT VERIFIED** | No explicit EFS audience configuration or mapper found. Existing `saas-client` is not evidence of an EFS audience. |
| EFS roles | **PARTIALLY VERIFIED** | Roles are server-derived realm roles and tenant-qualified in naming/attributes. EFS-specific role set/audience mapping is absent. |
| Membership freshness | **NOT VERIFIED** | Employee/tenant mutations exist, but access JWTs are not rechecked against current membership. |
| Role freshness | **NOT VERIFIED** | Role assignment/removal exists, but no access-token revocation or downstream current-role check is found. |
| Key lifecycle | **PARTIALLY VERIFIED** | RSA256/JWKS configuration exists. Rotation/JWKS behavior and EFS trust store policy require runtime verification. |
| Historical attribution | **PARTIALLY VERIFIED** | Keycloak UUID `sub` can support stable attribution only while user is retained. Deletion/recreation does not preserve identity. |
| Service isolation | **NOT VERIFIED** | Gateway has no auth; downstream JWT validation exists, but internal endpoint bypass/Feign bearer propagation are not a strong service identity boundary. |

## 13. Security and architecture gaps

1. **No explicit tenant at login.** The client does not choose or validate an organization during login. Tenant comes from a mutable Keycloak user attribute.
2. **No dedicated membership model.** A single `tenantId` attribute limits demonstrated multi-tenant membership and no membership active/suspended state exists.
3. **Tenant and employee status are not enforced as token/session freshness checks.**
4. **Existing access JWT remains valid after logout, disable, deletion, tenant deletion, and role removal unless Keycloak runtime behavior independently adds state checks.**
5. **No ERP revocation table, blacklist, or introspection endpoint.**
6. **No explicit EFS audience.**
7. **API gateway is not a security boundary.**
8. **Internal endpoint bypasses downstream permission checks and is path-permitted in security configuration.**
9. **Admin role check inconsistency:** `PermissionUtil.isAdmin()` compares one authority to literal `"admin"` in some flows, while tenant admin role names are generated as `<abbr>_admin` and other code has more complete prefix filtering.
10. **Feign propagates the user's bearer token.** This supports user context but does not prove an independent service identity.
11. **No source evidence for signing-key rotation automation or `kid` handling.** Keycloak/JWKS is expected; runtime confirmation is needed.
12. **Realm import is mutable/deployment-specific.** It exists in the repository, but source does not prove it is always imported rather than preserving an existing Keycloak database.

## 14. Runtime verification still required

No live provider, database, endpoint, or token was inspected.

Required checks:

1. Decode a newly issued test token in a non-production environment and record claims only: `iss`, `sub`, `aud`, `iat`, `exp`, `nbf`, `jti`, `tenantId`, `employeeId`, `preferred_username`, `realm_access.roles`, `resource_access`.
2. Confirm whether the access token and refresh token include `aud`, `typ`, `sid`, and any Keycloak session identifiers.
3. Confirm issuer hostname: browser hostname vs container hostname vs externally exposed hostname.
4. Confirm active JWKS and key IDs, current algorithm, and key rotation behavior.
5. Confirm password, refresh, logout, disable, and delete behavior against access and refresh tokens.
6. Confirm whether Keycloak disables refresh tokens on user disable/delete and whether existing access tokens are introspected anywhere.
7. Confirm whether role changes appear in refreshed tokens and whether old access tokens retain old roles.
8. Confirm user attribute uniqueness and whether the same human can belong to multiple tenants.
9. Confirm whether deleting and recreating a user creates a new `sub`.
10. Confirm actual tenant/user/employee status checks on separation, suspension, and tenant deletion.
11. Confirm API gateway exposure of internal endpoints and whether network controls exist outside this repository.
12. Confirm whether the realm import is applied to production and whether existing realm database state overrides it.

## 15. Recommended integration architecture

This recommendation is architecture only, not implementation.

1. Keep Keycloak as authentication issuer, but require EFS to trust only an explicit issuer and explicit EFS audience.
2. Configure an EFS-specific OIDC client/audience or policy and reject tokens whose `aud` is not EFS-authorized.
3. Add an EFS-facing membership service source-of-truth that maps immutable `sub` to tenant membership and status.
4. Do not authorize solely from `tenantId` in JWT or a client-supplied tenant header. Bind tenant to server-side membership plus EFS authorization.
5. Map Keycloak realm roles into an EFS tenant-role model server-side. Use a snapshot in the token only for UX or cache hints, not as the sole authorization source.
6. For immediate membership/role revocation, add short-token introspection/cached current-state checks or distributed revocation; do not rely on 30-minute access-token expiry.
7. Define and enforce a stable human/actor ID separate from Keycloak UUID if account merge/recreation is required.
8. Put JWT validation and tenant authorization at the API gateway or EFS ingress, and repeat critical checks in EFS itself.
9. Remove or isolate `/internal/**` endpoints behind mutual TLS or a dedicated service credential, not the end-user bearer token.
10. Use OAuth/JWT verification with JWKS and `kid` for EFS. Never distribute Keycloak client secrets or private HMAC/RSA keys.
11. Publish `sub`, tenant membership, role, and revocation events to EFS or query an authoritative current-state API.

## 16. Exact source register

### Authentication and JWT

- [AuthController.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/controller/AuthController.java:21-54) — login, refresh, logout endpoints.
- [AuthService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/AuthService.java:23-156) — password/refresh/logout WebClient execution.
- [KeycloakProperties.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/KeycloakProperties.java:6-35) — realm/token/logout URL construction.
- [KeycloakConfig.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/KeycloakConfig.java:15-75) — Keycloak admin and startup validation beans.
- [SecurityConfig.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/SecurityConfig.java:25-50) — public routes, JWT resource-server configuration.
- [LoginRequest.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/dto/request/LoginRequest.java:1-19) — username/password only.
- [RoleConverter.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/RoleConverter.java:20-62) — JWT authority extraction.
- [TenantFilter.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/TenantFilter.java:20-43) — JWT tenant claim into request context.
- [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:1-28) — realm issuer-related settings and lifetimes.
- [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:728-890) — `saas-client` and claim mappers.
- [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:1686-1691) — tenant/employee user-profile attributes.
- [realm-config.json](/home/server/dpi-saas-backend-main/deployment/keycloak/realm-config.json:1718-1750) — RSA/HMAC key provider entries.
- [application.yml](/home/server/dpi-saas-backend-main/config-repo/application.yml:8-15) — shared issuer/JWKS properties.
- [application.yml](/home/server/dpi-saas-backend-main/auth-service/src/main/resources/application.yml:8-17) — auth-service issuer/JWKS properties.
- [application.yml](/home/server/dpi-saas-backend-main/deployment/docker-compose/production.yml:1-20) — environment keys for issuer, realm, and client; values redacted.
- [keycloak.yaml](/home/server/dpi-saas-backend-main/deployment/k8s/infra/keycloak.yaml:1-88) — Keycloak deployment and secret locations.

### User, tenant, role, and permission model

- [UserMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/UserMapper.java:20-43) — Keycloak user tenant/employee attributes.
- [UserMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/UserMapper.java:98-118) — admin user mapping.
- [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:48-72) — employee-user creation.
- [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:123-188) — tenant-filtered user and role listing.
- [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:260-324) — enable/disable operations.
- [UserService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/UserService.java:397-409) — Keycloak user deletion.
- [RoleMapper.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/mapper/RoleMapper.java:20-98) — tenant-qualified role names/attributes.
- [RoleService.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/service/RoleService.java:56-199) — role creation, assignment, unassignment, deletion.
- [ValidationUtil.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/utility/ValidationUtil.java:26-88) — tenant/user/role validation against ERP state.
- [PermissionUtil.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/utility/PermissionUtil.java:25-103) — JWT tenant/role/resource checks.
- [PermissionEvaluator.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/utility/PermissionEvaluator.java:21-180) — endpoint permission methods.
- [Tenant.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/model/Tenant.java:14-48) — tenant table/status/owner.
- [TenantService.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/service/TenantService.java:25-104) — tenant create/update/delete.
- [TenantController.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/controller/TenantController.java:22-99) — tenant endpoints and owner handling.
- [Base.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/model/Base.java:14-30) — employee tenant ID and audit fields.
- [Employee.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/model/Employee.java:14-74) — employee ID/status fields.
- [EmployeeRepository.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/repository/EmployeeRepository.java:15-49) — tenant-scoped employee queries/uniqueness helpers.
- [EmployeeStatus.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/enums/EmployeeStatus.java:1-8) — active/inactive employee status.

### Revocation and events

- [EmployeeEventConsumer.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/event/EmployeeEventConsumer.java:11-43) — employee create/update/delete synchronization to Keycloak.
- [EmployeeEventProducer.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/event/EmployeeEventProducer.java:11-34) — employee event RabbitMQ publishing.
- [EmployeeService.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/service/EmployeeService.java:228-235) — employee deletion.
- [TenantEventConsumer.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/event/TenantEventConsumer.java:13-43) — tenant delete cascades to Keycloak and ERP resources.
- [TenantEventProducer.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/event/TenantEventProducer.java:11-29) — tenant event publishing.
- [TenantEventService.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/service/TenantEventService.java:20-73) — durable tenant event replay.

### Gateway, downstream security, and service isolation

- [application.yml](/home/server/dpi-saas-backend-main/api-gateway/src/main/resources/application.yml:25-174) — route-only gateway configuration.
- [pom.xml](/home/server/dpi-saas-backend-main/api-gateway/pom.xml:13-67) — no Spring Security/OAuth2 resource-server dependency.
- [SecurityConfig.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/config/SecurityConfig.java:16-37) — employee service JWT validation and internal route permit.
- [SecurityConfig.java](/home/server/dpi-saas-backend-main/organization-service/src/main/java/com/saas/organization/config/SecurityConfig.java:16-38) — organization service JWT validation.
- [SecurityUtil.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/utility/SecurityUtil.java:10-54) — employee JWT subject/tenant utilities.
- [FeignClientConfig.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/config/FeignClientConfig.java:10-27) — auth Feign bearer propagation.
- [FeignClientConfig.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/config/FeignClientConfig.java:10-23) — employee Feign bearer propagation.
- [InternalEmployeeController.java](/home/server/dpi-saas-backend-main/employee-service/src/main/java/com/saas/employee/controller/InternalEmployeeController.java:19-38) — unauthenticated-at-permission-evaluator internal endpoint.
- [OrganizationServiceClient.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/client/OrganizationServiceClient.java:10-25) — Feign tenant lookup.
- [EmployeeServiceClient.java](/home/server/dpi-saas-backend-main/auth-service/src/main/java/com/saas/auth/client/EmployeeServiceClient.java:10-42) — Feign employee lookup/update/internal add.

### Tests and executed evidence

- [MailAutoConfigurationTest.java](/home/server/dpi-saas-backend-main/auth-service/src/test/java/com/saas/auth/config/MailAutoConfigurationTest.java:1-32) — mail-bean test only; no identity or JWT test evidence.
- [ApiGatewayApplicationTests.java](/home/server/dpi-saas-backend-main/api-gateway/src/test/java/com/saas/gateway/ApiGatewayApplicationTests.java:1-12) — source is fully commented; no executable gateway test evidence.
- No executable JWT issuance, tenant, role freshness, revocation, or gateway-security tests were found in auth/organization/employee test directories.

**Evidence label:** All findings in this report are static source findings unless explicitly marked runtime or test evidence. No tests or builds were executed.
