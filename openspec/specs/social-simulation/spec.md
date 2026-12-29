# social-simulation Specification

## Purpose

Define how the server initializes social state, schedules encounters and applies decay. These runtime guarantees describe server decisions. The [feature map](../../feature-map.md#capability-coverage) identifies the reviewed release and tests. A resulting command still requires separate confirmation in game.

## Requirements

### Requirement: Initialize social state
On the first populated roster the simulation SHALL preserve explicit sworn or spouse roles when historical affinity also applies.

#### Scenario: Conflicting history
- **WHEN** a sworn pair also has historical friendship
- **THEN** the pair retains its oath during initialization

### Requirement: Schedule visits
The simulation SHALL use the configured interval and bound catch-up work and pair quotas.

#### Scenario: Missed intervals
- **WHEN** the elapsed time exceeds the catch-up limit
- **THEN** only the allowed number of missed rounds run

### Requirement: Resolve social encounters
The simulation SHALL weight eligible pairs using their context, avoid assigning the same hero twice in a round and distinguish harmony from conflict.

#### Scenario: NPC harmony
- **WHEN** an interaction between two NPCs resolves as harmony
- **THEN** their simulated affinity and social compatibility increase without a player adjustment command

### Requirement: Respect conflict settings
A tick SHALL use its settings snapshot and respect disabled conflicts even for hostile pairs.

#### Scenario: Conflict disabled
- **WHEN** a hostile pair meets with conflict set to none
- **THEN** the interaction cannot produce an argument

### Requirement: Preserve special roles
Ordinary friendship progression SHALL preserve special roles and SHALL NOT issue a native role command solely for an ordinary friendship promotion.

#### Scenario: Ordinary promotion
- **WHEN** an ordinary pair crosses a friendship promotion boundary
- **THEN** the friendship stage changes without a set-relation command

### Requirement: Decay eligible metrics
Monthly decay SHALL handle eligible metrics independently and exempt blood relatives, sworn siblings and spouses.

#### Scenario: Protected bond
- **WHEN** a sworn pair reaches a decay tick after inactivity
- **THEN** decay leaves their metrics unchanged

### Requirement: Guard pending changes
The simulation SHALL protect a pending bond update from reconciliation against a stale roster.

#### Scenario: Snapshot before acknowledgment
- **WHEN** the sampled roster predates the pending bond change
- **THEN** the sample does not undo the pending change
