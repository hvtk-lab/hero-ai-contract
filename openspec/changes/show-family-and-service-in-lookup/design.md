## Context

See [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) and approved decisions D1–D7 for Issue `#69`.

## Goals / Non-Goals

- **Goals:** Surface unscored family, clan, and player household ties in Social Lookup with viewer-scoped boundaries, real world-truth deceased/not-in-play hero persistence (`hero_directory`, Room `11 → 12`), clean dedicated `SocialJournalDto` wire boundary, full-width 6-filter bar + 10-row layout + read-only Details panel in Bridge, and synchronized six-locale UI + player guide copy.
- **Non-Goals:** No native relationship writes, no private NPC households, no family-tree screen, no proposal-eligibility changes, and no legacy dual-path Lookup fallback on `/api/v1/social/journal`.

## Decisions

1. **Dedicated `/journal` DTO (`SocialJournalDto`):** Keeps `/api/v1/social/overview` (`SocialOverviewDto`) dedicated to the Dashboard while `/api/v1/social/journal` returns `SocialJournalDto(lookup, recentEvents, isCrush, crushHeroIds)`. Nullable `SocialLookupScoreDto?` enforces an unambiguous distinction between unavailable score (`null` → `—`) and measured zero (`0`).
2. **Real hero directory (`hero_directory`, Room `11 → 12`):** `DayTickEvent` already sends `heroes`, `referencedHeroNames`, and `deceasedHeroIds`. Persisting real hero names and lifecycle status per campaign (`ACTIVE`, `DECEASED`, `NOT_IN_PLAY`) lets Server project deceased and not-in-play real relatives/clanmates without ever admitting `placeholder:*` anonymous nodes from curated genealogy packs. Updates only write changed/new rows to keep `DayTick` ingestion fast.
3. **Single-snapshot Server projection:** `SocialLookupProjector` reads one cutoff snapshot per source (`family_evidence`, `organization_evidence`, `relationships`, `special_relations`, `hero_directory`), prepares `PreparedFamilyEvidence` once, and expands only the bounded 5-hop neighborhood around `selectedHeroId` rather than scanning campaign-wide pairs.
4. **Thin Bridge display:** Server computes row ordering, deduplication, filter membership, and safe reason/fact codes. Bridge formats display strings across six locales, applies captured `HeroGender` metadata (neutral fallback when absent), and uses a full-width 6-filter bar (`826` units, ~133 units per button) with 10 rows per page so all six locales and both skins fit without clipping.
