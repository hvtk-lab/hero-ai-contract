## 1. Contract OpenSpec & Seam

- [x] Create `separate-family-and-social-bonds` proposal, design, delta specs, and tasks.
- [x] Update `docs/engineering/seams/milestone-2-relationship-graph.md` for protocol v3 and Room v13.
- [x] Record supersession notes in open `#65`–`#69` proposals without deleting decision history.
- [x] Validate `openspec validate separate-family-and-social-bonds --strict` and `node scripts/check-seams.mjs`.

## 2. Contract v3 DTOs, API & Fixtures

- [x] Add `NativeBondSnapshot`, update `NativeSocialSnapshot`, retire `SpecialRelationType`, clean `BondType`, update `SocialRelationshipDto`, bump `ContractProtocol.VERSION = 3`.
- [x] Regenerate `api/contract.api` and golden fixtures (covering full, partial-slot, empty, zero, no legacy keys).
- [x] Pass `.\gradlew.bat apiCheck jvmTest compileKotlinWasmJs`.

## 3. Server Shared Diff & Coverage Engine

- [x] Unify `EvidenceCoverageStatus` and extract pure Kotlin `EvidenceDiff`.
- [x] Refactor `FamilyEvidenceRecorder` and `OrganizationEvidenceRecorder`; add `BondEvidenceRecorder`.
- [x] Pass E01–E08 and existing Family/Organization tests.

## 4. Server Room v13 & Atomic Migration

- [x] Add `BondEvidenceEdgeEntity`, `BondEvidenceCoverageEntity`, `SocialBondEntity`, DAOs, and drop `relationships.special_role`.
- [x] Implement manual `Migration(12, 13)` with invariant assertions, staging map `_kinship.rowIds` remap, and safe invalidation.
- [x] Export `schemas/.../13.json` and pass M01–M10 plus `EXPLAIN QUERY PLAN` checks.

## 5. Bridge Capture, Mirror & Handshake v3

- [x] Mirror v3 DTOs, `WireProtocol.Version = 3`, `SidecarReadinessCheck.ps1` protocol `3`, remove `SpecialRelationType`.
- [x] Replace `SpecialRelationsNormalizer` with independent once-per-capture `sworn`, `romance`, `spouse` reads in `BondInterop`.
- [x] Pass `dotnet test` (I01–I02, partial slot reads) and all three game-facing builds with `HVTK_GAME_ROOT`.

## 6. Server SocialBondReconciler, Lifecycle & Repair

- [x] Implement `SocialBondReconciler` (priority, bilateral absence, `UNVERIFIED` confirmation/rewind, simulation bond planning).
- [x] Update `KinshipBondReconciler`, `KinshipRepair` (episode verification), and order-independent `HistoricalRelationSeeder`.
- [x] Pass B01–B12 and C01–C06.

## 7. Server Gameplay, Journal, Lookup & Pipeline

- [x] Update `Relationship`, gameplay/eligibility/crush/outgoing/shadow processors, `SocialLookupProjector`, `SocialOverviewService`, `EventIngestionService`, `CommandQueueService`, and `scripts/smoke.py`.
- [x] Retain legacy journal token decoder for historical `SpecialRelationType` entries (B12).
- [x] Pass P01–P06, full `.\gradlew.bat test --rerun`, and packaged Windows runtime smoke (I04–I05).

## 8. Companion UI & Verification

- [x] Update `Dashboard.kt` to render `bond` and `familyFacts`.
- [x] Pass `.\gradlew.bat desktopTest compileKotlinWasmJs :guide:jsBrowserDistribution`.
- [x] Run semantic boundary trace and prepare handoff for Server `#68` and Nero's Steam QA (I06).

## Handoff

- **Completed:** Sections 1–8 implemented and verified locally on `feat/separate-family-and-social-bonds` across `hero-ai-contract`, `hero-ai-server`, `game-bridge`, and `game-companion` (nothing pushed or merged to `main`).
- **Remaining:** Manual Steam QA (I06, including live check of `BondInterop.RevokeWithVerification`, which built cleanly but is not compiled into `Hvtk.Bridge.Tests`), Contract publish + `-PusePublishedContract=true` verification + `release/inputs.json` pin bump after human push, and Server `#68` refactor items (World Context loader, `ScenarioProofStore`, `GameEventProcessor` rename, `ReconciliationOrchestrator`, lookup neutral-score SQL fix, `freshPendingBondPairs` removal, ghost-bond reproducer, diagnostics histogram).
- **Blockers / Decisions:** All decisions D1–D21 approved; no `#75` baseline or Server `#67` retention added; two stale doc comments referencing `specialRole` remain in `hero-ai-server` (`NativeSocialRules.kt:392`, `NativeOutgoingReconciler.kt:68`) and can be cleaned up in `#68`.
- **Next action:** Review the four local feature branches, run manual Steam QA (I06), then push and publish Contract when ready.
