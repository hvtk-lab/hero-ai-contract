# native-social-observations Specification

## Purpose

Define the existing gameplay wire guarantees for native social observations. These govern representation of evidence, independently of simulated decisions.

## Requirements

### Requirement: Independent directed observations
A snapshot SHALL identify its owner and preserve outgoing levels, special roles and the player relationship as independent sources. A directed observation SHALL NOT establish the reverse observation.

#### Scenario: Different family roles
- **WHEN** the child's map lists the father and the father's map lists the child
- **THEN** the two entries retain FATHER and CHILD respectively, independently of attitude levels

#### Scenario: One-sided attitude
- **WHEN** A records a negative level toward B and B's complete map omits A
- **THEN** B's map contains neither a mirrored negative entry nor a fabricated zero

### Requirement: Source completeness
The wire SHALL distinguish unavailable sources from complete empty maps and explicit zero values. A receiver SHALL NOT treat a missing or null source as evidence that a prior role ended.

#### Scenario: Incomplete role capture
- **WHEN** the owner's roles cannot be resolved but outgoing levels are complete
- **THEN** the roles are unavailable for this observation and the levels can still be sent

#### Scenario: Explicit zero
- **WHEN** a complete outgoing map contains a zero level for one partner
- **THEN** that partner remains distinguishable from an absent key and from a map with no entries

### Requirement: Stage and level identity
The wire SHALL represent each observed stage or level with exactly one known value or unmapped code. Consumers SHALL derive a progression path only from a known stage.

#### Scenario: Unknown stage
- **WHEN** a readable player stage has an unmapped code and the level is known
- **THEN** the code and level survive decoding without assigning a path from the level

#### Scenario: Legacy payload
- **WHEN** a legacy hero snapshot lacks native social observations
- **THEN** it decodes with those observations unavailable
