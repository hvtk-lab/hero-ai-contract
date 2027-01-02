## 0. Baseline & OpenSpec

- [x] Create `resolve-native-hero-identities` OpenSpec change and update the Milestone 2 technical seam (`36c0df7`).
- [x] Build minimal Cao Pi / Cao Zhi / 11-pair Cao Cao / Ma Chao `WJ0` fixtures in Contract (`fixtures/v1/native-hero-identities.json`), Bridge (`HeroIdentityNormalizerTests`), and Server (`NativeHeroIdentityResolutionTest`).

## 1. Contract & D7 (`36c0df7`)

- [x] Add `NativeHeroIdentitySnapshot(replacements: Map<HeroId, HeroId>)` and `DayTickEvent.heroIdentities: NativeHeroIdentitySnapshot? = null` (protocol v3 minor).
- [x] Add golden fixtures (`fixtures/v1/native-hero-identities.json`) and common JVM/WasmJs tests (`NativeHeroIdentityTest`) covering valid, empty, omitted, null, invalid, and cross-campaign `WJ0` payloads.
- [x] Update API dump and pass `apiCheck jvmTest compileKotlinWasmJs`, `openspec validate --strict`, and `check-seams.mjs`.

## 2. Bridge read-only capture (`24a66fb`)

- [x] Bind `FDJBDOAONLG.GNHKEFIMIMC` in `NativeWorldBindings.cs` and capture a snapshot once per DayTick on the game thread in `WorldLifecycleCoordinator.cs`.
- [x] Mirror `NativeHeroIdentitySnapshot`, `DayTick.HeroIdentities`, and `HeroIdentityNormalizer` in `Hvtk.Bridge.Core/Wire` with I13 unit and golden fixture tests (`259/259` passed); update `docs/native/binding-map.md`.
- [x] Build `Hvtk.Bridge.Plugin`, `Hvtk.Social.UI`, and `Hvtk.Sidecar.Host` in Release against `HVTK_GAME_ROOT` (`0` warnings, `0` errors).

## 3. Server Room v14 & timeline (`36056eb`)

- [x] Add `HeroIdentityAliasEntity`, `HeroIdentityCoverageEntity`, `HeroIdentityDao`, `HeroIdentityRecorder`, and `AutoMigration(from = 13, to = 14)` with exported `14.json` schema.
- [x] Record identity observations inside `ReconciliationOrchestrator.reconcile` (`recordObservations`) and rewind both tables in `SessionService.syncSession`.

## 4. World Context, Family Graph, Lookup & Gameplay (`36056eb`)

- [x] Build immutable `HeroIdentityResolver` once per transaction in `WorldContextLoader.evidence` with deterministic anomaly quarantine and DEBUG diagnostics (`ReconciliationDiagnostics.onHeroIdentities`).
- [x] Normalize canonical runtime IDs in `PreparedFamilyEvidence`, `SnapshotWorldContext`, `SocialLookupProjector`, `SocialOverviewService`, `ProposalEligibility`, `Crush`, and `KinshipBondReconciler` (deferring quarantined pairs).

## 5. Verification (I01–I18)

- [x] Automated regressions passing: Contract `apiCheck jvmTest compileKotlinWasmJs`, Bridge `259/259` + Release builds, Server sibling-Contract suite **`discovered=310, passed=306, skipped=4, failures=0, errors=0`** (including `NativeHeroIdentityResolutionTest` I01–I14), and Windows ZIP `scripts/smoke.py` (`rc=0`).
- [ ] Run published Contract `3.1.0` CI verification once Contract is published, plus S68 opt-in benchmarks on `36056eb` if requested.
- [ ] Nero Nguyen verifies Lượt 1 (Cao Cao `S10102`, reload) and Lượt 2 (Ma Chao `WJ11049 -> WJ0`, return to Cao Cao) on Steam before closing F1.
