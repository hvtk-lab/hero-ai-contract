## ADDED Requirements

### Requirement: Independent mutable bond observations
`NativeSocialSnapshot` SHALL support an optional `mutableBonds` map (`Map<HeroId, Set<BondType>>?`) reporting each partner's observed mutable bonds independently of normalized `specialRelations`. Absent or `null` SHALL mean unavailable; an empty map SHALL confirm no observed mutable bonds for that owner.

#### Scenario: Simultaneous blood role and mutable bond survive normalization
- **WHEN** an owner holds both a native blood role and a `SWORN_BOND` or `SPOUSE` bond with the same partner
- **THEN** `specialRelations` keeps the blood role while `mutableBonds` independently preserves the mutable bond

#### Scenario: Legacy snapshot decodes with mutableBonds unavailable
- **WHEN** a legacy `HeroSnapshot` omits `mutableBonds`
- **THEN** it decodes cleanly with `mutableBonds = null` without erasing prior rows

### Requirement: Explicit bond repair verification results
`BridgeAckCommandsRequest` SHALL support an optional `repairResults` list reporting explicit per-command Bridge verification statuses (`APPLIED`, `ALREADY_APPLIED`, `SUPERSEDED`, `INCOMPLETE`, `SKIPPED_PROTECTED`) so transport acknowledgment alone never establishes repair completion. Legacy `RevokeRelationCommand` SHALL reject `SPOUSE`.

#### Scenario: Partial or protected repair remains distinguishable from applied
- **WHEN** Bridge encounters a one-sided write failure or a newly discovered spouse during a queued repair
- **THEN** `repairResults` reports `INCOMPLETE` or `SKIPPED_PROTECTED` rather than `APPLIED`, and legacy `RevokeRelationCommand` continues rejecting `SPOUSE`

#### Scenario: Replaying an old repair against a new oath
- **WHEN** the loaded world after exit, reload, rewind or player change no longer matches the command’s optional `repairSnapshotId`
- **THEN** the Bridge SHALL return SUPERSEDED without touching the current bond or its levels. A legacy tick without this capability SHALL NOT authorize a new native repair.

#### Scenario: Repair delivery crosses a day boundary
- **WHEN** a repair arrives or retries during or after a later day capture in the same uninterrupted world
- **THEN** Bridge SHALL reuse the world repair ID, retain partial progress for that command and recheck live protections and readback before reporting success
- **AND** leaving the world SHALL discard partial progress and invalidate that ID
