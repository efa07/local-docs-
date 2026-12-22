# Final pre-rehearsal reconciliation

Reconciled on 22 December 2026 using direct byte reads and SHA-256, with no Git operation. All prior evidence remains intact. Only this document and its separate checksum file were added.

## Inventory checksum — resolved

| File | Bytes | Independently computed SHA-256 |
|---|---|---|
| snapshot-inventory.json | 6390 | db7c87b88d4bf2df78134ea8226b79f782ebf96c1fae9e805e7d8676367c2fe5 |
| SHA256SUMS | 3245 | 29d7b8c5e2651322e17062997fb2e690feea1c6dec8c401a34a31ec671114c40 |

Both hashes are correct for their respective files. The previous completion report's phrase “The inventory’s SHA-256” was ambiguous. The corrected attribution is that 29d7b8c5… identifies the SHA256SUMS file, while db7c87b8… identifies snapshot-inventory.json. The existing SHA256SUMS entry for snapshot-inventory.json matches the independent calculation. Every existing supplement checksum also matches. No checksum entry needs replacement.

## Source provenance — incomplete

The accessible original working tree is `/home/server/fms-saas/employee-finance-service`. The snapshot was created from local working-tree files at that path. Its inventory records repository-relative paths and byte hashes. It does not record a remote repository identity, branch/ref or commit. No retained supplement record establishes those facts, and no Git operation was performed. The snapshot cannot be attributed to a specific commit from this evidence; even a current commit identifier alone would not prove historical working-tree content.

The current original `docs/implementation-plan.md` and `source-snapshot/docs/implementation-plan.md` both contain exactly 36,235 bytes and have SHA-256 `2b45e74d5ea6c9fd1bf001d61acacbc500d85568dcf3e790d3956c61c416388b`. Direct byte comparison succeeded. All 19 original files also equal their snapshots and the recorded inventory hashes.

The separately reported 33,518-byte documentation-repository version was not supplied at an identified accessible path. It cannot be compared or attributed here. Its size differs by 2,717 bytes, but that arithmetic does not establish why the contents differ. There is no evidence here supporting a particular branch, commit, normalization, missing section or transfer history as the cause. No file was replaced.

Resolution requires the authoritative repository identity and historical branch/ref plus commit or equivalent capture provenance, together with the exact 33,518-byte artifact and its hash. The owner can supply those records without authorizing Git operations. Historical capture provenance remains unverified until independently established.

## Preservation — independently confirmed against retained baseline

All original source paths and protected review directories referenced by preservation-before.json are accessible in the local working tree. Each of its 72 entries was independently rehashed and compared with the retained value. There were zero missing files and zero mismatches. This establishes current byte equality to that retained baseline; it does not reconstruct unrecorded branch provenance or prove the absence of transient historical changes.

The original directories' own checksum inventories were also independently checked: review/v3_1 contains 11 listed entries, review/v3_1_r2 contains 32, and review/v3_1_r2_pre_rehearsal contains 7. All matched. The 19-file snapshot comparison includes the three active migrations. No synthetic after-manifest was produced.

## Scope and result

The independent calculations used Python hashlib.sha256 and exact byte equality. No database, SQL, MySQL, Flyway, migration, grant, trigger, backup, restore, service, environment, credential, build, test or Git operation occurred. All existing source, snapshot, migration and review files were left unchanged. RECONCILIATION_SHA256SUMS covers this new document and preserves the original SHA256SUMS file as historical evidence.

The checksum ambiguity is resolved and current preservation is independently confirmed. Exact historical source provenance and the 33,518-byte variant remain unresolved. No rehearsal or deployment is authorized.

RECONCILIATION INCOMPLETE — CONDITIONS REMAIN
