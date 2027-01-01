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

#### Scenario: Stale borrowed retainer never joins a new regular retainer as fellow retainer
- **WHEN** officer A is only retained in an `UNAVAILABLE` `BORROWED_RETAINERS` slot while the latest complete `HOUSEHOLD_RETAINERS` slot lists only officer B
- **THEN** neither A nor B sees the other as `FELLOW_RETAINER`, while independent ties such as shared live clans remain visible and Details only adds present-tense co-service text when `FELLOW_RETAINER` is `ACTIVE`

#### Scenario: Missing partner or intermediary family slot marks only dependent facts Last known
- **WHEN** a supported family path or full/half sibling classification depends on a slot whose latest coverage for its original owner is `UNAVAILABLE`
- **THEN** facts without a fresh alternative carry `LAST_KNOWN`, stale full/half certainty falls back to unresolved (`null`), `FAMILY_INCOMPLETE` appears once, unaffected links stay `ACTIVE`, and Bridge preserves both `Last known` and `Historical` when both apply

#### Scenario: Direct sibling role and shared parent collapse into one sibling fact
- **WHEN** officer A and officer B share a parent and A also declares B as `BROTHER` or `SISTER`
- **THEN** A's row for B contains a single `SIBLING`-group fact using the fresh explicit gendered code (without duplicating `SIBLING`), B's reverse row stays `SIBLING` unless independently supported, and stale gendered edges do not override a current `ACTIVE` sibling tie

