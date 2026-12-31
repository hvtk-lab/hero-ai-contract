## 1. Contract (`hero-ai-contract`)
- [x] Add `FamilyEvidenceSource` (`SCENARIO`, `LIVE`, `CURATED_HISTORICAL`) in `src/commonMain` with `FamilyEvidenceSourceTest`.
- [x] Update Milestone 2 seam doc to document `CURATED_HISTORICAL` and shared enum.
- [x] Run `openspec validate check-proposal-eligibility --strict`, `node scripts/check-seams.mjs`, `.\gradlew.bat apiDump`, and `.\gradlew.bat apiCheck jvmTest compileKotlinWasmJs`.
- [ ] Release `v3.2.0` after user approval and pin in Server.

## 2. Server Vanilla Verifier & Curated Catalogue (`hero-ai-server`)
- [x] Add `CuratedGenealogyCatalogue` (`cao-v1`) with two anonymous `placeholder:*` nodes, four curated parent links, validation, and historical basis notes.
- [x] Add `VanillaCampaignVerifier` checking all 23 vanilla scenario IDs and Cao anchor links/identities; fall back to native-only on mismatch or unverifiable state.
- [x] Reuse Contract `FamilyEvidenceSource` in `FamilyEvidenceModel.kt`.

## 3. Server Policy (`hero-ai-server`)
- [x] Add pure `ProposalEligibility` beside `MilestoneEligibility` reusing `FamilyKinshipResolver` with 2-hop bounded consistent dispute-impact check.
- [x] Add `ProposalEligibilityTest` covering all `#66` paths in both directions, deceased intermediary, maternal cousins, half/unresolved siblings, Cao 6 new pairs, disputed grandfather, unrelated dispute, confirmed-wins-over-dispute, reversed inputs, and clan-only controls.

## 4. Server Monthly Proposals & Automatic Bonds (`hero-ai-server`)
- [x] Load `FamilyEvidenceDao.snapshotAt` once per tick after recording evidence in `EventIngestionService`, pass through `SocialDayTickCoordinator` to `MonthlyMajorEventsProcessor`.
- [x] Preserve action-specific rules for confession, marriage, sworn oaths, disabled player proposals, and muted NPC banners.
- [x] Verify `MonthlyMajorEventsProcessorTest`, `PlayerProposalSettingsTest`, and handler suites.

## 5. Server Withdrawal & Reply Guards (`hero-ai-server`)
- [x] Withdraw stale unresolved offers even between monthly runs using `PendingChoiceDao.markResolved` + `PendingCommandDao.markAcked` in the same transaction.
- [x] Guard `EventIngestionService` reply path, `ProposalDecisionHandler`, and `LoveRivalDecisionHandler` against current batch evidence before any bond, points, rejection, or cooldown.
- [x] Extend `PlayerDecisionProcessorTest`, `ProposalDecisionHandlerTest`, and `LoveRivalDecisionHandlerTest`.

## 6. Server Replay, Rewind & Scenario Matrix (`hero-ai-server`)
- [x] Extend `EventToCommandFlowTest`, `CampaignIsolationAndRewindTest`, and `BridgeTimelineTest` for day 100/101/102 withdrawal, reply race, reload, isolation, rewind, and 23-scenario + modified-copy matrix.
- [x] Run `.\gradlew.bat test` (JDK 21) and `git diff --check`.

## 7. Bridge Verification & Release Evidence (`game-bridge`)
- [x] Run `dotnet test tests/Hvtk.Bridge.Tests/Hvtk.Bridge.Tests.csproj` (see latest count below) and build `Hvtk.Bridge.Plugin`, `Hvtk.Sidecar.Host`, `Hvtk.Social.UI` against `$env:HVTK_GAME_ROOT` (0 warnings, 0 errors).

## 8. Earlier review fixes
- [x] **F1 + F2 (`D1 = A`):** Added `NativeScenarioProfileSnapshot`, `DayTickEvent.scenarioProfile`, golden fixture, Bridge catalogue SHA-256 hashing + runtime Cao anchor capture (including deceased `WJ10816`/`WJ10819`), Server anchor recording under `SCENARIO`, and verifier requiring profile ID, audited hashes, and loaded anchors.
- [x] **F4:** Passed in-batch `latestRosterJson` directly into `handlePlayerDecision` with same-batch vs. split-batch, reversed-order, and duplicate-reply tests.
- [x] **F3:** Extracted shared `FamilyKinshipResolver.PreparedFamilyGraph`, removed duplicated `computeCleanGraph` from `ProposalEligibility`, and cached unordered pair verdicts per snapshot.
- [x] **F6 (superseded blanket `D3 = A` spouse protection below):** Added `RevokeRelationCommand` + golden fixture, Bridge `SpecialRelationsNormalizer` kinship priority + `ClearSworn`/`ClearNonSpouseRomance`/`SetRelationLevels` + `CommandExecutor` guard, and Server `REVOKED_KINSHIP` + NPC-only `KinshipBondReconciler`.
- [ ] **F5 (Deferred P3):** Pin genealogy catalogue version in Room before introducing any breaking `v2` curated family edit.

## 9. Verification for the eight review findings

[Issue #68](https://github.com/hvtk-lab/hero-ai-contract/issues/68) · [Design and failure boundaries](design.md#repair-and-failure-boundaries) · [Milestone 2 seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md)

### Contract

- [x] Carry the optional capture ID through the tick and command. `ProposalEligibilityGoldenFixtureTest.scenarioProfileReplay` and `revokeRelationCommands` cover new and omitted IDs. Bridge `WireTests.RoundTripsProposalEligibilityAndRevokeRelationFixtures` reads both sides and the explicit result fixture.
- [x] Validate the three runtime deltas, API dump, golden fixtures, milestone seam and relative file links. Rebuild JVM consumers together because the Kotlin constructors changed.

### Server

- [x] **1 · Verified completion.** `EventToCommandFlowTest.t01_t02_t03_firstImportWithSwornSiblingsProducesSingleRevokedKinshipWithoutDivorce` keeps the rows active after missing, incomplete, wrong-pair and wrong-level proof. Valid proof ends each once. Duplicate proof has no effect. Rewinding reopens the rows and command. A reconstructed queue retires the stale command without revocation.
- [x] **1 · Refusal and pending state.** `refusedRepairLeavesRowsActiveAndDoesNotLoop` checks the next tick after refusal. `legacyCaptureCannotAuthorizeRemoval` checks an older tick. `SocialDayTickCoordinatorTest.pendingRepairFreezesBothDirectionsThroughCatchUp` checks that simulation does not write new scores or journal entries while waiting.
- [x] **2 · Protected roles.** `KinshipBondReconcilerTest.t15_t16_t17_sharedChildPolicyProtectsOrDefersRomanceAndPreservesSpouse` checks both row orders for a shared child and a concurrent oath. Only the oath can end. Missing live lists and old coverage alone cannot prove absence. A fresh read can confirm an unchanged coverage transition.
- [x] **4 · Local closure.** `newKinshipProofAndCompleteAbsenceCloseLocallyWithoutDivorce` starts with an unrelated oath and introduces a common father with two empty maps. It checks both rows, roles, no native command and no divorce. The shared-child test separately exercises one unavailable side.
- [x] **5 · Directed anchors.** `CuratedGenealogyAndVerifierTest.rejectsUnknownScenariosAndModifiedCopiesReusingVanillaIds` rejects a missing father and a mother-only substitution even when Cao Song lists Cao De. Both cases run with and without stored links. `all23VanillaScenariosVerifyAndProduceExactSixNewCaoPairs` checks the valid controls.
- [x] **6 · Viewer roles.** `t09_t10_graphOnlyFatherChildRestoresSameBloodAndNullLevels` checks FATHER and CHILD without scalar labels. The first-import test reads both views through Social Lookup and checks SISTER, BROTHER and SAME_BLOOD.
- [x] **7 · Level parity.** `t11_t12_extendedKinCapsAtBestFriendAndStaleLocalRowsCloseWithoutCommand` checks the command and simulation levels at 1,500 and 750 points. `friendshipBoundaryPreservesScoresAndUnrelatedLevels` covers threshold edges. `SocialOverviewServiceTest.t11_t12_lookupCapsExtendedKinAtBestFriendWhileUnrelatedControlKeepsBonded` checks the lookup control. No level write is requested below the positive friendship range.
- [x] **8 · Reply fallback.** `BridgeTimelineTest.guanduTickWithDeceasedAnchorsOutsideRosterStillRecordsAndBlocksCaoPairs` exercises a verified standalone withdrawal, missing proof after invalidation, an older reply following a future tick, and a known hash mismatch that resolves through native checks.

### Bridge

- [x] **3 · Obsolete delivery.** `BondRepairGuardTests.T08_ExpiredCaptureCannotTouchANewerOath` rejects missing or changed capture IDs. `T08_OnlyProvenPartialRemovalCanResumeLevelWrites` preserves 5/5 when an old request asks for 4/3, then verifies partial recovery, duplicate delivery and reappearance.
- [x] **1–3 · Guard failures.** `T06_StopsBeforeWritingLevelsWhenPlayerSpouseOrSharedChildProtectsPair`, `T07_ReportsIncompleteOnOneSidedFailureOrFailedReadback`, `T10_ConcurrentRomanceOnlyPermitsIsolatedOathRemoval` and `T15_ReverseChildLinksAndIncompleteRosterPreventRemoval` cover the pure guard with controlled observations. These tests do not exercise IL2CPP storage.

### Evidence and remaining checks

**Trace.** With an oath and a protected romance, the Server stages row IDs for the oath only. The Bridge rejects any requested level rewrite over the romance. A refusal retires the command without ending rows. Matching success closes only the staged oath rows. The shared-child, guard and refusal tests exercise these boundaries separately.

- [x] Contract passed 56 JVM tests, API checks and Wasm compilation. Server passed 203 tests with the sibling Contract. Bridge passed 278 tests and all three game-facing projects built with zero warnings or errors. Strict OpenSpec validation passed for this change and all 18 items. The seam and version checks passed.
- [x] **Pre-QA delivery.** Bridge `a958abc` passed 279 tests and three game-facing builds with zero warnings or errors. `T08_RepairSurvivesNextDayCaptureButExpiresOnReload` checks the same command before and after the next day tick and against a replacement world. Live timing and partial writes across midnight still need the unpaused worksheet.
- [x] **Pre-QA lookup.** Server `d0b0751` passed 204 tests. `lookupRejectsCuratedCousinsWhenScenarioClanContradictsAnchors` checks Cao Cao and Cao Ren at 1,500 points. Missing clan evidence permits the verified profile, empty or incomplete membership rejects it, and restoring the last anchor restores the cap.
- [ ] **Native acceptance.** Nero Nguyen should run the Bridge worksheet on an isolated Guandu save, build 27142855. The branch is local. Use `game-bridge/docs/native/relationship-verification.md` until published. Verify both directions, child coverage, duplicate cards, save/reload and rewind through T0–T7 and the unpaused delivery check. Record the actual build, IDs and limits on #68. Never separate a marriage in this test.

## Handoff

Local branch `feat/68-proposal-eligibility` in all three repositories. Contract includes the documentation workflow from `cb87c63` and the capture contract in `affd01c`. Server includes `d83abb9`, `8803edd` and `d0b0751`. Bridge includes `f9fbab2` and `a958abc`. No open or closed PRs were found for this branch. Nothing was pushed or published.

**Next action.** Run the isolated native worksheet above before release or archive. Spouse separation remains disabled. Catalogue version pinning is still due before a breaking v2.
