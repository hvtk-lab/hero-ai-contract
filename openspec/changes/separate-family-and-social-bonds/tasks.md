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

## 9. Review Fixes F1–F9 (D22 / D23 / D20 Refinement)

- [x] F1: Sweep-line `[start, end)` interval resolution in `Migration12To13`, SQLite trigger uniqueness + safe transactional reopen in `SocialBondDao`, tests F1.1–F1.4.
- [x] F2–F4: Current-tick freshness & readability tracking in `SocialBondReconciler`, full protected downgrade guard, tests F2.1–F4.2.
- [x] F5–F6: Reply-path `UNVERIFIED` guard + enqueue guard and roster-independent monthly decay lifecycle load, tests F5.1–F6.2.
- [x] F7 (D22): Optional `unclassifiedRomance` on unpublished protocol v3, pure C# `NativeBondReader` classification helper, preserve prior subtype on Server, tests F7.1–F7.3.
- [x] F8 (D23): Nullable `native_confirmed_game_day` in unpublished Room v13, confirmation tracking and rewind clearing, bilateral absence post-confirmation for `SIMULATION`, tests F8.1–F8.3.
- [x] F9 (D20): Move `EvidenceTimeline` to `src/test` as shared reference oracle across Family, Organization, and Bond DAOs, tests F9.1–F9.2.
- [x] Extended packaged Windows `smoke.py` (DayTick v3 ingest, Lookup read, replay) and full verification matrix.

## 10. Re-Review Fixes R1–R4

- [x] R1: Shared pure ROMANCE interpreter (`observeRomanceToward`), internal `BondEvidenceType.ROMANCE_UNCLASSIFIED` stored evidence token, and guards across recorder, eligibility, outgoing, player sync, rival, crush, and reply paths (R1.1–R1.4).
- [x] R2: Defer kinship romantic repairs on unclassified romance in `KinshipBondReconciler` and Bridge `BondRepairVerifier.CheckSnapshotRoles` without false local closure or level overwrites (R2.1–R2.4).
- [x] R3: Distinguish explicit bilateral subtype transitions (`BELOVED <-> LOVER`) from competing-claim conflicts without emitting `DIVORCED` (R3.1–R3.4).
- [x] R4: Scope `unclassifiedRomance` protection strictly to `ROMANCE` so `SWORN_BOND` and `SPOUSE` evaluate their own slots independently (R4.1–R4.4).

## 11. Pre-#68 Fixes R1a, R1b, R1c

- [x] R1a: Bidirectional native romance partner index per `MonthlyRound` (including `unclassifiedRomance`) and reply-path third-party romance deferral (`R1a.1`–`R1a.5`).
- [x] R1b: Unified `blockingPlayerCrushPartners` helper wired into `SocialOverviewService` (`BondEvidenceDao`), `journal`, `setCrush`, and `DayTick` crush sweep (`R1b.1`–`R1b.5`).
- [x] R1c: Reject non-empty `unclassifiedRomance` with `null`/omitted `romance` map in Kotlin DTO and C# mirror before ingestion, returning 400 Bad Request without mutating DB or batch receipts (`R1c.1`–`R1c.3`).

## Handoff

- **Completed:** Sections 1–11 implemented and verified locally on `feat/separate-family-and-social-bonds` across all four repos (nothing pushed or merged to `main`).
- **Remaining:** Manual Steam QA (I06 by Nero), Contract publish + `-PusePublishedContract=true` + `release/inputs.json` pin bump after push, and Server `#68` refactor items:
  - Step 0: Freeze characterization baseline (including R1–R4 and R1a–R1c).
  - Step 1 (D6): Rename `EventIngestionService` -> `GameEventProcessor` and `ingest(request)` -> `process(request)` in a dedicated refactor commit.
  - Step 2 (R5): Unify `SocialBondReconciler` observation input path (remove `useCurrentTickObservations` fallback via `WorldContextLoader`, reusing R1a/R1b helpers), plus `ScenarioProofStore`, `ReconciliationOrchestrator`, lookup neutral-score fix, `freshPendingBondPairs` removal, and diagnostics histogram.
- **Blockers / Decisions:** D1–D23 approved; protocol v3 and Room v13 remain unpublished on `feat/separate-family-and-social-bonds`.
- **Next action:** Re-review R1a–R1c diffs and take a fresh baseline for Server `#68`.
