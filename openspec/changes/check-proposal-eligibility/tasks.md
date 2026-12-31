## 1. Contract (`hero-ai-contract`)
- [x] Add `FamilyEvidenceSource` (`SCENARIO`, `LIVE`, `CURATED_HISTORICAL`) in `src/commonMain` with `FamilyEvidenceSourceTest`.
- [x] Update Milestone 2 seam doc to document `CURATED_HISTORICAL` and shared enum.
- [ ] Run `openspec validate check-proposal-eligibility --strict`, `node scripts/check-seams.mjs`, `.\gradlew.bat apiDump`, and `.\gradlew.bat apiCheck jvmTest compileKotlinWasmJs`.
- [ ] Release `v3.2.0` after user approval and pin in Server.

## 2. Server Vanilla Verifier & Curated Catalogue (`hero-ai-server`)
- [ ] Add `CuratedGenealogyCatalogue` (`cao-v1`) with two anonymous `placeholder:*` nodes, four curated parent links, validation, and historical basis notes.
- [ ] Add `VanillaCampaignVerifier` checking all 23 vanilla scenario IDs and Cao anchor links/identities; fall back to native-only on mismatch or unverifiable state.
- [ ] Reuse Contract `FamilyEvidenceSource` in `FamilyEvidenceModel.kt`.

## 3. Server Policy (`hero-ai-server`)
- [ ] Add pure `ProposalEligibility` beside `MilestoneEligibility` reusing `FamilyKinshipResolver` with 2-hop bounded consistent dispute-impact check.
- [ ] Add `ProposalEligibilityTest` covering all `#66` paths in both directions, deceased intermediary, maternal cousins, half/unresolved siblings, Cao 6 new pairs, disputed grandfather, unrelated dispute, confirmed-wins-over-dispute, reversed inputs, and clan-only controls.

## 4. Server Monthly Proposals & Automatic Bonds (`hero-ai-server`)
- [ ] Load `FamilyEvidenceDao.snapshotAt` once per tick after recording evidence in `EventIngestionService`, pass through `SocialDayTickCoordinator` to `MonthlyMajorEventsProcessor`.
- [ ] Preserve action-specific rules for confession, marriage, sworn oaths, disabled player proposals, and muted NPC banners.
- [ ] Verify `MonthlyMajorEventsProcessorTest`, `PlayerProposalSettingsTest`, and handler suites.

## 5. Server Withdrawal & Reply Guards (`hero-ai-server`)
- [ ] Withdraw stale unresolved offers even between monthly runs using `PendingChoiceDao.markResolved` + `PendingCommandDao.markAcked` in the same transaction.
- [ ] Guard `EventIngestionService` reply path, `ProposalDecisionHandler`, and `LoveRivalDecisionHandler` against current batch evidence before any bond, points, rejection, or cooldown.
- [ ] Extend `PlayerDecisionProcessorTest`, `ProposalDecisionHandlerTest`, and `LoveRivalDecisionHandlerTest`.

## 6. Server Replay, Rewind & Scenario Matrix (`hero-ai-server`)
- [ ] Extend `EventToCommandFlowTest`, `CampaignIsolationAndRewindTest`, and `BridgeTimelineTest` for day 100/101/102 withdrawal, reply race, reload, isolation, rewind, and 23-scenario + modified-copy matrix.
- [ ] Run `.\gradlew.bat test` (JDK 21) and `git diff --check`.

## 7. Bridge Verification & Release Evidence (`game-bridge`)
- [ ] Run `dotnet test tests/Hvtk.Bridge.Tests/Hvtk.Bridge.Tests.csproj` and build `Hvtk.Bridge.Plugin`, `Hvtk.Sidecar.Host`, `Hvtk.Social.UI` against `$env:HVTK_GAME_ROOT`.
- [ ] Nero Nguyen verifies Guandu (`S10102`) T0–T7 on an isolated Steam save and records build, pair IDs, results, and limits on `#68`.

## Handoff
- Branches: `feat/68-proposal-eligibility` in `hero-ai-contract` and `hero-ai-server`.
- Next action: Finish Contract validation and commit Slice 1, then proceed to Slice 1A/1B in Server.
