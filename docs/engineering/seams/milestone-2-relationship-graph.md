# Milestone 2 · 0C Technical Seam (Relationship Graph Foundation)

[Suite roadmap](../../roadmap.md) · [Milestone 2](https://github.com/hvtk-lab/hero-ai-contract/milestone/2) · [Native social snapshots](../technical-designs/0002-native-social-snapshots.md) · [Kinship and lineage](../../architecture/relationships/kinship-and-lineage.md)

Locks the shared wire and storage seam for `#65`–`#69` before component work. Update this page only when a Milestone 2 issue changes a shared boundary.

## Baseline in current release

- **Contract (`2.2.0`):** `NativeSocialSnapshot` already carries directed `specialRelations` (`FATHER`, `MOTHER`, `CHILD`, `BROTHER`, `SISTER`, `SWORN_BOND`, `BELOVED`, `LOVER`, `SPOUSE`) with `null` (unavailable) vs. empty map (confirmed empty).
- **Bridge (`1.4.1`):** `GameMetadataReader` parses `Hero.json` family roles directionally; `SpecialRelationsNormalizer` merges family, sworn, romance and spouse into one scalar map (failing the whole map if any input is unavailable).
- **Server (`1.3.0`):** `special_relations` stores directed `(campaign_key, owner_id, partner_id, role, status, source, started_day, ended_day, is_reverted)` with rewind support (`markRevertedAfter`), and `SpecialRelationReconciler` preserves blood-relative rows when `specialRelations` is `null`.

## Shared wire pattern

- Keep legacy `specialRelations` intact and binary-compatible for existing readers and mutable-bond reconciliation.
- Add independent optional source snapshots on `NativeSocialSnapshot` for per-hero family evidence (`scenarioFamily` and `liveFamily` as `NativeFamilySnapshot`), and independent optional world-level observations on `DayTickEvent` for `#67` (`scenarioClans`, `liveClans`, and `playerHousehold`) so full clan rosters (including `Not Appeared` members) are not duplicated per hero.
- **Completeness invariant:** every slot is independently nullable (`null` = unavailable read, empty set/map = confirmed empty source). Unmapped native role codes stay in an explicit `unknownRoleCodes` map rather than failing decode or fabricating a known role.
- Export one shared anonymized golden fixture under `fixtures/v1/` per additive payload change so Contract, Bridge and Server test identical JSON.

## Shared storage and boundaries

Separate **directional observations (write/store)** from **bidirectional or traversed views (read/derive)**:

- **Layer 1 — Directional evidence (stored on write, never mirrored):**
  - `family_evidence_edges`: normalized directed rows `(campaign_key, owner_id, target_id, role / unknown_code, source, observed_day, is_reverted)`, indexed on both `owner_id` and `target_id` so multi-generation queries work in SQL without decoding whole-campaign JSON blobs.
  - `family_evidence_coverage`: per-`(campaign_key, owner_id, source, slot, observed_day)` status (`PRESENT`, `EMPTY`, `UNAVAILABLE`, `is_reverted`) so a failed read (`UNAVAILABLE`) never erases earlier edges while a confirmed empty read (`EMPTY`) remains distinguishable.
  - `#67` reuses the same **Edges + Coverage** pattern in `organization_evidence_edges` and `organization_evidence_coverage` (Room `10 → 11`) for clan membership, headship, player household affiliation, and temporary borrowed retainer service, read atomically via `@Transaction` cutoff snapshots.
- **Layer 2 — Derived & bidirectional views (computed on read, deferred reconciliation):**
  - **Kinship graph (`#66`):** traverses Layer 1 directed parent/child/sibling edges (including deceased intermediaries, quarantining cycles/conflicts) to derive grandparent, aunt/uncle, niece/nephew, cousin and full/half/unresolved siblings on demand. Never persist derived kin roles on the wire or in evidence tables.
  - **Shared provenance & curated supplement (`#68`):** `FamilyEvidenceSource` in `hero-ai-contract` (`src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/model/FamilyEvidenceSource.kt`) defines canonical origins `SCENARIO`, `LIVE`, and `CURATED_HISTORICAL` for Server (`#68`) and future Social Lookup (`#69`).
    - `DayTickEvent.scenarioProfile` carries optional `NativeScenarioProfileSnapshot` (verified profile ID, audited build `27142855` catalogue SHA-256 hashes, and loaded runtime anchor family records including deceased/absent anchors outside `heroes`). Loaded runtime anchors must **independently** verify every required link (stored DB rows detect contradictions only; unverified anchors never write to `SCENARIO`).
    - `NativeSocialSnapshot.mutableBonds` carries optional per-partner `Set<BondType>` observed directly from native dicts/lists so a blood role in `specialRelations` never hides a simultaneous `SWORN_BOND` or `SPOUSE`.
    - `RevokeRelationCommand` (`SWORN_BOND`/`BELOVED`/`LOVER`, never `SPOUSE`) carries optional directional `RelationLevel?` restoration (capped at `BEST_FRIEND` for extended/curated kin; `null` for direct blood roles at `SAME_BLOOD`). `BridgeAckCommandsRequest.repairResults` carries explicit `BondRepairResult` outcomes (`APPLIED`, `ALREADY_APPLIED`, `SUPERSEDED`, `INCOMPLETE`, `SKIPPED_PROTECTED`).
    - **Shared-child policy (supersedes blanket `D3 = A` spouse protection):** Player bonds remain exempt. `SWORN_BOND` repairs regardless of children. `SPOUSE`/`LOVER`/`BELOVED` preserve on confirmed shared child (`PRESENT`), defer on incomplete/disputed evidence (`UNKNOWN`), and repair `LOVER`/`BELOVED` on verified childlessness (`ABSENT`); native spouse separation stays disabled until verified on Steam with save/reload proof.
  - **Repair evidence (#68).** Bridge supplies one repair ID across ticks in the same loaded world. Server echoes it so delayed delivery can cross days. Reload and rewind invalidate the ID. [The runtime delta](../../../openspec/changes/check-proposal-eligibility/specs/native-social-observations/spec.md) defines refusal, retry and stale delivery. Only verified application or independently confirmed local absence can end the targeted rows.
  - **Mutable bidirectional bonds:** `SPOUSE`, `SWORN_BOND`, `BELOVED`, `LOVER` remain in `special_relations` under `SpecialRelationReconciler`; pending `#68` kinship repairs are protected from ordinary `DIVORCED` endings and finalize as `REVOKED_KINSHIP`.
  - **Social Lookup & Hero Directory (`#69`):**
    - `GET/POST /api/v1/social/journal` switches cleanly to dedicated `SocialJournalDto` (`lookup: SocialLookupDto?`, `recentEvents`, `isCrush`, `crushHeroIds`), leaving `SocialOverviewDto` dedicated to `/api/v1/social/overview` (Dashboard) without carrying dual legacy relationship paths on `/journal` or in Bridge Lookup.
    - `SocialLookupDto` carries ordered `SocialLookupRowDto` entries (each with `partner`, `partnerStatus: ACTIVE | DECEASED | NOT_IN_PLAY`, nullable `score: SocialLookupScoreDto?` distinguishing unavailable `null` from measured `0`, Server-resolved `filters`, and ordered distinct `facts: List<LookupFactDto>` reusing `FamilyEvidenceSource` plus `LookupFactStatus`) and top-level `coverageNotices`.
    - Server persists real world-truth hero names and status (`hero_directory`, Room `11 → 12` `@AutoMigration`, campaign-scoped, updated on `DayTickEvent` from `heroes`, `referencedHeroNames`, and `deceasedHeroIds`, with rewind support) while Bridge expands `ReferencedNames` to cover real heroes referenced in family, clan, and household snapshots. Anonymous `placeholder:*` curated intermediaries are never admitted as lookup rows or exposed on the wire.
    - Bridge owns display gender formatting from captured `HeroGender` metadata (neutral fallback when absent) and renders the full-width 6-filter bar (`All · Bonds · Family · Clan · Household · Hostile`) with 10 rows per page and a read-only Details view across both skins and all six locales.

## Issue handoff

| Issue | Writes / extends | Reads | Defers |
|---|---|---|---|
| `#65` | Contract `scenarioFamily`/`liveFamily` + fixture; Bridge `FamilyReader`; Server `family_evidence_edges` + `family_evidence_coverage` (Room 9 → 10) | Raw directed family evidence by owner/target, replay and rewind | Multi-generation traversal, conflict quarantine, clan/service |
| `#66` | Kinship graph resolver & conflict quarantine | `family_evidence_edges` + `family_evidence_coverage` (both directions) | Proposal gates, clan/service, UI lookup |
| `#67` | Contract + Bridge + Server clan/headship/household/retainer observations (same Edges + Coverage pattern) | Dated org/service roles without erasing on missing labels | Kinship traversal, proposal gates |
| `#68` | Action-specific eligibility checks, pending-reply rechecks, `scenarioProfile`, `mutableBonds`, `RevokeRelationCommand` + `BondRepairResult`, NPC-only reconciliation | `#66` kinship paths + `#67` clan/service + `special_relations` + child coverage | Player Act Intervention (`#32`), unverified native spouse separation |
| `#69` | Contract `SocialJournalDto` + `SocialLookupDto` + fixture; Server `hero_directory` (Room 11 → 12) + `SocialLookupProjector`; Bridge expanded `ReferencedNames`, gender plumbing, Lookup table/Details UI & Companion 6-locale guide | `#66` + `#67` + `relationships` + `special_relations` + `hero_directory` at one cutoff snapshot within information boundaries | Unverified native writes, private NPC households, family-tree screen |

## Verification and rollback

- **Automated:** Contract `gradlew apiCheck jvmTest compileKotlinWasmJs` + `node scripts/check-seams.mjs`; Server `gradlew test` (upgrade 9 → 10, duplicate delivery, campaign isolation, reload and rewind); Bridge `dotnet test` (golden fixture parity + isolated slot reads) and plugin builds.
- **In-game:** Nero verifies a supported read-only in-game capture on a local Steam save (both parent/child directions, maternal control, sworn vs. sibling) and records build and limits on each issue.
- **Rollback:** Room schema changes are additive (`@AutoMigration`); back up `memory.db` before upgrading and restore the previous component set + backup to roll back. No native relationship writes.
