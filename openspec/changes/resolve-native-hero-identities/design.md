# Design: Resolve native hero identities (F1)

## Decisions (D1–D8)

- **D1:** Release-blocking Milestone 2 defect; milestone stays open through Steam QA.
- **D2:** Only verified native `FDJBDOAONLG.GNHKEFIMIMC` entries link IDs. Never infer from names, gender, death flags, numeric WJ patterns, portraits, or shared parents. Applied uniformly to all heroes (player and NPC alike) — non-aliased heroes are an O(1) identity no-op.
- **D3:** Room `13 → 14` adds `hero_identity_aliases(id, campaign_key, historical_id, runtime_id, observed_day, ended_day, is_reverted)` and `hero_identity_coverage(id, campaign_key, observed_day, status, is_reverted)` with bidirectional indexes on `(campaign_key, historical_id, ...)` and `(campaign_key, runtime_id, ...)`.
- **D4:** Active runtime ID represents the hero in Lookup and gameplay. Distinguish read identity (canonical runtime ID) from write target (verified live runtime ID + snapshot fence).
- **D5:** Preserve all historical IDs, raw evidence, scores, episodes, memories, and commands without mutating stored keys or summing scores across IDs.
- **D6:** Construct immutable `HeroIdentityResolver` once per transaction in `WorldContextLoader.evidence` for `(campaignKey, cutoffDay)`. No cross-request cache.
- **D7:** Protocol v3 minor (`3.1.0`): trailing `DayTickEvent.heroIdentities: NativeHeroIdentitySnapshot? = null` is wire-compatible with `ContractJson` (`explicitNulls = false`, `ignoreUnknownKeys = true`). Missing/null means unavailable read (preserves prior aliases); `{ "replacements": {} }` means confirmed empty after world readiness; structurally invalid payload (missing `replacements` or blank IDs) is rejected before persistence.
- **D8:** Resolves F2 (false `DECEASED` status from historical ID when runtime ID is alive) and metadata-gap gender labels (falls back to verified historical metadata for the same hero when non-conflicting).

## Anomaly Quarantine

`HeroIdentityResolver` deterministically quarantines (independent of map/roster iteration order) any alias entry exhibiting:
- Self-mapping (`a -> a`)
- Cycle (`a -> b -> a`)
- Chain (`a -> b -> c`)
- Duplicate runtime target (`a -> x`, `b -> x`)
- Duplicate historical source (`a -> x`, `a -> y`)

Quarantined pairs remain isolated (valid entries in the same snapshot continue working), emit DEBUG diagnostics outside the domain resolver, and defer automatic destructive/write actions on affected pairs.
