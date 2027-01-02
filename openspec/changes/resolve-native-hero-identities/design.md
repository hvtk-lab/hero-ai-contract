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

## Anomaly Quarantine & Write Guards (R1–R4)

`HeroIdentityResolver` deterministically quarantines (independent of map/roster iteration order) any alias entry exhibiting:
- Self-mapping (`a -> a`)
- Cycle (`a -> b -> a`)
- Chain (`a -> b -> c`)
- Duplicate runtime target (`a -> x`, `b -> x`)
- Duplicate historical source (`a -> x`, `a -> y`)
- Both endpoints simultaneously active (`BOTH_ENDPOINTS_ACTIVE`), evaluated from one unified cutoff `ACTIVE` hero set across Lookup, DayTick, Reply, Overview, and Crush APIs (R1).

Quarantined pairs remain isolated (valid entries in the same snapshot continue working), emit DEBUG diagnostics outside the domain resolver, and defer automatic destructive/write actions (kinship repairs, proposals, and new Crush marks; exact-ID unmark remains allowed without touching other IDs, R4).

When `hero_identity_coverage` at cutoff is `UNAVAILABLE`, observed aliases remain active for read paths (Lookup) while mutating kinship repairs that depend on direct or intermediate aliases are deferred until confirmed `PRESENT` again; independent unaliased repairs are unaffected (R2). On Bridge, both DayTick capture and pre-repair fencing evaluate the exact same active-hero predicate (`HeroInterop.IsActiveHero` + `HeroIdentityNormalizer.SelectActiveHeroIds`, excluding `Death`/`UnShow`/captive records, R2a); `RepairSnapshotId` binds the session ID to a deterministic hash of normalized live identities (stable across midnight when aliases are unchanged), and `BondRepairVerifier.CheckIdentityFence` returns retryable `INCOMPLETE` (`live_roster_unavailable`) when live roster capture fails and `SUPERSEDED` (`target_not_active`, `target_deceased`, `identity_conflict`, or `obsolete_capture`) when state changes—with zero native writes in both cases (R2b).

When a runtime hero ID is absent from `hero_directory` at cutoff, `WorldContextLoader.mergeDirectory` falls back only to the historical display name with `LookupPartnerStatus.NOT_IN_PLAY` and never copies historical `DECEASED` or `ACTIVE` status (R3). Under `scope-lookup-to-present-and-deceased-heroes` (D9–D15), `NOT_IN_PLAY` remains internal and is hidden from Lookup rows until the runtime hero is confirmed `ACTIVE` or `DECEASED`.
