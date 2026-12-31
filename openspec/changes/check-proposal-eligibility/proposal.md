## Why

[Issue #68](https://github.com/hvtk-lab/hero-ai-contract/issues/68) protects players and NPCs from confession, marriage, and sworn-oath proposals ruled out by confirmed biological family ties (including indirect `#66` paths and verified curated Cao genealogy), or deferred by credible disputed ancestry affecting the pair, without treating clan membership alone as a restriction. Follow-up review of `feat/68-proposal-eligibility` (`3d7910b` / `6b55d69` / `404778b`) reproduced R1, R2, R4, and R5 and identified R3 and R6 in NPC kinship bond reconciliation.

## What Changes

- Add canonical `FamilyEvidenceSource` (`SCENARIO`, `LIVE`, `CURATED_HISTORICAL`) in `hero-ai-contract` (`src/commonMain`) so Server (`#68`) and future Social Lookup (`#69`) share one origin enum.
- Add optional `DayTickEvent.scenarioProfile` (`NativeScenarioProfileSnapshot`) carrying audited build `27142855` catalogue SHA-256 hashes and loaded runtime Cao anchor family snapshots (including deceased anchors outside `heroes`), verified **independently** of stored DB rows (R2).
- Add optional `NativeSocialSnapshot.mutableBonds` (`Map<HeroId, Set<BondType>>?`) so blood roles in `specialRelations` never hide simultaneous `SWORN_BOND`, `BELOVED`, `LOVER`, or `SPOUSE` bonds (R4).
- Add `RevokeRelationCommand` (`SWORN_BOND`/`BELOVED`/`LOVER`, never `SPOUSE`) with optional directional `RelationLevel?` restoration, plus optional `BridgeAckCommandsRequest.repairResults` (`List<BondRepairResult>?`) carrying explicit Bridge verification outcomes (`APPLIED`, `ALREADY_APPLIED`, `SUPERSEDED`, `INCOMPLETE`, `SKIPPED_PROTECTED`) so transport ack alone never establishes repair completion (R3).
- Update `docs/engineering/seams/milestone-2-relationship-graph.md` for `CURATED_HISTORICAL`, `scenarioProfile`, `mutableBonds`, `RevokeRelationCommand`, `BondRepairResult`, and the shared-child policy (which supersedes blanket `D3 = A` spouse protection while keeping unsupported native spouse separation disabled).
- Fix Server reconciliation (R1, R4, R5, R6) and Bridge verification/capture (R2, R3, R4) with regression tests T01–T18.
- Native writes remain strictly limited to verified repair of existing incompatible NPC-to-NPC non-spouse bonds (no player revocation, no unverified spouse separation, no new native hero creation).

## Capabilities

### Modified Capabilities

- `relationship-milestones`: Enforce confirmed `#66` biological blocks, pair-specific dispute deferral, clan-only neutrality, between-month withdrawal, reply-time rechecks with scoped profile retention (R6), safe NPC reconciliation (R1, R4, R5), and the shared-child policy (T01–T03, T06–T18).
- `family-relationships`: Record shared `FamilyEvidenceSource` provenance, require independent loaded runtime verification (R2), define shared-child `PRESENT`/`ABSENT`/`UNKNOWN` status (T15–T17), and preserve anonymous intermediary boundaries.
- `native-social-observations`: Carry independent `mutableBonds` observations alongside `specialRelations` and explicit `BondRepairResult` verification statuses while preserving legacy decoding, explicit zero, empty, and unavailable distinctions (T06, T10, T12, T18).

## Impact

Implements `#68` on top of `#65`–`#67` in [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md). No Room migration is required in `#68`. Defers catalogue-version DB pinning (F5), additional curated families, Social Lookup (`#69`), player Act Intervention (`#32`), and unverified native spouse separation.

| Repository | Operation | Path | Reason |
|---|---|---|---|
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/model/FamilyEvidenceSource.kt` | Shared provenance (`SCENARIO`, `LIVE`, `CURATED_HISTORICAL`). |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeScenarioProfileSnapshot.kt` | Optional runtime profile ID, catalogue hashes, and anchor families. |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeSocialSnapshot.kt` | Add optional `mutableBonds` independent of `specialRelations` (R4). |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/event/DayTickEvent.kt` | Carry optional `scenarioProfile`. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/command/RevokeRelationCommand.kt` | Non-`SPOUSE` NPC kinship revocation with optional friendship levels. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/command/BondRepairStatus.kt` | Explicit repair verification outcomes (R3). |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/command/BondRepairResult.kt` | Per-command verified repair outcome payload (R3). |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/command/BridgeAckCommandsRequest.kt` | Carry optional `repairResults` alongside acked command IDs (R3). |
| hero-ai-contract | Edit | `api/contract.api` | Record additive public Contract API. |
| hero-ai-contract | Edit | `fixtures/v1/proposal-eligibility-replay.json` | Golden fixture for `scenarioProfile` and `mutableBonds`. |
| hero-ai-contract | Edit | `fixtures/v1/revoke-relation-command.json` | Golden fixture for `RevokeRelationCommand`. |
| hero-ai-contract | Add | `fixtures/v1/bond-repair-ack.json` | Golden fixture for `BridgeAckCommandsRequest.repairResults`. |
| hero-ai-contract | Edit | `docs/engineering/seams/milestone-2-relationship-graph.md` | Align `#68` seam, wire additions, and repair/child policy. |
| hero-ai-contract | Edit | `openspec/specs/relationship-milestones/spec.md` | Sync at archive. |
| hero-ai-contract | Edit | `openspec/specs/family-relationships/spec.md` | Sync at archive. |
| hero-ai-contract | Edit | `openspec/specs/native-social-observations/spec.md` | Sync at archive. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/NativeSocialWire.cs` | Mirror `NativeScenarioProfileSnapshot` and `MutableBonds`. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/EventWire.cs` | Mirror `DayTick.ScenarioProfile`. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/CommandWire.cs` | Mirror `RevokeRelation`, `BondRepairStatus`, `BondRepairResult`, `CommandAck.RepairResults`. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/WireJson.cs` | Register `"revoke_relation"` discriminator. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Capture/GameMetadataReader.cs` | Hash installed `Hero.json`, `GameStoryHero.json`, `GentryInfo.json`. |
| game-bridge | Add | `src/Hvtk.Bridge.Plugin/Capture/ScenarioProfileCapture.cs` | Capture loaded runtime Cao anchor families incl. deceased heroes. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/Bonds/SpecialRelationsNormalizer.cs` | Enforce `kinship > SPOUSE > BELOVED > LOVER > SWORN_BOND` + keep `mutableBonds` separate. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/Bonds/BondInterop.cs` | Capture `mutableBonds`, verify both directions without swallowing failures, strict spouse/player guards. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/World/NativeRelationCodes.cs` | Add positive friendship restoration code map (1–4). |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/World/WorldInterop.cs` | Return verified `BondRepairResult` from `RevokeBond`; never write levels on skipped removal. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Commands/CommandExecutor.cs` | Enforce guards, handle `BondRepairStatus` outcomes without false ack. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Lifecycle/WorldLifecycleCoordinator.cs` | Attach `scenarioProfile` on `DayTick`. |
| game-bridge | Edit | `tests/Hvtk.Bridge.Tests/Wire/WireTests.cs` | Round-trip T18 fixtures including `mutableBonds` and `bond-repair-ack.json`. |
| game-bridge | Add | `tests/Hvtk.Bridge.Tests/Interop/ScenarioProfileCaptureTests.cs` | Verify hash gating and deceased anchor capture. |
| game-bridge | Edit | `tests/Hvtk.Bridge.Tests/Interop/SpecialRelationsNormalizerTests.cs` | Test kinship priority and friendship code map. |
| game-bridge | Add | `tests/Hvtk.Bridge.Tests/Interop/BondRepairGuardTests.cs` | Test T06–T08 protected/partial/duplicate repair outcomes. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/CuratedGenealogyCatalogue.kt` | Static versioned `cao-v1` catalogue (`placeholder:*`). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/VanillaCampaignVerifier.kt` | Independently verify loaded runtime anchors (R2). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/ProposalEligibility.kt` | Reuse shared `PreparedFamilyGraph` + compute `SharedChildStatus`. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/FamilyKinshipResolver.kt` | Shared `PreparedFamilyGraph` and graph-derived direct role lookup (R4). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/Relationship.kt` | Shared friendship restoration & capped-level rule (R5). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/SpecialRelationLifecycle.kt` | Add `REVOKED_KINSHIP`. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/FamilyEvidenceRecorder.kt` | Keep runtime anchors separate from static `SCENARIO` evidence (R2). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/KinshipBondReconciler.kt` | Persisted row IDs, graph-derived direct roles, `SharedChildStatus` gate, capped friendship (R1, R4, R5). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SpecialRelationReconciler.kt` | Protect pending kinship repairs from ordinary `DIVORCED` path (R1). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt` | Seed before repair, persist before reconcile, retain scoped proof for standalone replies (R1, R6). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/CommandQueueService.kt` | Record/validate explicit `BondRepairResult` completions (R3). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SocialOverviewService.kt` | Apply shared capped friendship level for extended-kin pairs (R5). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt` | Invalidate cached session/campaign profile proof on rewind/switch (R6). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/HeroAiApplication.kt` | Wire `familyEvidenceDao` into `SocialOverviewService`. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/KinshipBondReconcilerTest.kt` | T01–T03, T09–T12, T15–T17. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/EventToCommandFlowTest.kt` | T01–T03, T13–T14 end-to-end replay, standalone reply, rewind. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/BridgeTimelineTest.kt` | T04–T05, T14 timeline verification. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/SocialOverviewServiceTest.kt` | T11–T12 lookup level parity vs unrelated `BONDED` control. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/CampaignIsolationAndRewindTest.kt` | T02, T14 isolation and rewind. |
| hero-ai-server | Edit | `src/test/kotlin/io/github/hvtklab/heroai/server/service/CommandAckQueueTest.kt` | T07–T08 explicit repair result ack handling. |
