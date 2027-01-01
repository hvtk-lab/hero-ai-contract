## ADDED Requirements

### Requirement: Viewer-scoped Social Lookup projection
The server SHALL return a dedicated `SocialJournalDto` on `GET/POST /api/v1/social/journal` carrying a non-null `SocialLookupDto` for hero-specific Lookup queries. Each real connected officer SHALL appear at most once, oriented from `selectedHeroId` to `partner` within `viewerHeroId`'s information boundaries. Unavailable scores SHALL omit `score` (`null`) while measured zero SHALL preserve `0`. Anonymous `placeholder:*` nodes, quarantined claims, and private NPC households SHALL stay excluded.

#### Scenario: Unscored relative and measured zero deceased sibling
- **WHEN** the selected officer has a live borrowed retainer with no stored relationship row and a deceased full sibling with a measured score of `0`
- **THEN** Lookup returns both partners once, with `score = null` for the borrowed retainer, `score.metrics.total = 0` and `partnerStatus = DECEASED` for the sibling, and independent filter memberships (`HOUSEHOLD` vs. `FAMILY`)

#### Scenario: Viewing another officer never leaks private household or hidden intermediaries
- **WHEN** the player inspects an NPC officer connected via a verified curated historical supplement and a shared clan
- **THEN** kinship facts reverse direction relative to the selected officer, carry `CURATED_HISTORICAL` only when the conclusion depends on curated edges, omit anonymous `placeholder:*` intermediaries, and include household roles only within the active player's personal household

#### Scenario: Missing live organization read retains Last known while scenario-only clan stays in Details
- **WHEN** the latest live household read is `UNAVAILABLE` after an earlier confirmed retainer observation, or two connected officers only share a `SCENARIO` clan record
- **THEN** the retained retainer fact carries `status = LAST_KNOWN` with a `HOUSEHOLD_INCOMPLETE` coverage notice, while a scenario-only clan tie carries `status = AT_SCENARIO_START` on an existing row without creating a row or matching `CLAN` by itself
