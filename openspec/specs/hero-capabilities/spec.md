# hero-capabilities Specification

## Purpose

Define how to distinguish a hero’s present ability, potential and the evidence used to assess them. These requirements describe design only.

## Requirements

### Requirement: Origin of ability

The design SHALL preserve a campaign individual's observed attributes separately from versioned definitions, scenario overrides and fallback values. It SHALL distinguish a missing reading from measured zero for each dimension.

#### Scenario: A generated officer

- **WHEN** a generated officer has only a Leadership reading and a reader supplies a default for missing Politics
- **THEN** Leadership remains usable, Politics is unknown and no catalogue character is assigned by name

#### Scenario: Conflicting starts

- **WHEN** a scenario supplies a different starting Strength and a blank Charisma field
- **THEN** the scenario Strength and catalogue Strength retain their origins and the blank establishes neither zero nor a confirmed initial Charisma

### Requirement: Potential and progress

The design SHALL keep talent, trained attributes, experience, progress indicators and discipline proficiency independent. It SHALL distinguish practice and personal learning from a measured gain and its cause.

#### Scenario: An encouraging bar

- **WHEN** Xun Yu has Politics 99, Politics talent 17 and a visible progress bar after a successful duty
- **THEN** the bar gives no exact experience, the talent guarantees no increment and the duty can inform his memory without a measured increase

#### Scenario: A later proficiency reading

- **WHEN** comparable Agriculture proficiency levels are 2 on day 10 and 3 on day 20 with several duties between them
- **THEN** the net gain belongs to that interval and remains unattributed without a link to a particular duty

### Requirement: Effective state and restoration

The design SHALL separate trained values from context-dependent readings and independent mastery tracks. It SHALL restore only evidence on the selected continuation at the cutoff and leave unobserved native fields unverified.

#### Scenario: Recovery during training

- **WHEN** a generated officer practices on day 10, effective Politics rises from 58 to 72 by day 15 after recovery and the first comparable follow-up proficiency reading arrives on day 20
- **THEN** the day 15 view permits a memory of practice and a changed effective value without proving a trained gain
- **AND** restoring day 15 excludes the day 20 reading and any assessment derived solely from it

#### Scenario: A new selection

- **WHEN** a different debate mastery is selected while only a combat progress total is available
- **THEN** the selection does not establish an increase in debate experience, a change of weapon skill or a shared pool
