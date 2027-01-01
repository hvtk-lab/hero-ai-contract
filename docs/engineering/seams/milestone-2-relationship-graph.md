# Milestone 2 · 0C Technical Seam (Relationship Graph Foundation)

[Suite roadmap](../../roadmap.md) · [Milestone 2](https://github.com/hvtk-lab/hero-ai-contract/milestone/2) · [Native social snapshots](../technical-designs/0002-native-social-snapshots.md) · [Kinship and lineage](../../architecture/relationships/kinship-and-lineage.md)

Locks the shared wire and storage seam for `#65`–`#69` and `#81` before component work. Update this page only when a Milestone 2 issue changes a shared boundary.

## Baseline in current release

- **Contract (`4.0.0`, protocol v2 pre-`#81`):** `NativeSocialSnapshot` carries collapsed `specialRelations` alongside `mutableBonds`, `scenarioFamily`, and `liveFamily`; `SocialRelationshipDto` carries `specialRole`.
- **Bridge (`main`, pre-`#81`):** `GameMetadataReader` parses `Hero.json` family roles directionally; `SpecialRelationsNormalizer` merges family, sworn, romance and spouse into one scalar map (failing the whole map if any input is unavailable).
- **Server (`main`, Room v12 pre-`#81`):** `special_relations` mixes blood labels and mutable bonds, `relationships.special_role` duplicates roles, `family_evidence_*` exists from v10, `organization_evidence_*` from v11, and `hero_directory` from v12.

## Shared wire pattern

- **Protocol v3 (`#81`, supersedes `specialRelations`, `mutableBonds`, and `specialRole`):**
  - Bump `ContractProtocol.VERSION` and C# `WireProtocol.Version` to `3` across `/ready`, `/api/v1/session/sync`, `smoke.py`, and Workshop readiness checks; reject mismatched handshakes before ingestion.
  - Replace `NativeSocialSnapshot.specialRelations` and `NativeSocialSnapshot.mutableBonds` with `bonds: NativeBondSnapshot?` (`sworn: Set<HeroId>?`, `romance: Map<HeroId, BondType>?`, `spouse: Set<HeroId>?`, `unclassifiedRomance: Set<HeroId>?`). Each slot is independently nullable (`null` = unavailable read, empty collection = confirmed empty) and rejects self-references; `romance` contains only `BELOVED` or `LOVER`, while confirmed unmarried-romantic partners whose subtype cannot be proven (e.g., NPC–NPC, unknown stage, missing partner) go into `unclassifiedRomance` without guessing `LOVER` (D22). Omit `bonds` only when all three slots are unavailable.
  - Retire `SpecialRelationType` from active wire DTOs and domain models. Keep a Server-internal legacy token decoder solely for old journal entries and Room migration `12 → 13`.
  - Replace `SocialRelationshipDto.specialRole` with `bond: BondType?` and directed `familyFacts: List<LookupFactDto>` (oriented A → B, reusing Lookup vocabulary).
  - Keep `scenarioFamily`, `liveFamily`, `unknownRoleCodes`, `playerRelationship`, `outgoingLevels`, `RelationStage`, `RelationLevel`, and world-level `#67` observations (`scenarioClans`, `liveClans`, `playerHousehold`) independent. `BROTHER` as a stage means sworn oath, whereas `BROTHER` in `FamilyEdgeRole` means biological sibling; `SAME_BLOOD` never synthesizes family edges.
- **Completeness invariant:** every slot is independently nullable (`null` = unavailable read, empty set/map = confirmed empty source). Unmapped native role codes stay in an explicit `unknownRoleCodes` map rather than failing decode or fabricating a known role.
- Export anonymized golden fixtures under `fixtures/v1/` covering full three-slot bonds, each missing slot, empty slots, zero scores, and absence of legacy fields so Contract, Bridge and Server test identical JSON.

## Shared storage and boundaries

Separate **directional observations (write/store)** from **canonical lifecycle episodes and derived views (read/reconcile)**:

- **Shared diff/coverage engine (`#81`, D19/D20):** unify `EvidenceCoverageStatus` (`PRESENT`, `EMPTY`, `UNAVAILABLE`) and share the pure Kotlin `EvidenceDiffAccumulator` across Family, Organization, and Bond while keeping separate DAOs, entities, and slot keys; `EvidenceTimeline` serves as the shared rewind test oracle against all three DAOs' SQL.
- **Layer 1 — Directional evidence (stored on write, `LIVE` / `SCENARIO` observations only, never mirrored):**
  - `family_evidence_edges` & `family_evidence_coverage` (`#65`, Room 9 → 10): directed parent/child/sibling edges and unknown role codes.
  - `organization_evidence_edges` & `organization_evidence_coverage` (`#67`, Room 10 → 11): clan membership, headship, player household affiliation, and borrowed retainer service.
  - `bond_evidence_edges` & `bond_evidence_coverage` (`#81`, Room 12 → 13): directed `LIVE` bond observations (`owner_id -> target_id`, `slot: SWORN | ROMANCE | SPOUSE`, `bond_type: SWORN_BOND | BELOVED | LOVER | SPOUSE | ROMANCE_UNCLASSIFIED`, `observed_day`, `ended_day`, `is_reverted`) and per-`(owner_id, source, slot)` coverage resolved by `(observed_day, id)`. `ROMANCE_UNCLASSIFIED` is strictly internal to evidence storage (never exposed on wire, in `social_bonds`, commands, or Lookup). Never write simulation or legacy rows as `LIVE` observations.
- **Layer 2 — Canonical mutable bond lifecycle (`#81`, Room 12 → 13):**
  - `social_bonds`: canonical-pair (`HeroPair.of`) episodes (`hero_a_id`, `hero_b_id`, `bond_type`, `status: ACTIVE | ENDED | UNVERIFIED`, `source: NATIVE | SIMULATION | LEGACY`, `started_day`, `ended_day`, `end_reason: PARTNER_DIED | DIVORCED | SUPERSEDED | REVOKED_KINSHIP`, `native_confirmed_game_day`, `is_reverted`). At most one non-reverted `ACTIVE` episode per canonical pair.
  - `relationships`: keeps metrics, stages, compatibility, interaction day, cooldown, and `is_reverted`; `special_role` is dropped and `special_relations` is retired.
  - `SocialBondReconciler` enforces priority `SPOUSE > BELOVED > LOVER > SWORN_BOND`, bilateral confirmed absence before ending bonds, no `DIVORCED` on priority changes, `UNVERIFIED` mutation protection (ending prior `UNVERIFIED` episode on confirmation/removal so rewind preserves it), and protection of pending repairs, spouses, players, and shared-child romances.
  - Manual `Migration(12, 13)` keeps `9 → 10 → 11 → 12`, drops legacy blood labels from both `special_relations` and `relationships.special_role` without synthesizing family edges, maps score-only bond labels without mutable history to `LEGACY`/`UNVERIFIED`, remaps `_kinship.rowIds` via staging map (persistently invalidating unmappable intents without marking `APPLIED`), checks row counts, invariants, `foreign_key_check`, and `integrity_check`, and rolls back atomically on error.
- **Layer 3 — Derived & bidirectional views (computed on read, deferred reconciliation):**
  - **Kinship graph (`#66`):** traverses Layer 1 directed parent/child/sibling edges (including deceased intermediaries, quarantining cycles/conflicts) to derive grandparent, aunt/uncle, niece/nephew, cousin and full/half/unresolved siblings on demand. Never persist derived kin roles on the wire or in evidence tables.
  - **Shared provenance & curated supplement (`#68`):** `FamilyEvidenceSource` in `hero-ai-contract` defines canonical origins `SCENARIO`, `LIVE`, and `CURATED_HISTORICAL` for Server (`#68`) and Social Lookup (`#69`).
    - `DayTickEvent.scenarioProfile` carries optional `NativeScenarioProfileSnapshot` (verified profile ID, audited build `27142855` catalogue SHA-256 hashes, and loaded runtime anchor family records including deceased/absent anchors outside `heroes`). Loaded runtime anchors must **independently** verify every required link (stored DB rows detect contradictions only; unverified anchors never write to `SCENARIO`).
    - `RevokeRelationCommand` (`SWORN_BOND`/`BELOVED`/`LOVER`, never `SPOUSE`) carries optional directional `RelationLevel?` restoration (capped at `BEST_FRIEND` for extended/curated kin; `null` for direct blood roles at `SAME_BLOOD`). `BridgeAckCommandsRequest.repairResults` carries explicit `BondRepairResult` outcomes (`APPLIED`, `ALREADY_APPLIED`, `SUPERSEDED`, `INCOMPLETE`, `SKIPPED_PROTECTED`), verified against command, pair, role, snapshot, levels, and current active episode(s).
    - **Shared-child policy:** Player bonds remain exempt. `SWORN_BOND` repairs regardless of children. `SPOUSE`/`LOVER`/`BELOVED` preserve on confirmed shared child (`PRESENT`), defer on incomplete/disputed evidence (`UNKNOWN`), and repair `LOVER`/`BELOVED` on verified childlessness (`ABSENT`); native spouse separation stays disabled until verified on Steam with save/reload proof.
  - **Social Lookup & Hero Directory (`#69`):**
    - `GET/POST /api/v1/social/journal` uses dedicated `SocialJournalDto` (`lookup: SocialLookupDto?`, `recentEvents`, `isCrush`, `canMarkCrush`, `crushHeroIds`), leaving `SocialOverviewDto` dedicated to `/api/v1/social/overview` (Dashboard) carrying `bond: BondType?` and directed `familyFacts: List<LookupFactDto>`.
    - `hero_directory` (Room `11 → 12` `@AutoMigration`, campaign-scoped, rewind-aware) persists real world-truth hero names and status; anonymous `placeholder:*` curated intermediaries are never admitted as lookup rows or exposed on the wire.
    - Bridge owns display gender formatting from captured `HeroGender` metadata (neutral fallback when absent) and renders the full-width 6-filter bar (`All · Bonds · Family · Clan · Household · Hostile`) with 10 rows per page and a read-only Details view across both skins and all six locales.

## Issue handoff

| Issue | Writes / extends | Reads | Defers |
|---|---|---|---|
| `#65` | Contract `scenarioFamily`/`liveFamily` + fixture; Bridge `FamilyReader`; Server `family_evidence_edges` + `family_evidence_coverage` (Room 9 → 10) | Raw directed family evidence by owner/target, replay and rewind | Multi-generation traversal, conflict quarantine, clan/service |
| `#66` | Kinship graph resolver & conflict quarantine | `family_evidence_edges` + `family_evidence_coverage` (both directions) | Proposal gates, clan/service, UI lookup |
| `#67` | Contract + Bridge + Server clan/headship/household/retainer observations (same Edges + Coverage pattern) | Dated org/service roles without erasing on missing labels | Kinship traversal, proposal gates, retention |
| `#68` | Action-specific eligibility checks, pending-reply rechecks, `scenarioProfile`, `RevokeRelationCommand` + `BondRepairResult`, NPC-only reconciliation; Server `#68` handoff covers World Context, `ScenarioProofStore`, `GameEventProcessor`, `ReconciliationOrchestrator`, lookup neutral-score fix | `#66` kinship paths + `#67` clan/service + `#81` `social_bonds` + `bond_evidence_*` + child coverage | Player Act Intervention (`#32`), unverified native spouse separation |
| `#69` | Contract `SocialJournalDto` + `SocialLookupDto` + fixture; Server `hero_directory` (Room 11 → 12) + `SocialLookupProjector`; Bridge expanded `ReferencedNames`, gender plumbing, Lookup table/Details UI & Companion 6-locale guide | `#66` + `#67` + `relationships` + `social_bonds` + `hero_directory` at one cutoff snapshot within information boundaries | Unverified native writes, private NPC households, family-tree screen |
| `#81` | Protocol v3 (`NativeBondSnapshot`, retire `SpecialRelationType`, `SocialRelationshipDto.bond` + `familyFacts`), shared `EvidenceCoverageStatus` & diff helper, Room `12 → 13` (`bond_evidence_*`, `social_bonds`, drop `relationships.special_role`), `SocialBondReconciler`, Bridge 3-slot capture | All directed evidence layers + legacy migration inputs | Server `#68` refactor items, `#75` baseline, Server `#67` retention |

## Verification and rollback

- **Automated:** Contract `gradlew apiCheck jvmTest compileKotlinWasmJs` + `node scripts/check-seams.mjs` + `openspec validate separate-family-and-social-bonds --strict`; Server `gradlew test --rerun` (B01–B12, M01–M10, E01–E08, C01–C06, P01–P06, I01–I05, `EXPLAIN QUERY PLAN`, packaged Windows smoke); Bridge `dotnet test` (v3 fixture parity + independent slot reads + handshake mismatch) and plugin builds; Companion `desktopTest compileKotlinWasmJs :guide:jsBrowserDistribution`.
- **In-game:** Nero verifies a supported read-only in-game capture on local Steam saves (old and new, two skins, six locales, Workshop verification) and records build and limits on each issue.
- **Rollback:** Manual `Migration(12, 13)` is atomic (throws on invariant failure). Stop sidecar and create a consistent SQLite backup (backup API or after checkpoint + close, never copying main file alone with live WAL) before upgrading. Roll back by restoring the previous component binaries and pre-upgrade backup simultaneously; never open a v13 DB with a v12 binary.
