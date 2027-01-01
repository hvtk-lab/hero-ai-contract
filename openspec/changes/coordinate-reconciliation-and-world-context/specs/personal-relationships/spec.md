## ADDED Requirements

### Requirement: Transaction-local relationship reconciliation

The Server SHALL evaluate relationships from campaign-scoped evidence and current working state within one transaction. DayTick SHALL complete reconciliation and pending choice withdrawal before simulation or a subsequent reply in the same batch. Scenario proof SHALL become externally visible only after commit and SHALL respect campaign, epoch and reply date.

#### Scenario: Later checks observe earlier stages in the same tick

- **GIVEN** a DayTick records a new lifecycle episode and evidence that disqualifies a pending proposal
- **WHEN** the repair and withdrawal stages run before a reply in the same batch
- **THEN** any queued repair references the persisted episode and the reply cannot accept the withdrawn proposal

#### Scenario: A batch with replacement scenario proof fails

- **GIVEN** an active session has previously committed scenario proof
- **WHEN** a later batch records replacement proof but fails before commit
- **THEN** the replacement is unavailable to subsequent requests and an identical-epoch session replay preserves the previous proof

### Requirement: Directed score availability in Social Lookup

The Server SHALL preserve the measured score in the selected direction on every visible Lookup row. The absence of a score SHALL remain distinguishable from measured zero. A neutral score alone SHALL NOT qualify a row for display.

#### Scenario: A structural tie qualifies a row with a measured zero

- **GIVEN** a pair qualifies through a visible structural tie and has measured scores of zero and forty in opposite directions
- **WHEN** Lookup selects each participant in turn
- **THEN** the row shows the measured score for the selected direction in each response
