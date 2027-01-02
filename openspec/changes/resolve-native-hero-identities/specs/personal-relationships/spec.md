## ADDED Requirements

### Requirement: Resolve aliased heroes uniformly per campaign and cutoff

The Server MUST persist campaign-scoped, cutoff-aware hero identity aliases and coverage in Room v14 without rewriting stored historical evidence keys, and MUST build an immutable `HeroIdentityResolver` once per transaction in `WorldContextLoader.evidence`.

#### Scenario: Aliased historical and runtime IDs project as one active hero in Lookup and kinship
- **WHEN** campaign `A` has verified alias `WJ10112 -> WJ9` at cutoff day `D`, and Cao Pi (`WJ10104`) has family evidence referencing both `WJ10112` (historical `DECEASED`) and `WJ9` (runtime `ACTIVE`)
- **THEN** Social Lookup for `WJ10104` returns a single `ACTIVE` row for `WJ9` with merged family facts and no false `DECEASED` status
- **AND** querying `WJ9` or `WJ10112` resolves to the same person without self-edges or fabricated reverse observations
- **AND** another campaign `B` mapping `WJ11049 -> WJ0` never leaks into campaign `A`'s `WJ0`.

#### Scenario: Anomalous aliases are quarantined deterministically
- **WHEN** an alias set contains self-mappings, cycles, chains, or duplicate runtime targets
- **THEN** `HeroIdentityResolver` quarantines the anomalous entries independent of iteration order while preserving valid aliases and deferring automatic write actions on affected pairs.
