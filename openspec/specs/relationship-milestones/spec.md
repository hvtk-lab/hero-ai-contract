# relationship-milestones Specification

## Purpose

Define when the server can establish a special relationship or request a player decision. These runtime guarantees describe server decisions. The [feature map](../../feature-map.md#capability-coverage) identifies the reviewed release and tests. A resulting command still requires separate confirmation in game.

## Requirements

### Requirement: Evaluate eligible milestones
Monthly processing SHALL evaluate confession, marriage and sworn proposals against existing roles and eligibility.

#### Scenario: Conflicting oath
- **WHEN** a proposed sworn partner is already a native lover even though the local role is stale
- **THEN** the oath is blocked

### Requirement: Respect independent player settings
Disabling player proposals SHALL leave eligible NPC-only milestones available. Muting NPC milestone banners SHALL preserve the bond and journal record.

#### Scenario: Muted milestone
- **WHEN** an eligible NPC pair forms an oath with NPC milestone notifications disabled
- **THEN** the relationship and journal entry remain and no banner appears

### Requirement: Resolve player choices
A proposal requiring a player answer SHALL create a pending choice and validate the answer against the current relationship.

#### Scenario: Changed eligibility
- **WHEN** the player accepts a pending oath after the partner becomes a spouse
- **THEN** the conflicting oath is rejected

### Requirement: Handle rivals
A qualifying suitor pursuing a shared crush SHALL trigger a player choice. Rejection SHALL block the suitor for a cooldown and record the decision.

#### Scenario: Player rejects a rival
- **WHEN** the player selects rejection in a pending rival choice
- **THEN** the suitor is blocked, the cooldown starts and a memory and notification are produced
