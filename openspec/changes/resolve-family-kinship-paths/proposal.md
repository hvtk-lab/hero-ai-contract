## Why

[Issue #66](https://github.com/hvtk-lab/hero-ai-contract/issues/66) needs explainable family paths across generations from the directed evidence captured in `#65`. Today, `FamilyEvidenceDao` only reads currently open edges (`ended_day IS NULL`), so callers cannot recompute supported paths or conflicting claims as of an earlier game day or derive siblings, grandparents, aunts/uncles, nieces/nephews, and cousins on demand.

## What Changes

- Add runtime `family-relationships` scenarios covering cutoff recomputation, unknown effective dates, multi-generation kinship derivation, conflict/cycle quarantine, and non-descent separation.
- Extend `FamilyEvidenceDao` with a cutoff-day query (`observed_day <= :day AND (ended_day IS NULL OR ended_day > :day)`).
- Add a Server-only `FamilyKinshipResolver` returning `supportedPaths`, `quarantinedClaims`, and relevant slot `coverage` without changing wire DTOs, Bridge capture, legacy `special_relations`, or Room schema version 10.
- Extend `FamilyEvidenceTest` with Cao Pi / Cao Zhi, Sun Ce's daughter / Sun Deng (plus maternal-only control), Liu Feng conflict/failed-read/withdrawal/rewind, impossible ancestry and cycle quarantine, input-order independence, surname/bond separation, Room 9 → 10 upgrade, replay, reload, rewind, and campaign isolation checks.

## Capabilities

### Modified Capabilities

- `family-relationships` gains runtime kinship path resolution, conflict quarantine, and cutoff recomputation scenarios.

## Impact

Follows the `#66` slice of [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) and preserves D60–D65 and D79–D84. No Room migration, wire payload change, golden fixture change, or Contract Kotlin API change is required. Clan/service observations remain deferred to `#67`, proposal eligibility rules to `#68`, and viewer-facing Social Lookup DTOs/UI to `#69`. The read-only in-game Steam capture check stays tracked under `#65`.

| Repository | Operation | Path | Reason |
|---|---|---|---|
| hero-ai-contract | Edit | `openspec/specs/family-relationships/spec.md` | Sync runtime kinship resolution scenarios at archive. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/FamilyEvidenceDao.kt` | Add `findEdgesAt(campaignKey, day)` cutoff query. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/FamilyKinshipModels.kt` | Define pure Server-side kinship explanation, path, step, coverage, and quarantine models. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/FamilyKinshipResolver.kt` | Derive multi-generation paths and quarantine conflicting/impossible ancestry deterministically at a cutoff day. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/FamilyEvidenceTest.kt` | Verify Cao Pi/Cao Zhi, Sun family + maternal control, Liu Feng, quarantine/order independence, upgrade, replay, reload, rewind, and campaign isolation. |

> **Superseded clauses (`#81`):** Any reliance on legacy `specialRelations` or `relationships.special_role` blood labels is superseded by [`separate-family-and-social-bonds`](../separate-family-and-social-bonds/proposal.md). Directed kinship path derivation and history remain intact.
