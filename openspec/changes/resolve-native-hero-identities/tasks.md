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

## 4. World Context, Family Graph, Lookup & Gameplay (`36056eb` → `16a4e8e`, Bridge `98894cb`)

- [x] Build immutable `HeroIdentityResolver` once per transaction in `WorldContextLoader.evidence` with unified cutoff `activeHeroIds` across Lookup, DayTick, Reply, Overview, and Crush (R1) plus deterministic anomaly quarantine (`BOTH_ENDPOINTS_ACTIVE`, self-map, duplicate, chain/cycle) and DEBUG diagnostics (`ReconciliationDiagnostics.onHeroIdentities`).
- [x] Load `hero_identity_coverage` alongside active aliases; preserve observed aliases on read during `UNAVAILABLE` while deferring direct and intermediate alias-dependent kinship repairs until reconfirmed `PRESENT`, without blocking independent unaliased repairs (R2 Server `0934400`).
- [x] Bind Bridge `RepairSnapshotId` to `{sessionId}:{identityHash}` (stable across midnight when aliases are unchanged), share `HeroInterop.IsActiveHero` / `HeroIdentityNormalizer.SelectActiveHeroIds` between DayTick and pre-repair fencing (R2a), and enforce `BondRepairVerifier.CheckIdentityFence` (`INCOMPLETE` on roster read failure, `SUPERSEDED` on changed/unavailable/conflicting/deceased/inactive target, zero writes, R2b; Bridge `98894cb` → `1e63050`, keeping Protocol v3).
- [x] Unify Crush read/write eligibility across `journal()`, `setCrush()`, `crushes()`, and DayTick `reconcileCrush()`, normalizing `SnapshotWorldContext.bondsByPair`, deferring new marks on quarantined heroes while isolating exact-ID unmark, and deduplicating confirmed alias marks without migrating historical rows (R4 Server `d7414f7`).
- [x] Fall back only to historical display name with `LookupPartnerStatus.NOT_IN_PLAY` when a runtime hero is absent from `hero_directory` at cutoff—never copying historical `DECEASED` or `ACTIVE` status (R3 Server `4fa6d73`).

## 5. Verification (I01–I18)

- [x] All four review regressions (R1–R4) reproduced red on `36056eb` and verified green post-fix, plus I11 (`SUPERSEDED` ACK + Bridge fake-native zero-write fence), I12 (rollback/retry + Ma Chao `WJ10015` `WJ11049 -> WJ0` A→B→A isolation), I15 (`Migration13To14Test` Room `13 -> 14` + `quick_check`), and I17 (`Cao Hong WJ10031 <-> Cao Ren WJ10036` verified `APPLIED` ACK control) (`16a4e8e`).
- [x] Automated suites passing:
  - `hero-ai-contract` (`feat/resolve-native-hero-identities`): `openspec validate resolve-native-hero-identities --strict`, `apiCheck jvmTest compileKotlinWasmJs`, `check-seams.mjs`.
  - `game-bridge` (`98894cb`): `260/260` `Hvtk.Bridge.Tests` passed; Release builds of `Hvtk.Bridge.Plugin`, `Hvtk.Sidecar.Host`, and `Hvtk.Social.UI` succeeded with `0` warnings, `0` errors.
  - `hero-ai-server` (`16a4e8e`): sibling-Contract suite **`discovered=316, passed=312, skipped=4` (opt-in benchmarks), `failures=0, errors=0`**; packaged Windows ZIP + `scripts/smoke.py` passed.
- [ ] Run published Contract `3.1.0` CI verification once Contract is published, plus S68 opt-in benchmarks on `16a4e8e` if requested.
- [ ] Nero Nguyen verifies Lượt 1 (Cao Cao `S10102`, 4 pages of Cao Pi Family Lookup, Cao Zhi details, reverse lookup, reload) and Lượt 2 (Ma Chao `WJ10015` `WJ11049 -> WJ0`, return to Cao Cao) on Steam before closing F1 and Milestone 2.
