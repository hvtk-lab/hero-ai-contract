## 1. Contract & OpenSpec

- [x] Update `hero-ai-contract/AGENTS.md` and `docs/engineering/seams/milestone-2-relationship-graph.md` for `#69`
- [x] Add `SocialJournalDto` and `social/lookup/*` DTOs, unit tests, golden fixture `fixtures/v1/social-journal-dto.json`, and API baseline
- [x] Run Contract verification (`apiCheck`, `jvmTest`, `compileKotlinWasmJs`, `check-seams.mjs`, `openspec validate --strict`)

## 2. Server

- [x] Add `hero_directory` entity, DAO, and Room `11 → 12` `@AutoMigration` with rewind and diff-only upsert
- [x] Add `SocialLookupProjector` and update `SocialOverviewService.journal` to return `SocialJournalDto`
- [x] Add unit, integration, rewind/isolation, and roster-scale performance tests and run full Gradle suite

## 3. Bridge

- [x] Mirror `SocialJournal` / `SocialLookup` wire types in `Hvtk.Bridge.Core` and golden fixture parity tests
- [x] Expand `HeroInterop.ReferencedNames` across family, clan, and household snapshots and plumb `HeroGender` via `SocialSession`
- [x] Update `LookupDetailFormatter`, `SocialWindow` (full-width 6-filter bar, 10 rows, Details view), and six locale files
- [x] Run `dotnet test` and build Plugin, Sidecar Host, and Social UI

## 4. Player Guide & Verification

- [x] Sync six-locale player guide content in `game-companion` and run guide build/checks
- [ ] In-game Steam verification on both skins and six locales (Nero Nguyen)
