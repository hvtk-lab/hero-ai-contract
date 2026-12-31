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
- [x] Run `dotnet test tests/Hvtk.Bridge.Tests/Hvtk.Bridge.Tests.csproj` (272 passed) and build `Hvtk.Bridge.Plugin`, `Hvtk.Sidecar.Host`, `Hvtk.Social.UI` against `$env:HVTK_GAME_ROOT` (0 warnings, 0 errors).
- [ ] Nero Nguyen verifies Guandu (`S10102`) T0–T7 on an isolated Steam save plus F6 `RelationLevels` downgrade save/reload persistence (Profile → Connection without duplicate cards) and records build, pair IDs, results, and limits on `#68`.

## 8. Review Fixes (`HVTK-Issue-68-Review-and-Fixes.md`)
- [x] **F1 + F2 (`D1 = A`):** Added `NativeScenarioProfileSnapshot`, `DayTickEvent.scenarioProfile`, golden fixture, Bridge catalogue SHA-256 hashing + runtime Cao anchor capture (including deceased `WJ10816`/`WJ10819`), Server anchor recording under `SCENARIO`, and verifier requiring profile ID, audited hashes, and loaded anchors.
- [x] **F4:** Passed in-batch `latestRosterJson` directly into `handlePlayerDecision` with same-batch vs. split-batch, reversed-order, and duplicate-reply tests.
- [x] **F3:** Extracted shared `FamilyKinshipResolver.PreparedFamilyGraph`, removed duplicated `computeCleanGraph` from `ProposalEligibility`, and cached unordered pair verdicts per snapshot.
- [x] **F6 (superseded blanket `D3 = A` spouse protection below):** Added `RevokeRelationCommand` + golden fixture, Bridge `SpecialRelationsNormalizer` kinship priority + `ClearSworn`/`ClearNonSpouseRomance`/`SetRelationLevels` + `CommandExecutor` guard, and Server `REVOKED_KINSHIP` + NPC-only `KinshipBondReconciler`.
- [ ] **F5 (Deferred P3):** Pin genealogy catalogue version in Room before introducing any breaking `v2` curated family edit.

## 9. Reconciliation Plan (`HVTK-Issue-68-Reconciliation-Plan.md`, R1–R6 & T01–T18)
- [x] Update OpenSpec deltas (`relationship-milestones`, `family-relationships`, `native-social-observations`) and Milestone 2 seam for R1–R6 and the shared-child policy.
- [x] Add `NativeSocialSnapshot.mutableBonds`, `BondRepairStatus`, `BondRepairResult`, and `BridgeAckCommandsRequest.repairResults` with golden fixtures and T18 round-trip tests.
- [x] **R2 (T04–T05):** Require loaded `scenarioProfile.anchorFamilies` independently in `VanillaCampaignVerifier`; keep unverified runtime anchors out of `SCENARIO` in `FamilyEvidenceRecorder`.
- [x] **R6 (T13–T14):** Retain campaign/session/cutoff-scoped proof for standalone replies and invalidate on rewind/switch.
- [x] **R3 (T06–T08, T10):** Emit `mutableBonds` from Bridge; recheck player/spouse/child/role immediately before mutation; verify both directions & levels without swallowing failures; emit `BondRepairResult`.
- [x] **R1 (T01–T03):** Seed before repair, use persisted row IDs, protect pending repairs from `DIVORCED`, and close stale local rows without native commands when complete absence is confirmed.
- [x] **R4 (T09–T10):** Derive viewer-directed direct kinship roles from `PreparedFamilyGraph` (`SAME_BLOOD`, `null` levels) without inventing labels.
- [x] **R5 (T11–T12):** Unify `BEST_FRIEND` cap across `FriendshipStages`, `KinshipBondReconciler`, `SocialOverviewService`, and Bridge while preserving unrelated `BONDED`.
- [x] **Child policy (T15–T17):** Enforce `SharedChildStatus` (`PRESENT`/`ABSENT`/`UNKNOWN`) across all heroes; keep unsupported native spouse separation disabled.
- [ ] Run Nero Nguyen's Guandu (`S10102`) live QA worksheet (save/reload, Profile → Connection, repair/rewind proof).

## Handoff
- Branches: `feat/68-proposal-eligibility` in `hero-ai-contract`, `game-bridge`, and `hero-ai-server`.
- Automated checks green across all three repos; remaining gates before publishing Contract `v3.2.0` or merging: Nero Nguyen's Guandu (`S10102`) live Steam QA worksheet. Native spouse separation remains disabled until verified with save/reload proof; F5 remains deferred.
