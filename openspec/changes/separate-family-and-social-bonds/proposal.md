## Why

[Issue #81](https://github.com/hvtk-lab/hero-ai-contract/issues/81) separates biological family evidence from mutable social bond lifecycle across Contract, Bridge, Server, Room, and Companion before [Server #68](https://github.com/hvtk-lab/hero-ai-server/issues/68) and the Milestone 2 release. Two function-level bugs were reproduced on the pre-#81 baseline:

1. `HistoricalRelationSeeder` assigns `FATHER` vs. `CHILD` onto the canonical pair depending on roster order `[A, B]` vs. `[B, A]`.
2. `SpecialRelationReconciler` + `MilestoneEligibility` drop `SPOUSE` evidence when scalar `specialRelations` is `null` while `mutableBonds` reports `SPOUSE`, and collapse competing bonds (`BROTHER` vs. `SWORN_BOND`, `BELOVED` vs. `SWORN_BOND`).

## What Changes

- **Protocol v3 breaking wire cutover (D11, D13, D17):**
  - Replace `NativeSocialSnapshot.specialRelations` and `NativeSocialSnapshot.mutableBonds` with `bonds: NativeBondSnapshot?` (`sworn: Set<HeroId>?`, `romance: Map<HeroId, BondType>?`, `spouse: Set<HeroId>?`) with independent completeness per slot.
  - Retire `SpecialRelationType` from active wire DTOs and domain models. Keep a Server-internal legacy decoder solely for old journal event tokens and migration payloads.
  - Replace `SocialRelationshipDto.specialRole` with `bond: BondType?` and directed `familyFacts: List<LookupFactDto>` (A → B, reusing Lookup vocabulary).
  - Bump `ContractProtocol.VERSION` and C# `WireProtocol.Version` to `3`, enforcing handshake parity in `/ready`, `/api/v1/session/sync`, `smoke.py`, and Workshop readiness checks.
  - Keep `scenarioFamily`, `liveFamily`, `unknownRoleCodes`, `playerRelationship`, `outgoingLevels`, `RelationStage`, and `RelationLevel` independent.
- **Shared Evidence Diff & Coverage Engine (D19, D20):**
  - Unify `FamilyCoverageStatus` and `OrganizationCoverageStatus` into one `EvidenceCoverageStatus` (`PRESENT`, `EMPTY`, `UNAVAILABLE`).
  - Extract a pure Kotlin diff, coverage, and rewind helper reused by Family, Organization, and Bond recorders while keeping separate DAOs, entities, and slot keys.
- **Room v13 Schema & Atomic Manual Migration `12 → 13` (D15, D16, D18, D21):**
  - Add `bond_evidence_edges` (directed observations, `LIVE` only), `bond_evidence_coverage`, and `social_bonds` (canonical-pair episodes with `ACTIVE`, `ENDED`, `UNVERIFIED`, source `NATIVE | SIMULATION | LEGACY`, end reasons `PARTNER_DIED | DIVORCED | SUPERSEDED | REVOKED_KINSHIP`).
  - Drop `relationships.special_role` and retire `special_relations`, keeping `relationships` for metrics, stages, compatibility, and cooldowns.
  - Drop legacy blood labels from both `special_relations` and `relationships.special_role` without synthesizing family edges (accepted risk: deceased/absent heroes outside fresh capture may lose legacy genealogy until captured again).
  - Convert score-only bond labels without mutable history into `LEGACY` / `UNVERIFIED`.
  - Remap `_kinship.rowIds` in `pending_commands` through a staging episode map and persistently invalidate unmappable intents without marking them `APPLIED`.
- **Social Bond Reconciliation & Gameplay Alignment (D12):**
  - Replace `SpecialRelationReconciler` with `SocialBondReconciler` enforcing priority `SPOUSE > BELOVED > LOVER > SWORN_BOND`, bilateral confirmed absence before ending bonds, protection of pending repairs/spouse/player/shared-child, and non-revival of `UNVERIFIED` history on rewind.
  - Update `HistoricalRelationSeeder`, `KinshipBondReconciler`, `KinshipRepair`, `Relationship`, gameplay handlers, `SocialLookupProjector`, `SocialOverviewService`, and Companion `Dashboard`.
  - Remove `SpecialRelationsNormalizer` in Bridge; capture `sworn`, `romance`, and `spouse` independently once per capture.

### Non-goals

- Server `#68` refactor items (World Context transaction loader, `ScenarioProofStore`, `GameEventProcessor` rename, `ReconciliationOrchestrator`, lookup SQL neutral-score fix, `freshPendingBondPairs` cleanup, ghost-bond reproducer, diagnostics histogram). Those remain in the handoff for Server `#68`.
- `#75` one-time baseline transfer and Server `#67` retention.
- `#32` Player Act Intervention, `#71`, unverified native spouse separation, or publishing/tagging packages prior to human push approval.

## Capabilities

### Modified Capabilities

- `native-social-observations`: Replace `specialRelations`/`mutableBonds` with `NativeBondSnapshot` (`sworn`, `romance`, `spouse`), bump protocol to v3, retire `SpecialRelationType` from active wire, and define `SocialRelationshipDto.bond` + directed `familyFacts`.
- `family-relationships`: Remove legacy blood labels from bond tables and `relationships`, keep family evidence independent, and prevent `BROTHER`/`SAME_BLOOD` stages from fabricating kinship edges.
- `personal-relationships`: Record canonical social bond episodes (`ACTIVE`, `ENDED`, `UNVERIFIED`), enforce priority `SPOUSE > BELOVED > LOVER > SWORN_BOND`, require bilateral absence to end bonds, and preserve legacy journal token decoding.

## Impact

Implements [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) protocol v3 cutover. Supersedes scalar `specialRelations`, `mutableBonds`, and `specialRole` sections of open changes `preserve-directed-family-evidence`, `resolve-family-kinship-paths`, `record-clan-and-household-service`, `check-proposal-eligibility`, and `show-family-and-service-in-lookup` (decision history retained in each change).

| Repository | Operation | Path | Reason |
|---|---|---|---|
| hero-ai-contract | Add | `openspec/changes/separate-family-and-social-bonds/**` | OpenSpec proposal, design, deltas, and tasks for `#81`. |
| hero-ai-contract | Edit | `docs/engineering/seams/milestone-2-relationship-graph.md` | Lock protocol v3 wire and Room v13 storage seam before code cutover. |
| hero-ai-contract | Edit | `openspec/changes/*/proposal.md` (`#65`–`#69`) | Record which `specialRelations` / `mutableBonds` / `specialRole` clauses `#81` supersedes. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeBondSnapshot.kt` | Independent `sworn`, `romance`, `spouse` slot snapshot. |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeSocialSnapshot.kt` | Replace `specialRelations`/`mutableBonds` with `bonds`. |
| hero-ai-contract | Retire | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/model/SpecialRelationType.kt` | Remove retired mixed blood/bond enum from active wire and domain. |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/model/BondType.kt` | Drop `toSpecialRelationType()`. |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/overview/SocialRelationshipDto.kt` | Replace `specialRole` with `bond` + directed `familyFacts`. |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/session/ContractProtocol.kt` | Bump protocol version to `3`. |
| hero-ai-contract | Edit | `api/contract.api` | Update public API baseline for v3. |
| hero-ai-contract | Edit | `fixtures/v1/*.json` | Regenerate golden fixtures with v3 payloads and no legacy fields. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/service/EvidenceDiff.kt` | Shared pure Kotlin diff/coverage helper (D19, D20). |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/SocialBondLifecycle.kt` | `EvidenceCoverageStatus`, bond slot/source/status/end-reason enums, legacy token decoder. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/BondEvidence*.kt`, `SocialBondEntity.kt` | Room v13 bond evidence and lifecycle tables. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/BondEvidenceDao.kt`, `SocialBondDao.kt` | Room v13 DAOs with rewind and invariant helpers. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/Migration12To13.kt` | Atomic manual Room `12 → 13` migration and invariant checks. |
| hero-ai-server | Retire | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/SpecialRelationEntity.kt`, `dao/SpecialRelationDao.kt` | Superseded by `bond_evidence_*` and `social_bonds`. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/HeroAiDatabase.kt` | Room v13, manual `Migration(12, 13)`, drop `relationships.special_role`. |
| hero-ai-server | Add | `schemas/io.github.hvtklab.heroai.server.infra.database.HeroAiDatabase/13.json` | Exported Room v13 schema. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/service/BondEvidenceRecorder.kt`, `SocialBondReconciler.kt` | Directed bond evidence recording and canonical-pair lifecycle reconciliation. |
| hero-ai-server | Retire | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SpecialRelationReconciler.kt` | Superseded by `SocialBondReconciler`. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/*.kt`, `domain/social/**/*.kt`, `scripts/smoke.py` | Cut over all consumers to separated Family and Bond + protocol v3. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/*.cs`, `release/SidecarReadinessCheck.ps1` | Mirror v3 DTOs and `WireProtocol.Version = 3`; remove `SpecialRelationType`. |
| game-bridge | Retire | `src/Hvtk.Bridge.Plugin/Interop/Bonds/SpecialRelationsNormalizer.cs` | Replaced by independent slot capture in `BondInterop`. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/**/*.cs`, `src/Hvtk.Social.UI/**/*.cs`, `tests/Hvtk.Bridge.Tests/**/*.cs` | Independent 3-slot bond capture, remove `SpecialRelationType`, v3 fixture parity. |
| game-companion | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/dashboard/Dashboard.kt` | Render `bond` and `familyFacts` cleanly. |
