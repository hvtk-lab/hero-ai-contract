# battle-consequences Specification

## Purpose

Define which officers share a battle memory and which pairs receive comrade effects. These runtime guarantees describe server decisions. The [feature map](../../feature-map.md#capability-coverage) identifies the reviewed release and tests. A resulting command still requires separate confirmation in game.

## Requirements

### Requirement: Record a shared battle
A structured two-sided battle with eligible participants SHALL produce one shared memory across sides and calculate comrade adjustments only within each side.

#### Scenario: Opposing groups
- **WHEN** two allied officers face two opposing officers
- **THEN** one memory covers all four and only the two same-side pairs receive comrade adjustments

### Requirement: Handle small encounters
The processor SHALL skip battles with fewer than two distinct participants.

#### Scenario: Repeated participant
- **WHEN** the only officer appears twice
- **THEN** there is no battle memory or comrade adjustment

### Requirement: Distinguish participation
An NPC-only defeat SHALL allow same-side bond effects without notifying the player as a participant.

#### Scenario: NPC loss
- **WHEN** two NPC comrades lose a battle without the player present
- **THEN** their bond outcome is processed without a player participation notification
