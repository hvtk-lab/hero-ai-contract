## Why

[Issue #69](https://github.com/hvtk-lab/hero-ai-contract/issues/69) surfaces directed family kinship (`#65`/`#66`), dated clan and player household service (`#67`), and verified curated historical ties (`#68`) inside Social Lookup (`Alt+U → Lookup → Connections`), including connections with no scored relationship. Today, `SocialOverviewService.journal` only queries stored `relationships` and `LookupDetailFormatter` hides neutral unscored ties, leaving relatives, clanmates, and household retainers invisible until scored.

## What Changes

- Add dedicated `SocialJournalDto` and `SocialLookupDto` wire models in `hero-ai-contract` for `GET/POST /api/v1/social/journal` (keeping `SocialOverviewDto` dedicated to `/api/v1/social/overview` without legacy dual-path lookup code), plus shared golden fixture `fixtures/v1/social-journal-dto.json`.
- Persist real world-truth hero names and lifecycle status (`hero_directory`, Room `11 → 12` `@AutoMigration`) in `hero-ai-server` from `DayTickEvent` (`heroes`, `referencedHeroNames`, `deceasedHeroIds`) with rewind support, and expand Bridge `HeroInterop.ReferencedNames` to cover real heroes referenced by family, clan, and household snapshots.
- Add `SocialLookupProjector` in `hero-ai-server` reading one atomic cutoff snapshot per source, combining family paths, organization/household roles, and scored relationships/bonds within player information boundaries while excluding anonymous `placeholder:*` curated nodes and quarantined claims.
- Update Bridge `SocialWindow`, `LookupDetailFormatter`, `SocialSession`, and 6 locales (`en`, `zh-Hans`, `zh-Hant`, `ja`, `ko`, `vi`) to render the dedicated `SocialJournal` projection with a full-width 6-filter bar (`All · Bonds · Family · Clan · Household · Hostile`), 10 rows per page, separate `Details` view, and captured `HeroGender` display formatting.
- Update the six-locale player guide in `game-companion` to document the new Connections filters, unscored `—` vs. measured `0`, `Last known` / `Historical` qualifiers, and player-scoped `Household` view.

## Capabilities

### Modified Capabilities

- `family-relationships` gains Social Lookup projection requirements covering discoverability without scores, viewer-scoped perspective, historical attribution, missing-record `Last known` / `At scenario start` handling, real deceased/not-in-play hero directory persistence, and single-row multi-explanation display.

## Impact

Implements the `#69` slice of [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md). Follows the milestone ship-all-at-once clean-architecture rule in `hero-ai-contract/AGENTS.md`. Leaves native writes, private NPC households, proposal rules, `#32` intervention, and family-tree screens out of scope.

| Repository | Operation | Path | Reason |
|---|---|---|---|
| hero-ai-contract | Edit | `AGENTS.md` | Document clean per-milestone DTO policy (ship all at once). |
| hero-ai-contract | Edit | `docs/engineering/seams/milestone-2-relationship-graph.md` | Record `#69` wire, `hero_directory` (Room 11 → 12), and UI boundary. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/journal/SocialJournalDto.kt` | Dedicated `/api/v1/social/journal` response DTO. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/lookup/*.kt` | Clean typed Social Lookup projection, facts, filters, statuses, and notices. |
| hero-ai-contract | Add | `src/commonTest/kotlin/io/github/hvtklab/heroai/contract/social/SocialLookupContractTest.kt` | Verify unscored `null` vs. measured `0`, absent vs. empty lookup, and provenance. |
| hero-ai-contract | Add | `src/jvmTest/kotlin/io/github/hvtklab/heroai/contract/social/SocialJournalGoldenFixtureTest.kt` | Export and verify shared golden fixture `fixtures/v1/social-journal-dto.json`. |
| hero-ai-contract | Add | `fixtures/v1/social-journal-dto.json` | Shared golden fixture for Contract, Bridge, and Server. |
| hero-ai-contract | Edit | `api/contract.api` | Update Contract public API baseline. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/HeroDirectoryEntity.kt` | Persist real hero names and live/deceased/not-in-play status per campaign. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/HeroDirectoryDao.kt` | Cutoff-aware hero directory reads and rewind cleanup. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/HeroAiDatabase.kt` | Additive Room `11 → 12` `@AutoMigration`. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SocialLookupProjector.kt` | Single-snapshot Social Lookup projection with bounded kinship neighborhood. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SocialOverviewService.kt` | Return `SocialJournalDto` from `journal(...)` using `SocialLookupProjector`. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/SocialWire.cs` | Mirror `SocialJournal` and `SocialLookup` DTOs cleanly without legacy Lookup fallback. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/World/HeroInterop.cs` | Expand `ReferencedNames` across family, clan, and household snapshots. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Lifecycle/SocialSession.cs` | Expose captured `HeroGender` map to `Hvtk.Social.UI`. |
| game-bridge | Edit | `src/Hvtk.Social.UI/Windows/SocialWindow.cs` | Render full-width 6-filter bar, 10 rows, and read-only Details view. |
| game-bridge | Edit | `src/Hvtk.Social.UI/Formatting/LookupDetailFormatter.cs` | Format gendered/neutral kinship, household, clan, and Details lines from `SocialLookup`. |
| game-bridge | Edit | `src/Hvtk.Social.UI/Locales/*.json` | Sync six locales for new filters, roles, qualifiers, and Details copy. |
| game-companion | Edit | `guide/src/jsMain/resources/content/*.json` | Update six-locale player guide for Lookup filters and Details. |

> **Superseded clauses (`#81`):** Legacy blood fallback from `relationships.special_role` / `special_relations` and `SocialRelationshipDto.specialRole` are superseded by `social_bonds` and `SocialRelationshipDto.bond` + `familyFacts` under [`separate-family-and-social-bonds`](../separate-family-and-social-bonds/proposal.md). Lookup DTO shape, ordering, filters, and six-locale UI decisions remain intact.
