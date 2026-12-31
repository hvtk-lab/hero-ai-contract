## ADDED Requirements

### Requirement: Directed family sources
The Bridge SHALL report readable scenario and supported live family observations separately per owner. Each father, mother, child and sibling source SHALL distinguish unavailable from complete empty. Readers SHALL preserve conflicting roles, unresolved siblings and supplied unmapped role codes independently of sworn ties and the normalized role map.

#### Scenario: Separate directions
- **WHEN** child-A lists parent-B as father and the parent independently lists the child
- **THEN** each role describes its target, and replaying only the first owner's read in a fresh campaign supplies no reverse evidence

#### Scenario: Partial read after a known parent
- **WHEN** a live father read fails while the mother's slot is complete empty and the scenario still names the father
- **THEN** the live father slot is unavailable, earlier evidence remains and the other two observations retain their separate meanings

#### Scenario: Unresolved or competing roles
- **WHEN** a sibling entry lacks a sex-specific label, an unknown role code is supplied or another slot names the same target
- **THEN** the evidence survives without selecting a winner or inferring a role from an oath, level or player stage

#### Scenario: Older bridge
- **WHEN** a legacy tick includes only normalized roles
- **THEN** those roles still reconcile and neither family source gains a fabricated reading

### Requirement: Family observation history
The server SHALL retain changes to family evidence and coverage by campaign, owner, source, target and observed game day. It SHALL preserve earlier reports through failed or empty reads, ignore duplicate deliveries and exclude later history on rewind.

#### Scenario: Retry, silence and empty source
- **WHEN** day 100 reports a father, the same batch repeats, day 101 loses that read and day 102 reports an empty father slot
- **THEN** one original report remains, followed by distinct unavailable and empty states, without revoking a bond or inferring when parentage began or ended

#### Scenario: Restore an earlier read
- **WHEN** a campaign reloads and then rewinds to day 100
- **THEN** only the day 100 state is active and a different campaign with identical hero IDs remains independent
