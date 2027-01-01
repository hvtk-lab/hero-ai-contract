## ADDED Requirements

### Requirement: Independent mutable bond snapshot
The wire SHALL replace collapsed `specialRelations` and `mutableBonds` fields on `NativeSocialSnapshot` with `bonds: NativeBondSnapshot?` containing independent nullable `sworn`, `romance`, and `spouse` slots plus optional `unclassifiedRomance: Set<HeroId>?`. Each slot SHALL reject self-references, and `romance` SHALL carry only `BELOVED` or `LOVER` values.

#### Scenario: One bond slot fails while others succeed
- **WHEN** `sworn` and `spouse` read successfully but `romance` (or auxiliary `spouse` data needed to separate married spouses) is unavailable
- **THEN** `bonds` carries `sworn` and `spouse` while `romance` is omitted (`null`), never serialized as an empty map

#### Scenario: Unmarried romance subtype cannot be proven
- **WHEN** `romanticIds` and `spouseIds` both read successfully and a partner is confirmed unmarried-romantic but stage classification is unavailable or ambiguous (including NPC–NPC pairs and unknown stage codes)
- **THEN** that partner is emitted in `unclassifiedRomance` (never guessed as `LOVER` or treated as `EMPTY`), while other classified partners remain in `romance`

#### Scenario: Nonempty unclassifiedRomance without romance map is rejected
- **WHEN** a payload carries a non-empty `unclassifiedRomance` while `romance` is `null` or omitted
- **THEN** DTO validation rejects the contradictory payload before ingestion without mutating stored bond evidence or advancing batch receipts

#### Scenario: All bond slots unavailable
- **WHEN** `sworn`, `romance`, and `spouse` are all unavailable
- **THEN** `bonds` is omitted (`null`) on the wire

#### Scenario: Empty confirmed bond slots
- **WHEN** all three sources read empty
- **THEN** `bonds` contains empty collections distinct from unavailable `null`

### Requirement: Protocol v3 handshake enforcement
Bridge and Server SHALL advertise and require `protocolVersion = 3` at `/ready` and `/api/v1/session/sync` before ingesting events.

#### Scenario: Protocol mismatch rejected before ingest
- **WHEN** a v2 Bridge connects to a v3 Server or a v3 Bridge probes a v2 Server
- **THEN** readiness or session sync rejects the mismatch without mutating stored campaign state

### Requirement: Retired mixed enum on active wire
Active wire payloads SHALL NOT expose `SpecialRelationType`, `specialRelations`, `mutableBonds`, or `specialRole`. `SocialRelationshipDto` SHALL carry `bond: BondType?` and directed `familyFacts: List<LookupFactDto>` oriented from `heroA` to `heroB`.

#### Scenario: Overview carries bond and family facts separately
- **WHEN** `heroA` and `heroB` are both siblings and sworn companions
- **THEN** `SocialRelationshipDto` emits `bond = SWORN_BOND` alongside `familyFacts` containing the directed sibling fact without collapsing either
