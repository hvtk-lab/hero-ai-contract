## 1. Server Visibility & Regressions (`a0ef6ea` → `e97fd15`)

- [x] Gate `SocialLookupProjector`, direct `SocialOverviewService.journal` queries, and `SocialOverviewService.overview` (Dashboard, limit 50 after visibility) unconditionally through `SocialLookupProjector.isLookupVisibleStatus` (`ACTIVE` or `DECEASED` only, even when directory is empty, L-R2/L-R3), preserving full internal family graph and shared-child protection.
- [x] Lock Crush writes (`setCrush(true)` and `journal().canMarkCrush`) to `ACTIVE` targets via `SocialLookupProjector.isCrushMarkableStatus` (HTTP `400 cannot_crush_target`, zero DB writes for hidden/`DECEASED`/unknown IDs), filter returned `isCrush`/`crushHeroIds` to visible heroes, and keep `setCrush(false)` able to remove legacy marks cleanly (L-R1).
- [x] Update `reviewR3` to assert internal `NOT_IN_PLAY` directory status with zero emitted Lookup rows until runtime hero becomes `ACTIVE` or `DECEASED`.
- [x] Add `HeroLifecycleVisibilityTest` (`L01–L09`, `lr1`, `lr3`, `lr2`, and positive controls) + HTTP route test and verify full Server suite from fresh XML (**`discovered=322, passed=318, skipped=4` (opt-in benchmarks), `failures=0, errors=0`**).

## 2. Bridge UI & Companion (`da34b4b`, Companion `feat/resolve-native-hero-identities`)

- [x] Remove `StatusIcons.Inactive`, `lookup.status.inactive` across 6 locales, `Not in play` legend/Details tag, and `!canJump` inactive fallback in `SocialWindow.cs`.
- [x] Add defensive `LookupDetailFormatter.VisibleConnections` filter for legacy `NOT_IN_PLAY` payloads (`L11`, `262/262` Bridge tests + 3 Release builds clean).
- [x] Update Companion guide locale strings (`en`, `ja`, `ko`, `vi`, `zh-Hans`, `zh-Hant`) to list `(You, Deceased)` status icons.

## 3. Verification & Steam QA

- [x] Validate OpenSpec strict (`resolve-native-hero-identities` and `scope-lookup-to-present-and-deceased-heroes`), `apiCheck jvmTest compileKotlinWasmJs`, and `scripts/check-seams.mjs`.
- [ ] Nero Nguyen verifies Guandu 200 on Steam (Sun Quan hides Sun He/Sun Hao/Sun Liang; Cao Chong `WJ7` visible without `†`; truly deceased shows `†`; legend shows only `You` and `Deceased`).
