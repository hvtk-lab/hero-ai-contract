## Context

Accepted decisions D1–D23 lock the separation of biological family evidence and mutable social bond lifecycle for `#81` (with D1–D10 framing the subsequent Server `#68` boundary, and D22/D23 closing review findings F1–F9). Prior wire protocol v2 carried a collapsed `specialRelations` scalar map alongside `mutableBonds`, and Room v12 stored mixed blood/bond rows in `special_relations` plus `relationships.special_role`.

See [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) for the suite-wide boundary.

## Decisions

1. **Independent three-slot wire (`NativeBondSnapshot`, D11, D17, D22):**
   - `sworn: Set<HeroId>?`, `romance: Map<HeroId, BondType>?` (`BELOVED` or `LOVER` only), `spouse: Set<HeroId>?`, and optional `unclassifiedRomance: Set<HeroId>? = null`.
   - `null` means unavailable (never serializes as empty); empty collection confirms absence.
   - Bridge reads each source once per capture; `unclassifiedRomance` carries partners confirmed in the unmarried romance source whose subtype (`BELOVED` vs `LOVER`) cannot be proven from native stage (including NPC–NPC pairs, unknown stage codes, or missing partner records) without guessing `LOVER`, turning them into `EMPTY`, or discarding other already-classified partners in `romance`. Mark `romance = null` only when `romanticIds` or `spouseIds` itself is unavailable. Omit `bonds` only when all three slots are unavailable.
   - Alternatives considered: keeping `specialRelations` alongside `bonds` (rejected: reintroduces mixed-source ambiguity and dual paths); collapsing NPC–NPC romance to `LOVER` (rejected by D22).

2. **Retire `SpecialRelationType` from active wire and domain (D11, D13):**
   - `SocialRelationshipDto` carries `bond: BondType?` and directed `familyFacts: List<LookupFactDto>` (A → B, Lookup vocabulary).
   - Server retains a private legacy token decoder solely for historical journal entries and Room migration `12 → 13`.

3. **Shared pure Kotlin evidence diff & coverage (D19, D20, F9):**
   - Single `EvidenceCoverageStatus` (`PRESENT`, `EMPTY`, `UNAVAILABLE`) shared across Family, Organization, and Bond.
   - `EvidenceDiffAccumulator` stays in production `src/main` while keeping domain-specific DAOs, entities, and slot keys separate.
   - `EvidenceTimeline` moves to `src/test` as the shared reference oracle verified against all three DAOs' rewind SQL (replacing unused production helper code with shared invariant tests — approved D20 refinement).

4. **Room v13 three-table bond store + clean `relationships` (D15, D16, D18, D21, D23):**
   - `bond_evidence_edges`: directed `LIVE` observations only (`owner_id -> target_id`, `slot`, `bond_type`, `observed_day`, `ended_day`, `is_reverted`).
   - `bond_evidence_coverage`: per-`(campaign_key, owner_id, source, slot)` status transitions; latest resolved by `(observed_day, id)`.
   - `social_bonds`: canonical-pair (`HeroPair.of`) lifecycle episodes (`ACTIVE`, `ENDED`, `UNVERIFIED`, source `NATIVE | SIMULATION | LEGACY`, end reasons `PARTNER_DIED | DIVORCED | SUPERSEDED | REVOKED_KINSHIP`, nullable `native_confirmed_game_day` for D23).
   - Invariant: at most one non-reverted `ACTIVE` episode per `(campaign_key, hero_a_id, hero_b_id)`, enforced at migration (interval sweep-line over `[start, end)`), DAO transaction/reopen, and DB constraint/index level.
   - Rewind reverts rows started/observed after cutoff **before** reopening episodes ended after cutoff, clears `native_confirmed_game_day` when greater than cutoff, and restores `LEGACY` rows only to `UNVERIFIED`.

5. **Atomic manual migration `12 → 13`:**
   - Preserves `9 → 10 → 11 → 12` `@AutoMigration` chain and adds manual `Migration(12, 13)` with explicit column copies (no `SELECT *`).
   - Drops legacy blood labels from both `special_relations` and `relationships.special_role`; never fabricates family edges.
   - Picks latest non-reverted `relationships` snapshot **before** filtering bond labels so future snapshots never leak after rewind, and inserts `LEGACY`/`UNVERIFIED` only when the pair has no mutable history on that branch.
   - Remaps `_kinship.rowIds` in `pending_commands` (pending, reopenable acked, and `_refused`) via a staging map; persistently invalidates unmappable intents (`is_reverted = 1`, `acked = 1`, `applied_game_day = NULL`, `_invalidated = true`) without marking them `APPLIED`.
   - Runs row-count, active-uniqueness, validity, dangling-repair, `PRAGMA foreign_key_check`, and `PRAGMA integrity_check` assertions before swapping tables; throws to roll back on any unsafe condition.

6. **Canonical reconciliation (`SocialBondReconciler`, D12, D22, D23, F2–F6):**
   - Priority among competing complete claims: `SPOUSE > BELOVED > LOVER > SWORN_BOND`.
   - Priority transitions close the superseded episode without emitting `DIVORCED`.
   - Freshness uses the **current tick's** snapshot to determine owner presence, readable slots, and fresh positive claims; retained historical edges never resurrect a revoked bond (F2), and stale `EMPTY` coverage from an absent/unreadable owner never triggers `DIVORCED` (F3).
   - Downgrading any protected episode (including `ACTIVE BELOVED`/`LOVER` and `UNVERIFIED` rows of any type) requires confirmed bilateral absence of that episode's bond slot(s) (F4).
   - `UNVERIFIED` episodes block conflicting mutations in both reply handling (F5) and `planSimulationBond`/enqueue guards, are never surfaced as native confirmation, and when confirmed/removed on complete reads end cleanly before opening any verified episode so rewind preserves prior `UNVERIFIED` state.
   - Monthly decay loads `social_bonds` (`ACTIVE` and `UNVERIFIED`) independently of `tick.hasRoster` so spouses, oaths, `UNVERIFIED`, and pending repairs never decay on empty-roster ticks (F6).
   - `SIMULATION` episodes record their first `native_confirmed_game_day` once when native confirms the exact bond subtype (never from `unclassifiedRomance` or ACK alone); pending commands still protect them, and bilateral absence may end them only after confirmation (D23, F8).
   - **R1–R4 refinements:** A shared pure ROMANCE interpreter (`observeRomanceToward`) separates "romance present" from "subtype known" across recorder (`ROMANCE_UNCLASSIFIED` internal evidence token), eligibility, outgoing cleanup, player sync, reply/crush guards, and kinship repair; `KinshipBondReconciler` and Bridge `BondRepairVerifier.CheckSnapshotRoles` defer romantic repairs when only `unclassifiedRomance` is observed; explicit bilateral subtype transitions (`BELOVED ↔ LOVER`) supersede cleanly without `DIVORCED` while disagreeing claims keep priority; `unclassifiedRomance` protection is scoped strictly to the `ROMANCE` slot so `SWORN_BOND` and `SPOUSE` evaluate their own slots independently.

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
