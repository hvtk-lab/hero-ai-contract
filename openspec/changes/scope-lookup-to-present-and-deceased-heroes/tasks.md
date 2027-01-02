## 1. Server Visibility & Regressions (`a0ef6ea` → `e97fd15`)

- [x] Gate `SocialLookupProjector`, direct `SocialOverviewService.journal` queries, and `SocialOverviewService.overview` (Dashboard, limit 50 after visibility) unconditionally through `SocialLookupProjector.isLookupVisibleStatus` (`ACTIVE` or `DECEASED` only, even when directory is empty, L-R2/L-R3), preserving full internal family graph and shared-child protection.
- [x] Lock Crush writes (`setCrush(true)` and `journal().canMarkCrush`) to `ACTIVE` targets via `SocialLookupProjector.isCrushMarkableStatus` (HTTP `400 cannot_crush_target`, zero DB writes for hidden/`DECEASED`/unknown IDs), filter returned `isCrush`/`crushHeroIds` to visible heroes, and keep `setCrush(false)` able to remove legacy marks cleanly (L-R1).
- [x] Update `reviewR3` to assert internal `NOT_IN_PLAY` directory status with zero emitted Lookup rows until runtime hero becomes `ACTIVE` or `DECEASED`.
- [x] Add `HeroLifecycleVisibilityTest` (`L01–L09`, `lr1`, `lr3`, `lr2`, and positive controls) + HTTP route test and verify full Server suite from fresh XML (**`discovered=322, passed=318, skipped=4` (opt-in benchmarks), `failures=0, errors=0`**).

## 2. Bridge UI & Companion (`da34b4b`, Companion `feat/resolve-native-hero-identities`)

- [x] Remove `StatusIcons.Inactive`, `lookup.status.inactive` across 6 locales, `Not in play` legend/Details tag, and `!canJump` inactive fallback in `SocialWindow.cs`.
- [x] Add defensive `LookupDetailFormatter.VisibleConnections` filter for legacy `NOT_IN_PLAY` payloads (`L11`, `262/262` Bridge tests + 3 Release builds clean).
- [x] Update Companion guide locale strings (`en`, `ja`, `ko`, `vi`, `zh-Hans`, `zh-Hant`) to list `(You, Deceased)` status icons.

## 3. F2a, F3, F4, F5, and F6 Implementation (D16–D25)

- [x] **Contract (`4b3deb5`):** Add trailing `DayTickEvent.preBirthDeathHeroIds: Set<HeroId>? = null` (Protocol v3 additive, `api/contract.api`, `fixtures/v1/pre-birth-death-hero-ids.json`), reject blank IDs and overlaps with `deceasedHeroIds` or active `heroes`, add `PreBirthDeathWireTest`, and update OpenSpec (`proposal.md`, `design.md`, `spec.md`).
- [x] **Server F2a (`242fbe3`, `3469f99`):** Bump Room `14 → 15` (`AutoMigration`, `schemas/.../15.json`) adding `pre_birth_death` (`INTEGER NOT NULL DEFAULT 0`) to `hero_directory`, persist D23 across cutoff/rewind timelines and heal stale `DECEASED` rows on covered ticks in `HeroDirectoryRecorder`, filter effective `deceasedHeroIds` in `ReconciliationOrchestrator` / `SocialDayTickCoordinator` / `GameEventProcessor` before loader and simulation consumers, and add `Migration14To15Test` (`L09`) + `PreBirthDeathSuppressionTest` (`L01–L03, L05–L08, L10–L12`). Limitation: campaigns first upgraded after a hero's birth year without prior pre-birth evidence cannot retroactively infer D23 from plain `Death`.
- [x] **Bridge F2a (`c4655f1`):** Add `DayTick.PreBirthDeathHeroIds`, implement pure Core `HeroLifecycleClassifier` (`birthYear > gameYear`, native > exact-ID metadata, active excluded, null on unavailable roster), unify capture/pre-repair classification in `WorldLifecycleCoordinator`, remove raw `deceasedHeroIds` fallback in `SocialWindow.RenderConnections`, and add `HeroLifecycleClassifierTests` (`L04`, `L11`, wire parity).
- [x] **Bridge F3 (`d4cb590`):** Implement pure Core `HeroGenderResolver` (D17/D8) merging runtime gender with confirmed non-conflicting historical metadata aliases + exact-ID metadata for deceased/off-roster heroes without mutating `HeroSnapshot.Gender`, wire live `HeroGenders` refresh into `SocialWindow`, and add `HeroGenderResolverTests` (`G01–G04`).
- [x] **Bridge F4 → F5 (`561f580`, `812c826`):** Remove `· +N` secondary-role suffix from `LookupDetailFormatter.FormatRelationColumn`, add `FormatCompactFactLabel` (compact `lookup.role.cousin` across all 6 locales, lineage/source/timing moved to Details, Full/Half and gender preserved), and add `U01–U04` regressions. Companion guide (`01ba3f3`) checked: already points users to Details for qualifiers and contains no `+N` copy.
- [x] **Server F6 (`c8975ad`, test-only):** Add `ExtendedKinRepairRegressionTest` (`R01–R04`) locking D20 directional score preservation and `BEST_FRIEND` ceiling without changing gameplay rules.

## 4. Verification & Steam QA

- [x] Contract (`hero-ai-contract`): `openspec validate scope-lookup-to-present-and-deceased-heroes --strict`, `openspec validate resolve-native-hero-identities --strict`, `.\gradlew.bat apiCheck jvmTest compileKotlinWasmJs`, and `node scripts/check-seams.mjs` all passed.
- [x] Server (`hero-ai-server`, `c8975ad`, Room v15, sibling Contract): full `.\gradlew.bat test --rerun` from fresh JUnit XML: **`discovered=333, passed=329, skipped=4` (opt-in benchmarks), `failures=0, errors=0`**.
- [x] Bridge (`game-bridge`, `812c826`): `dotnet test tests/Hvtk.Bridge.Tests -c Release` passed (**271/271**); Release builds of `Hvtk.Bridge.Plugin`, `Hvtk.Sidecar.Host`, and `Hvtk.Social.UI` passed with **0 Warnings, 0 Errors**.
- [ ] Nero Nguyen verifies Guandu 200 & Ma Chao on Steam (isolated backup profile: Cao Pi hides Cao Kai/Huan, Cao Fang direct lookup empty, Cao Zhi once as `Full Brother`, Cao Ang & Cao Song `†`, Cao Chong `WJ7` active, Sun Quan hides Sun He/Sun Hao/Sun Liang, Cao Hong ↔ Cao Ren shows `Cousin` / `Fellow retainer` with `+1100` `BEST_FRIEND` and full Details without repeat repair after clean tick, and Ma Chao campaign switch).
