# Snapshot validation

Each result below was obtained by reading both files as bytes, independently hashing them and comparing size and exact content. No snapshot was replaced. Original inventory retained.

| Original path | SHA-256 | Bytes | Result | Checked source lines |
|---|---|---|---|---|
| `docs/implementation-plan.md` | `2b45e74d5ea6c9fd1bf001d61acacbc500d85568dcf3e790d3956c61c416388b` | 36235 | Equal; hash and size match | 15-19 |
| `docs/m1-bo-05-candidate-tenant-enrollment-provider-dossier.md` | `e6f92013995df43b9d642073ed9bfaba31593d43b3de46a84445c9ae93ae55af` | 32228 | Equal; hash and size match | 26-41,47-51 |
| `docs/m1-bo-05-implementation-authorization-plan.md` | `26b226d13f1b8213c86b31bcded429f948c18ba6235b0e637dc2fcb4db954b15` | 121059 | Equal; hash and size match | 56-58,250,353 |
| `docs/m1-bo-05-prerequisite-architecture-evidence-plan.md` | `d44556f591df51d71ddd2cdbefc52a3924172d02a4a78b531cc57fcee0381bc5` | 48550 | Equal; hash and size match | 65 |
| `docs/m1-bo-05-verification-milestone-classification.md` | `20563d62462a520209bac7581562ff6599c35a33070c07b0f433cc5212a20ce0` | 39508 | Equal; hash and size match | 60 |
| `pom.xml` | `aa7bbae841175c6a8567ee4fd690ca7c00cffbf8ee3a30993948d561ea2840df` | 4202 | Equal; hash and size match | 79-81 |
| `src/main/java/com/saas/employeefinance/config/SecurityConfig.java` | `dcfd7b058aa07ee1be4e3e56904b3c8c734399ba83084b1ee15a448f78a719d9` | 8554 | Equal; hash and size match | 95-135 |
| `src/main/java/com/saas/employeefinance/security/ActiveTenantClaims.java` | `75e64fecfdb4601596987567b117ea65589c739371fb14dc53cb7724bcd941d1` | 2284 | Equal; hash and size match | 18-35 |
| `src/main/java/com/saas/employeefinance/security/ActiveTenantProperties.java` | `e87994c9cfbed2985828d5d707c44b348efbe181517afa625a084630660592d3` | 2064 | Equal; hash and size match | 7-35 |
| `src/main/java/com/saas/employeefinance/security/ActorIdentity.java` | `cca6399371e3dae653f271e99303540759603033714faaaa95ffb941092bedf3` | 2132 | Equal; hash and size match | 7-42 |
| `src/main/java/com/saas/employeefinance/security/ProvisioningManifest.java` | `f3bf1fe3372c4a13e4fb7207db6e5b6600dc25d25085cd68d5de6fc60ed99f5c` | 9511 | Equal; hash and size match | 81-114,120-155 |
| `src/main/java/com/saas/employeefinance/security/TenantSecurityContext.java` | `ab8d4fe6fb3c3d2dd6e5153aeae61c6971572032651b115557f576c3f19a22a9` | 4406 | Equal; hash and size match | 28-38,58-77 |
| `src/main/resources/application.yml` | `aeb80f7e2e09501576816f0b199045093357875c8f898355e2e7f37da4c0b74c` | 1306 | Equal; hash and size match | 44-50 |
| `src/main/resources/db/migration/V1__foundation_marker.sql` | `4f0dcac23ccf8a824cd8d9502c6cfae43f994634d396480a15d8a213cb8334dd` | 87 | Equal; hash and size match | 1-1 |
| `src/main/resources/db/migration/V2__shared_financial_controls.sql` | `0b0ed8d01176dce7c9594b09dca6421135adce3f1ba9380de624c3a61436a609` | 6642 | Equal; hash and size match | 1-91 |
| `src/main/resources/db/migration/V3__case_sensitive_control_identifiers.sql` | `17984f693a9d55ca6979cd92736d83eafb91c861d1afce7e7566f56f6877392f` | 3241 | Equal; hash and size match | 1-32 |
| `src/test/java/com/saas/employeefinance/security/ActiveTenantSecurityTest.java` | `ea5f5c58a592d3cc8df799ff87fdccf8fdae5d0f1f3a5c894f846f6b9f7ed73d` | 12741 | Equal; hash and size match | 158-182 |
| `src/test/java/com/saas/employeefinance/security/ActorIdentityTest.java` | `f70cc5fdec98a558f7f7fd422cdf7a4b25525361269ffc9c92be4d08c6e7d622` | 1932 | Equal; hash and size match | 10-35 |
| `src/test/java/com/saas/employeefinance/security/ProvisioningManifestTest.java` | `20916948993d878c9ced6a11a803077e0d5a815d1f5647e38ae299866f8a0b53` | 15750 | Equal; hash and size match | 188-221 |

The five generic line descriptions in the original inventory are imprecise. This validation supplies explicit ranges for pom.xml, application.yml and the three complete migrations. No numeric range was out of bounds. The source trace explains the meaning and limits of the issuer references.

All 19 original paths and snapshot paths resolved to the intended files. Missing files, content mismatches and hash/size mismatches: zero.
