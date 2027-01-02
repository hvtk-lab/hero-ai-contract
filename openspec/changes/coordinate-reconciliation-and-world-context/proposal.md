## Why

[Server #68](https://github.com/hvtk-lab/hero-ai-server/issues/68) needs one transaction-scoped interpretation of relationship evidence and explicit ordering between reconciliation stages. The [Milestone 2 technical seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) and [Contract #81](https://github.com/hvtk-lab/hero-ai-contract/issues/81) define the existing wire and behavior baseline.

## What Changes

- Expose a directed pair query over current campaign evidence and project it through the existing viewer rules. Preserve measured zero on rows that qualify for display.
- Sequence DayTick reconciliation before simulation and publish scenario proof and mutation audit at the commit boundary. Replay of the active epoch preserves its committed proof.
- Share the current native bond interpretation between runtime and regression fixtures (R5). Verify old behavior and measure the cost at 600 and 1,200 heroes.
- Keep evidence and pair memoization transaction-local. Protocol v3, Room v13 and command semantics stay stable. Retention, baseline transfer optimization, and new gameplay are outside this change.

## Capabilities

### Modified Capabilities

- `personal-relationships` for transaction ordering, scenario proof, and directed scores in Lookup.

## Impact

In `hero-ai-contract`, edit `docs/engineering/seams/milestone-2-relationship-graph.md` to describe the Server boundaries. Edit `openspec/specs/personal-relationships/spec.md` on archive to add the observable guarantees.

In `hero-ai-server`:

- add `scripts/benchmark-world-context.ps1` to reproduce the benchmark under the configured heap.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/HeroAiApplication.kt` to wire the processor and diagnostics.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/api/config/ServerModule.kt` to wire the processor and diagnostics.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/api/route/EventRoutes.kt` to wire the processor and diagnostics.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/PlayerDecisionProcessor.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/SocialDayTickCoordinator.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MilestoneEligibility.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MonthlyMajorEventsProcessor.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/ProposalDecisionHandler.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/ProposalEligibility.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/RomanceEligibility.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/SwornBrotherhoodHandler.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/rivalry/LoveRivalDecisionHandler.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/rivalry/LoveRivalEvaluator.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/MajorEventModels.kt` to share relationship interpretation or report committed outcomes.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/HeroAiDatabase.kt` to load current scores, publish after commit, or count SQL.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/RoomTransactionRunner.kt` to load current scores, publish after commit, or count SQL.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/SqlDiagnostics.kt` to load current scores, publish after commit, or count SQL.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/RelationshipDao.kt` to load current scores, publish after commit, or count SQL.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/logging/DiagLog.kt` to record native reconciliation and diagnostics.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/CommandQueueService.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- retire `src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/service/GameEventProcessor.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeOutgoingReconciler.kt` to record native reconciliation and diagnostics.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialAudit.kt` to record native reconciliation and diagnostics.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialDiagnostics.kt` to record native reconciliation and diagnostics.
- retire `src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialShadowReconciler.kt` to record native reconciliation and diagnostics.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/service/ReconciliationOrchestrator.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/service/RelationshipPersistence.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/service/ScenarioProofStore.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/SocialBondReconciler.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/SocialLookupProjector.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/SocialOverviewService.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- edit `src/main/kotlin/io/github/hvtklab/heroai/server/service/TransactionRunner.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/service/WorldContext.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- add `src/main/kotlin/io/github/hvtklab/heroai/server/service/WorldContextLoader.kt` to coordinate transaction-local facts, stages, persistence, or audit.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/api/route/ServerRoutesTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MilestoneRulesAndJournalTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/RelationshipDaoTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/logging/DiagnosticLoggingBehaviorTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/BridgeTimelineTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/CrushReconciliationTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/EventToCommandFlowTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/FamilyEvidenceTest.kt` to exercise the runtime entry point and its regressions.
- add `src/test/kotlin/io/github/hvtklab/heroai/server/service/GhostSwornBondTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/IngestionTelemetryTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/MajorEventsAndDecisionFlowTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/NativeOutgoingReconcilerTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialAuditTest.kt` to exercise the runtime entry point and its regressions.
- add `src/test/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialDiagnosticsTest.kt` to exercise the runtime entry point and its regressions.
- retire `src/test/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialShadowReconcilerTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/OrganizationEvidenceTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/RelationshipRewindTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/Review81R1ToR4RegressionTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/Review81R1aToR1cRegressionTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/Review81RegressionTest.kt` to exercise the runtime entry point and its regressions.
- add `src/test/kotlin/io/github/hvtklab/heroai/server/service/ScenarioProofStoreTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/SocialBondReconcilerTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/SocialLookupProjectionTest.kt` to exercise the runtime entry point and its regressions.
- edit `src/test/kotlin/io/github/hvtklab/heroai/server/service/SocialOverviewServiceTest.kt` to exercise the runtime entry point and its regressions.
- add `src/test/kotlin/io/github/hvtklab/heroai/server/service/WorldContextBenchmarkTest.kt` to exercise the runtime entry point and its regressions.
