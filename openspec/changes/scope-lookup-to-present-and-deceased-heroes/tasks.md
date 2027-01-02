## 1. Server Visibility & Regressions (`a0ef6ea`)

- [x] Gate `SocialLookupProjector` and direct `SocialOverviewService.journal` queries through `SocialLookupProjector.isLookupVisibleStatus` (`ACTIVE` or `DECEASED` only when lifecycle directory is populated), preserving full internal family graph and shared-child protection.
- [x] Update `reviewR3` to assert internal `NOT_IN_PLAY` directory status with zero emitted Lookup rows until runtime hero becomes `ACTIVE` or `DECEASED`.
- [x] Add `HeroLifecycleVisibilityTest` (`L01–L09`) and verify full Server suite (`318` discovered, `314` passed, `4` opt-in benchmarks skipped, `0` failed, `0` errors) + Windows ZIP `scripts/smoke.py`.

## 2. Bridge UI & Companion (`da34b4b`, Companion `feat/resolve-native-hero-identities`)

- [x] Remove `StatusIcons.Inactive`, `lookup.status.inactive` across 6 locales, `Not in play` legend/Details tag, and `!canJump` inactive fallback in `SocialWindow.cs`.
- [x] Add defensive `LookupDetailFormatter.VisibleConnections` filter for legacy `NOT_IN_PLAY` payloads (`L11`, `262/262` Bridge tests + 3 Release builds clean).
- [x] Update Companion guide locale strings (`en`, `ja`, `ko`, `vi`, `zh-Hans`, `zh-Hant`) to list `(You, Deceased)` status icons.

## 3. Verification & Steam QA

- [x] Validate OpenSpec strict (`resolve-native-hero-identities` and `scope-lookup-to-present-and-deceased-heroes`), `apiCheck jvmTest compileKotlinWasmJs`, and `scripts/check-seams.mjs`.
- [ ] Nero Nguyen verifies Guandu 200 on Steam (Sun Quan hides Sun He/Sun Hao/Sun Liang; Cao Chong `WJ7` visible without `†`; truly deceased shows `†`; legend shows only `You` and `Deceased`).
