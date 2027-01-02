## 0. Baseline & OpenSpec

- [x] Create `resolve-native-hero-identities` OpenSpec change and update the Milestone 2 technical seam.
- [ ] Capture pre-fix red tests for I01–I04 against minimal Cao Pi / Cao Zhi / Ma Chao fixtures.

## 1. Contract & D7

- [ ] Add `NativeHeroIdentitySnapshot(replacements: Map<HeroId, HeroId>)` and `DayTickEvent.heroIdentities: NativeHeroIdentitySnapshot? = null` (protocol v3 minor).
- [ ] Add golden fixtures (`fixtures/v1/native-hero-identities.json`) and common JVM/WasmJs tests covering valid, empty, omitted, null, invalid, and cross-campaign `WJ0` payloads.
- [ ] Update API dump and pass `apiCheck jvmTest compileKotlinWasmJs`, `openspec validate --strict`, and `check-seams.mjs`.

## 2. Bridge read-only capture

- [ ] Bind `FDJBDOAONLG.GNHKEFIMIMC` in `NativeWorldBindings.cs` and capture a snapshot once per DayTick on the game thread in `WorldLifecycleCoordinator.cs`.
- [ ] Mirror `NativeHeroIdentitySnapshot` and `DayTickEvent.HeroIdentities` in `Hvtk.Bridge.Core` with round-trip and error-isolation unit tests; update `docs/native/binding-map.md`.
- [ ] Build `Hvtk.Bridge.Plugin`, `Hvtk.Social.UI`, and `Hvtk.Sidecar.Host` in Release against `HVTK_GAME_ROOT`.

## 3. Server Room v14 & timeline

- [ ] Add `HeroIdentityAliasEntity`, `HeroIdentityCoverageEntity`, `HeroIdentityDao`, `HeroIdentityRecorder`, and atomic `Migration(13, 14)` with exported `14.json` schema.
- [ ] Record identity observations inside `ReconciliationOrchestrator.reconcile` (`recordObservations`) and rewind both tables in `SessionService.syncSession`.

## 4. World Context, Family Graph, Lookup & Gameplay

- [ ] Build immutable `HeroIdentityResolver` once per transaction in `WorldContextLoader.evidence` with deterministic anomaly quarantine and DEBUG diagnostics.
- [ ] Normalize canonical runtime IDs in `PreparedFamilyEvidence` / `FamilyKinshipResolver`, `SnapshotWorldContext`, `SocialLookupProjector`, `SocialOverviewService`, `ProposalEligibility`, `Crush`, `KinshipBondReconciler`, and pre-enqueue / pre-write fences.

## 5. Verification (I01–I18)

- [ ] Add automated regression tests covering I01–I18 across Contract, Bridge, and Server.
- [ ] Run Contract, Bridge, Server suites, S68 benchmarks, Windows ZIP smoke, and Companion checks.
- [ ] Nero Nguyen verifies Lượt 1 (Cao Cao `S10102`, reload) and Lượt 2 (Ma Chao `WJ11049 -> WJ0`, return to Cao Cao) on Steam before closing F1.
