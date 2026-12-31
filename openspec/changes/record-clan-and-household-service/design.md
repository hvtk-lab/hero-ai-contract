## Context

[Issue #67](https://github.com/hvtk-lab/hero-ai-contract/issues/67) implements the clan, headship, household, and retainer observation slice of [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) and [ADR-0007](../../../docs/engineering/adr/0007-clan-organization.md).

ISIL decompilation of build `27142855` (`Assembly-CSharp.dll`) confirmed:
- The runtime has two organization stores: live clans (`COFAFGHCFPE` in `FDJBDOAONLG.MFOHPLAPPMK` / `PDDBBNKKEHG`, keyed by stable `GNBJMIDPNMF` ID with `FHOEIEHGOGH[0]` as Clan Head) and the player's personal household (`FDJBDOAONLG` static singleton, retainer list `BJKBMIBJOOD`). No separate per-NPC private household store exists.
- `FDJBDOAONLG.PKAEHJJMFNG` removes a hero from their clan (`COFAFGHCFPE.JBJFDGLIKDF`) on permanent admission (`HBIABCELCFK != "BorrowHero"`), explaining K19 Zheng Hun, while skipping `JBJFDGLIKDF` for `"BorrowHero"`, explaining K20 Xiahou Yuan's concurrent clan membership and temporary player retainer service.

## Goals / Non-Goals

- **Goals:** Capture scenario clans (`GentryInfo.json`), live clans (`COFAFGHCFPE`), and player household retainers/borrowed retainers (`FDJBDOAONLG`) on `DayTickEvent`; store normalized edges + per-slot coverage in Room `10 → 11`; support cutoff recomputation (`observed_day <= day AND (ended_day IS NULL OR ended_day > day)`) and campaign rewind.
- **Non-Goals:** No NPC-to-NPC private household fabrication (`Q1 = A`), no intra-day ordered history (`Q3 = A`, deferred), no changes to `specialRelations` or `#66` kinship traversal, no eligibility rules (`#68`), no viewer UI DTOs (`#69`), and no native writes.

## Decisions

1. **World-level optional observations on `DayTickEvent`:** Carry `scenarioClans`, `liveClans`, and `playerHousehold` on `DayTickEvent` alongside `referencedHeroNames` and `deceasedHeroIds` so full clan rosters (including `Not Appeared` members) are not duplicated per `HeroSnapshot`.
2. **Completeness invariant:** `null` always means unavailable (preserving prior edges); empty map/set confirms absence within that specific scope and slot only.
3. **Concurrent scopes:** `CLAN` (`organizationId = ClanId.value`) and `PLAYER_HOUSEHOLD` (`organizationId = "player:${principalHeroId.value}"`) are stored in independent scopes so Cao Cao vs. Cao Song (K9) never merge and borrowed retainers (K20 Xiahou Yuan) remain active in both scopes simultaneously.
4. **Additive Room `10 → 11` migration:** Mirrors `#65`'s `family_evidence_edges` + `family_evidence_coverage` with `organization_evidence_edges` + `organization_evidence_coverage`.

## Migration Plan

Back up `memory.db` and WAL side files before upgrading from v10 to v11. `@AutoMigration(from = 10, to = 11)` is strictly additive and leaves all existing tables untouched. Roll back by restoring the previous component set and database backup.
