## Context

Accepted decisions D1–D21 lock the separation of biological family evidence and mutable social bond lifecycle for `#81` (with D1–D10 framing the subsequent Server `#68` boundary). Prior wire protocol v2 carried a collapsed `specialRelations` scalar map alongside `mutableBonds`, and Room v12 stored mixed blood/bond rows in `special_relations` plus `relationships.special_role`.

See [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) for the suite-wide boundary.

## Decisions

1. **Independent three-slot wire (`NativeBondSnapshot`, D11, D17):**
   - `sworn: Set<HeroId>?`, `romance: Map<HeroId, BondType>?` (`BELOVED` or `LOVER` only), `spouse: Set<HeroId>?`.
   - `null` means unavailable (never serializes as empty); empty collection confirms absence.
   - Bridge reads each source once per capture; if auxiliary classification data for `romance` (such as `spouse` list or stage) is unavailable, `romance` is marked `null` while the remaining readable slots are kept. Omit `bonds` only when all three slots are unavailable.
   - Alternatives considered: keeping `specialRelations` alongside `bonds` (rejected: reintroduces mixed-source ambiguity and dual paths).

2. **Retire `SpecialRelationType` from active wire and domain (D11, D13):**
   - `SocialRelationshipDto` carries `bond: BondType?` and directed `familyFacts: List<LookupFactDto>` (A → B, Lookup vocabulary).
   - Server retains a private legacy token decoder solely for historical journal entries and Room migration `12 → 13`.

3. **Shared pure Kotlin evidence diff & coverage (D19, D20):**
   - Single `EvidenceCoverageStatus` (`PRESENT`, `EMPTY`, `UNAVAILABLE`) shared across Family, Organization, and Bond.
   - One diff/coverage transition engine prevents drift while keeping domain-specific DAOs, entities, and slot keys separate.

4. **Room v13 three-table bond store + clean `relationships` (D15, D16, D18, D21):**
   - `bond_evidence_edges`: directed `LIVE` observations only (`owner_id -> target_id`, `slot`, `bond_type`, `observed_day`, `ended_day`, `is_reverted`).
   - `bond_evidence_coverage`: per-`(campaign_key, owner_id, source, slot)` status transitions; latest resolved by `(observed_day, id)`.
   - `social_bonds`: canonical-pair (`HeroPair.of`) lifecycle episodes (`ACTIVE`, `ENDED`, `UNVERIFIED`, source `NATIVE | SIMULATION | LEGACY`, end reasons `PARTNER_DIED | DIVORCED | SUPERSEDED | REVOKED_KINSHIP`).
   - Invariant: at most one non-reverted `ACTIVE` episode per `(campaign_key, hero_a_id, hero_b_id)`.
   - Rewind sets `is_reverted = 1` for rows started/observed after cutoff, reopens valid episodes/edges ended after cutoff, and restores coverage deterministically.

5. **Atomic manual migration `12 → 13`:**
   - Preserves `9 → 10 → 11 → 12` `@AutoMigration` chain and adds manual `Migration(12, 13)` with explicit column copies (no `SELECT *`).
   - Drops legacy blood labels from both `special_relations` and `relationships.special_role`; never fabricates family edges.
   - Picks latest non-reverted `relationships` snapshot **before** filtering bond labels so future snapshots never leak after rewind, and inserts `LEGACY`/`UNVERIFIED` only when the pair has no mutable history on that branch.
   - Remaps `_kinship.rowIds` in `pending_commands` (pending, reopenable acked, and `_refused`) via a staging map; persistently invalidates unmappable intents (`is_reverted = 1`, `acked = 1`, `applied_game_day = NULL`, `_invalidated = true`) without marking them `APPLIED`.
   - Runs row-count, active-uniqueness, validity, dangling-repair, `PRAGMA foreign_key_check`, and `PRAGMA integrity_check` assertions before swapping tables; throws to roll back on any unsafe condition.

6. **Canonical reconciliation (`SocialBondReconciler`, D12):**
   - Priority among competing complete claims: `SPOUSE > BELOVED > LOVER > SWORN_BOND`.
   - Priority transitions close the superseded episode without emitting `DIVORCED`.
   - Ending an existing bond requires confirmed absence across both directions for the relevant slot(s) and no pending command/repair protection.
   - `UNVERIFIED` episodes block conflicting mutations, are never surfaced as native confirmation, and when confirmed/removed on complete reads end cleanly before opening any verified episode so rewind preserves prior `UNVERIFIED` state.

## Representative Trace

- **Scenario:** Direct siblings A and B also hold a `SWORN_BOND`, and A also has `BELOVED` toward C while `family` capture fails on day 100.
  1. Bridge emits `bonds = { sworn: [B], romance: { C: BELOVED }, spouse: [] }` and `liveFamily = null` for A.
  2. `FamilyEvidenceRecorder` writes `UNAVAILABLE` transition (preserving prior sibling edge).
  3. `BondEvidenceRecorder` writes directed `LIVE` edges `A->B (SWORN)` and `A->C (ROMANCE/BELOVED)`.
  4. `SocialBondReconciler` reconciles canonical pairs `(A, B)` and `(A, C)` without waiting on family availability or dropping `SWORN_BOND` behind `BROTHER`.
  5. `KinshipBondReconciler` sees both confirmed sibling family evidence (preserved) and raw `SWORN_BOND` evidence, planning repair for the oath with episode-ID verification on ACK.
  6. `SocialLookupProjector` renders both the family fact and active bond on a single partner row.

## Risks & Rollback

- **Accepted risk (D13):** Removing legacy blood labels may leave deceased or absent heroes outside fresh capture without genealogy edges until new evidence arrives.
- **No mixed-protocol runtime:** Protocol v3 rejects v2 clients/servers at handshake before ingestion.
- **Rollback:** Stop sidecar, retain faulty DB for diagnosis, restore previous component binaries and pre-upgrade consistent SQLite backup simultaneously. Do not open a v13 DB with a v12 binary.

## Cross-Repository Order

1. Contract OpenSpec, seam, and open-change supersession notes.
2. Contract v3 DTOs, API dump, and golden fixtures.
3. Server shared evidence diff/coverage engine.
4. Server Room v13 schema and atomic manual `Migration(12, 13)`.
5. Bridge independent 3-slot capture, C# mirror, and protocol v3 handshake.
6. Server `SocialBondReconciler`, `KinshipBondReconciler`/`KinshipRepair`, and `HistoricalRelationSeeder`.
7. Server gameplay, journal legacy decoder, Lookup, Overview, and `smoke.py`.
8. Companion `Dashboard`, full verification suite, and packaged Windows smoke.
