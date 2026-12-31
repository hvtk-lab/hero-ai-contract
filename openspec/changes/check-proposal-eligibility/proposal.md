## Why

[Issue #68](https://github.com/hvtk-lab/hero-ai-contract/issues/68) protects players and NPCs from confession, marriage, and sworn-oath proposals ruled out by confirmed biological family ties (including indirect `#66` paths and verified curated Cao genealogy), or deferred by credible disputed ancestry affecting the pair, without treating clan membership alone as a restriction. Currently `MilestoneEligibility` checks only direct roles and misses indirect paths, anonymous curated ancestors, pending-offer withdrawal, and reply-time rechecks.

## What Changes

- Add canonical `FamilyEvidenceSource` (`SCENARIO`, `LIVE`, `CURATED_HISTORICAL`) in `hero-ai-contract` (`src/commonMain`) so Server (`#68`) and future Social Lookup (`#69`) share one origin enum with no wire payload change or Room migration.
- Document the curated historical supplement source and shared enum in [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md).
- Add Server-only vanilla identity verification across all 23 known vanilla scenario IDs and Cao anchor checks, falling back to native-only evidence on mismatch or unknown/modified scenarios.
- Add static, code-versioned `cao-v1` Server catalogue linking Cao Song, Cao Cao, Cao De, Cao Ren, and Cao Chun via two anonymous `placeholder:*` ancestors (4 curated parent links producing 4 cousin pairs and 2 uncle–nephew pairs).
- Add pure Server `ProposalEligibility` policy reusing `FamilyKinshipResolver` with a 2-hop bounded consistent dispute-impact check, separate rules per action (confession, marriage, sworn oath), and clan-membership neutrality.
- Wire cutoff `FamilyEvidenceDao.snapshotAt` through `EventIngestionService` → `SocialDayTickCoordinator` → `MonthlyMajorEventsProcessor`, withdraw stale unresolved offers between monthly runs (transactional `PendingChoiceDao.markResolved` + `PendingCommandDao.markAcked`), and recheck replies in `EventIngestionService`, `ProposalDecisionHandler`, and `LoveRivalDecisionHandler`.
- Add deterministic unit, replay, rewind, isolation, and 23-scenario matrix tests; verify `game-bridge` automated tests and plugin builds (no Bridge runtime change).

## Capabilities

### Modified Capabilities

- `relationship-milestones`: Enforce confirmed `#66` biological family blocks, pair-specific dispute deferral, clan-only neutrality, between-month withdrawal, and reply-time rechecks across confession, marriage, sworn oath, and love-rival routes.
- `family-relationships`: Record shared `FamilyEvidenceSource` provenance (including `CURATED_HISTORICAL`), verified vanilla-only gating, anonymous intermediary boundaries, and pair-specific conflict scoping.

## Impact

Implements `#68` on top of the merged `#65`–`#67` seam in [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md). Keeps `#65`–`#67` changes separate. No wire payload change, no Bridge runtime change, and no Room migration. Defers further curated families, Social Lookup (`#69`), player Act Intervention (`#32`), and new native writes.

| Repository | Operation | Path | Reason |
|---|---|---|---|
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/model/FamilyEvidenceSource.kt` | Share canonical evidence provenance (`SCENARIO`, `LIVE`, `CURATED_HISTORICAL`). |
| hero-ai-contract | Add | `src/commonTest/kotlin/io/github/hvtklab/heroai/contract/social/model/FamilyEvidenceSourceTest.kt` | Verify stable string enum encoding/decoding. |
| hero-ai-contract | Edit | `api/contract.api` | Record additive public Contract API. |
| hero-ai-contract | Edit | `docs/engineering/seams/milestone-2-relationship-graph.md` | Document `CURATED_HISTORICAL` and shared `FamilyEvidenceSource` enum. |
| hero-ai-contract | Edit | `openspec/specs/relationship-milestones/spec.md` | Sync proposal eligibility, withdrawal, and reply-recheck requirements at archive. |
| hero-ai-contract | Edit | `openspec/specs/family-relationships/spec.md` | Sync curated provenance, anonymous intermediary, and conflict-scoping requirements at archive. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/CuratedGenealogyCatalogue.kt` | Static versioned `cao-v1` catalogue with anonymous `placeholder:*` ancestors and validation. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/VanillaCampaignVerifier.kt` | Verify 23 vanilla scenario IDs and Cao anchor links/identities before enabling curated ancestry. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/ProposalEligibility.kt` | Pure eligibility policy with 2-hop bounded consistent dispute-impact check. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/FamilyEvidenceModel.kt` | Reuse shared Contract `FamilyEvidenceSource` via typealias. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MilestoneEligibility.kt` | Integrate prepared family evidence evaluation without losing direct blood checks. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MonthlyMajorEventsProcessor.kt` | Apply proposal policy before prompts, automated bonds, and fallback oaths. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/SocialDayTickCoordinator.kt` | Pass prepared family evidence and withdraw stale offers between monthly ticks. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt` | Load cutoff evidence snapshot, trigger withdrawals, and recheck replies at batch state. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/PlayerDecisionProcessor.kt` | Forward family eligibility state to proposal and love-rival handlers. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/ProposalDecisionHandler.kt` | Guard acceptances against confirmed/disputed prohibited kinship while preserving declines. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/rivalry/LoveRivalDecisionHandler.kt` | Guard suitor/crush outcomes before granting points, success, or bonds. |
| hero-ai-server | Add | `src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/ProposalEligibilityTest.kt` | Unit tests for all `#66` paths, Cao catalogue, verifier, and 2-hop dispute check. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MonthlyMajorEventsProcessorTest.kt` | Verify monthly proposal blocking and clan-only controls. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/PlayerDecisionProcessorTest.kt` | Verify reply race/withdrawal guards. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/ProposalDecisionHandlerTest.kt` | Verify proposal accept/decline guards. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/rivalry/LoveRivalDecisionHandlerTest.kt` | Verify love-rival suitor/crush guards across all branches. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/EventToCommandFlowTest.kt` | End-to-end withdrawal, replay, and fresh-offer tests. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/CampaignIsolationAndRewindTest.kt` | Rewind day 102 → 100 and cross-campaign isolation tests. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/BridgeTimelineTest.kt` | Timeline matrix covering 23 vanilla IDs, unknown, and modified copies. |
