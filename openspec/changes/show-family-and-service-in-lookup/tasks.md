## 1. Contract & OpenSpec

- [x] Update `hero-ai-contract/AGENTS.md` and `docs/engineering/seams/milestone-2-relationship-graph.md` for `#69`
- [x] Add `SocialJournalDto` and `social/lookup/*` DTOs, unit tests, golden fixture `fixtures/v1/social-journal-dto.json`, and API baseline
- [x] Add `ContractProtocol.VERSION = 2` handshake SSOT (F3), `SocialJournalDto.canMarkCrush` (F6), and fix `hero_kin_sworn` scenario-only clan filter in golden fixture (F5)
- [x] Run Contract verification (`apiCheck`, `jvmTest`, `compileKotlinWasmJs`, `check-seams.mjs`, `openspec validate --strict`)

## 2. Server

- [x] Add `hero_directory` entity, DAO, and Room `11 → 12` `@AutoMigration` with rewind and diff-only upsert
- [x] Add `SocialLookupProjector` and update `SocialOverviewService.journal` to return `SocialJournalDto`
- [x] Add unit, integration, rewind/isolation, and roster-scale performance tests and run full Gradle suite
- [x] Fix F1 (fellow-retainer co-service), F2 (path-level family freshness & coverage), and F4 (single deduplicated sibling fact) with regression tests
- [x] Fix F2a (freshness separation for parent role and lineage) and F4a (block legacy sibling fallback after stale direct slot) with regression tests
- [x] Wire `ContractProtocol.VERSION` in `SessionService` and `/ready` (F3), verify fixture parity (F5), and enforce shared Crush kinship eligibility + DayTick sweep (F6)

## 3. Bridge

- [x] Mirror `SocialJournal` / `SocialLookup` wire types in `Hvtk.Bridge.Core` and golden fixture parity tests
- [x] Expand `HeroInterop.ReferencedNames` across family, clan, and household snapshots and plumb `HeroGender` via `SocialSession`
- [x] Update `LookupDetailFormatter`, `SocialWindow` (full-width 6-filter bar, 10 rows, Details view), and six locale files
- [x] Run `dotnet test` and build Plugin, Sidecar Host, and Social UI
- [x] Fix F1 (`LAST_KNOWN` fellow-retainer Details note) and F2 (combined `Last known` + `Historical` label) with regression tests
- [x] Enforce `WireProtocol.Version = 2` handshake & hero-scoped `Lookup` guard (F3), wire `CanMarkCrush` (F6), add Details scroll container (F7), and refine vi/ja fellow-retainer wording (F8)

## 4. Player Guide & Verification

- [x] Sync six-locale player guide content in `game-companion` and run guide build/checks
- [x] Verify six-locale player guide wording for F8 and guide build
- [ ] In-game Steam verification on both skins and six locales, plus Workshop screenshot refresh (Nero Nguyen)
