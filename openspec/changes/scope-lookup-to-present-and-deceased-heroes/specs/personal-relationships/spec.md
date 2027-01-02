## ADDED Requirements

### Requirement: Social Lookup visibility scopes to present and deceased heroes
Social Lookup MUST project only heroes whose resolved lifecycle status at the campaign cutoff is `ACTIVE` (present, including children) or `DECEASED`, while retaining `UNKNOWN` / `NOT_IN_PLAY` heroes internally inside the family graph for kinship, shared-child, and eligibility checks.

#### Scenario: Unborn catalogue relatives are hidden from Lookup
- **WHEN** a campaign cutoff has `Sun Quan` (`ACTIVE`) and unborn descendants (`Sun He`, `Sun Hao`, `Sun Liang`) whose directory status is `NOT_IN_PLAY` or absent
- **THEN** none of the unborn heroes appear in Lookup rows, counts, filters, Details, or direct `journal(heroId)` queries, and Lookup emits zero `NOT_IN_PLAY` rows

#### Scenario: Hidden common ancestors and shared children remain active in the internal graph
- **WHEN** two `ACTIVE` heroes share an `UNKNOWN` / `NOT_IN_PLAY` parent or shared child in recorded family evidence
- **THEN** kinship derivation, proposal eligibility, and shared-child bond protection still evaluate using the hidden node without exposing the hidden node's name or ID in Lookup

### Requirement: Pre-birth native Death evidence suppresses premature DECEASED status
When Bridge reports `preBirthDeathHeroIds` on `DayTickEvent`, Server MUST persist the per-campaign pre-birth flag on the hero directory timeline, keep the hero hidden (`NOT_IN_PLAY` internally), and exclude it from effective `deceasedHeroIds` before simulation until the hero is observed `ACTIVE` or a rewind reverts the evidence.

#### Scenario: Unborn hero marked Death before birth year remains hidden past birth year
- **WHEN** a hero with `birthYear > gameYear` is reported in `preBirthDeathHeroIds` (e.g. Cao Kai `WJ1005215` born 205 observed in year 200) and later ticks advance past 205 with raw `Death` still reported
- **THEN** the hero remains hidden (`NOT_IN_PLAY` internally, no `†` in Lookup) and triggers zero `PARTNER_DIED` events or native repair commands until observed `ACTIVE`

#### Scenario: Invalid overlapping pre-birth death payloads are rejected before persistence
- **WHEN** a `DayTickEvent` contains blank IDs or an ID present in both `preBirthDeathHeroIds` and either `deceasedHeroIds` or active `heroes`
- **THEN** deserialization/validation rejects the batch before persistence while legacy `heroes` overlapping `deceasedHeroIds` continues to prioritize `ACTIVE`
