## ADDED Requirements

### Requirement: Social Lookup visibility scopes to present and deceased heroes
Social Lookup MUST project only heroes whose resolved lifecycle status at the campaign cutoff is `ACTIVE` (present, including children) or `DECEASED`, while retaining `UNKNOWN` / `NOT_IN_PLAY` heroes internally inside the family graph for kinship, shared-child, and eligibility checks.

#### Scenario: Unborn catalogue relatives are hidden from Lookup
- **WHEN** a campaign cutoff has `Sun Quan` (`ACTIVE`) and unborn descendants (`Sun He`, `Sun Hao`, `Sun Liang`) whose directory status is `NOT_IN_PLAY` or absent
- **THEN** none of the unborn heroes appear in Lookup rows, counts, filters, Details, or direct `journal(heroId)` queries, and Lookup emits zero `NOT_IN_PLAY` rows

#### Scenario: Hidden common ancestors and shared children remain active in the internal graph
- **WHEN** two `ACTIVE` heroes share an `UNKNOWN` / `NOT_IN_PLAY` parent or shared child in recorded family evidence
- **THEN** kinship derivation, proposal eligibility, and shared-child bond protection still evaluate using the hidden node without exposing the hidden node's name or ID in Lookup
