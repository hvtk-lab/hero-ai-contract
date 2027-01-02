# Proposal: Scope Lookup to Present and Deceased Heroes (D9–D25)

Technical seam: [milestone-2-relationship-graph.md](../../../docs/engineering/seams/milestone-2-relationship-graph.md).
Related identity resolution design: `resolve-native-hero-identities` (D8).

## Problem

1. In Guandu (year 200), opening Sun Quan (`WJ10020`) in Social Lookup exposed unborn/catalogue-only descendants (`WJ10482` Sun He, `WJ10250` Sun Hao, `WJ10494` Sun Liang) as `NOT_IN_PLAY` rows because `SocialLookupProjector` projected off-roster family graph candidates directly into Lookup and `SocialWindow` rendered an `Inactive / Not in play` icon whenever a row was `NOT_IN_PLAY` or non-jumpable.
2. When a player disables future children in-game (or native marks unborn heroes with `Death` before their birth year, e.g. Cao Kai `WJ1005215` born 205, Cao Fang `WJ1000115` born 232, Cao Huan `WJ1014415` born 246, Ma Cheng `WJ1013115` born 214), native `Death` caused Server to record them as `DECEASED` (`†`) in Lookup and risk spurious `PARTNER_DIED` side effects.
3. Lookup UI still showed gender-neutral labels when runtime gender was `UNKNOWN` despite verified historical metadata (D8/D17), appended `+N` secondary-role suffixes in the Relation column (D18), and emitted verbose lineage-prefixed Relation labels instead of concise primary roles with full details in the Details panel (D19).

## Change

- **D9–D11, D15:** Keep `UNKNOWN` / `NOT_IN_PLAY` heroes and raw evidence inside the internal family graph for kinship paths, shared-child protection, proposal eligibility, Crush blocking, and rewind, while scoping Lookup visibility (rows, counts, filters, pagination, Details, direct `journal(heroId)` queries, Dashboard) strictly to confirmed `ACTIVE` (present, including children like Cao Chong `WJ7`) and `DECEASED` heroes.
- **D12–D14:** Keep Protocol v3 wire-compatible (`LookupPartnerStatus.NOT_IN_PLAY` stays on the wire enum for compatibility but is never emitted in new Lookup rows). Remove `Not in play` legend/icon/locale keys from Bridge UI and Companion guide, and add defensive client-side filtering of legacy `NOT_IN_PLAY` rows.
- **D16, D21–D25 (F2a):** Add optional trailing `preBirthDeathHeroIds: Set<HeroId>? = null` to `src/commonMain/.../DayTickEvent.kt` (Protocol v3 additive; `api/contract.api` + `fixtures/v1/pre-birth-death-hero-ids.json`). Bump Server Room `14 → 15` (`pre_birth_death` on `hero_directory`), persist pre-birth death evidence per campaign and cutoff/rewind timeline, filter protected IDs out of effective `deceasedHeroIds` before simulation and read projection, and heal stale `DECEASED` DB rows on covered ticks without unblocking at birth year until the hero is genuinely observed `ACTIVE`.
- **D17 / D8 (F3):** Merge verified historical metadata gender for UI labels in Bridge Core when runtime gender is `UNKNOWN` and identity mapping is confirmed and non-conflicting.
- **D18–D19 (F4 → F5):** Drop `· +N` secondary-role suffixes from the Relation column and separate compact Relation labels (`FIRST_COUSIN` → `Cousin`, lineage/source/secondary roles moved to Details) while keeping Full/Half, gender, hostility, and level rules intact.
- **D20 (F6):** Lock extended-kin post-repair score preservation (`+1100` / `BEST_FRIEND` ceiling) via Server regressions (`R01–R04`) without modifying gameplay scoring or thresholds.
