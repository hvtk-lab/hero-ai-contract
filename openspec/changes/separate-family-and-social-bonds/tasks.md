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

- [ ] Unify `EvidenceCoverageStatus` and extract pure Kotlin `EvidenceDiff`.
- [ ] Refactor `FamilyEvidenceRecorder` and `OrganizationEvidenceRecorder`; add `BondEvidenceRecorder`.
- [ ] Pass E01–E08 and existing Family/Organization tests.

## 4. Server Room v13 & Atomic Migration

- [ ] Add `BondEvidenceEdgeEntity`, `BondEvidenceCoverageEntity`, `SocialBondEntity`, DAOs, and drop `relationships.special_role`.
- [ ] Implement manual `Migration(12, 13)` with invariant assertions, staging map `_kinship.rowIds` remap, and safe invalidation.
- [ ] Export `schemas/.../13.json` and pass M01–M10 plus `EXPLAIN QUERY PLAN` checks.

## 5. Bridge Capture, Mirror & Handshake v3

- [ ] Mirror v3 DTOs, `WireProtocol.Version = 3`, `SidecarReadinessCheck.ps1` protocol `3`, remove `SpecialRelationType`.
- [ ] Replace `SpecialRelationsNormalizer` with independent once-per-capture `sworn`, `romance`, `spouse` reads in `BondInterop`.
- [ ] Pass `dotnet test` (I01–I02, partial slot reads) and all three game-facing builds with `HVTK_GAME_ROOT`.

## 6. Server SocialBondReconciler, Lifecycle & Repair

- [ ] Implement `SocialBondReconciler` (priority, bilateral absence, `UNVERIFIED` confirmation/rewind, simulation bond planning).
- [ ] Update `KinshipBondReconciler`, `KinshipRepair` (episode verification), and order-independent `HistoricalRelationSeeder`.
- [ ] Pass B01–B12 and C01–C06.

## 7. Server Gameplay, Journal, Lookup & Pipeline

- [ ] Update `Relationship`, gameplay/eligibility/crush/outgoing/shadow processors, `SocialLookupProjector`, `SocialOverviewService`, `EventIngestionService`, `CommandQueueService`, and `scripts/smoke.py`.
- [ ] Retain legacy journal token decoder for historical `SpecialRelationType` entries (B12).
- [ ] Pass P01–P06, full `.\gradlew.bat test --rerun`, and packaged Windows runtime smoke (I04–I05).

## 8. Companion UI & Verification

- [ ] Update `Dashboard.kt` to render `bond` and `familyFacts`.
- [ ] Pass `.\gradlew.bat desktopTest compileKotlinWasmJs :guide:jsBrowserDistribution`.
- [ ] Run semantic boundary trace and prepare handoff for Server `#68` and Nero's Steam QA (I06).

## Handoff

- **Completed:** Pending implementation execution.
- **Remaining:** Manual Steam QA (I06), Contract publish + `-PusePublishedContract=true` verification + `release/inputs.json` pin bump after human push, Server `#68` implementation.
- **Blockers / Decisions:** All decisions D1–D21 approved; no `#75` baseline or Server `#67` retention added.
- **Next action:** Execute sections 1–8 in dependency order on `feat/separate-family-and-social-bonds`.
