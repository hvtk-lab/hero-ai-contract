# campaign-history Specification

## Purpose

Define design guarantees for explaining a campaign across observations, participants and supported restores. Runtime coverage is tracked separately.

## Requirements

### Requirement: Evidence and historical state

The design SHALL retain dated states independently of recorded events, distinguish native and simulated facts, deductions and hypotheses, and preserve source, uncertainty and supported causal order. Recording time alone SHALL NOT establish occurrence order.

#### Scenario: A change between reads
- **WHEN** different Governors are observed on days 10 and 15 without a witnessed appointment
- **THEN** the change is bounded by those reads and its exact time, intermediate holders and authorizing actor remain open

#### Scenario: Conflicting accounts
- **WHEN** two witnesses name different sponsors and a roster becomes unreadable
- **THEN** both accounts retain their sources and the failed read establishes neither a sponsor nor a dismissal

### Requirement: Continuity of participants and episodes

The design SHALL distinguish character definitions, campaign individuals, organizational succession and individual episodes. It SHALL preserve unresolved references and the time an identity becomes known to each viewer.

#### Scenario: An officer returns
- **WHEN** a former Governor serves a second term under a successor
- **THEN** the same officer has two appointments and the successor's accession alone establishes no transfer of personal promises

#### Scenario: A messenger is identified later
- **WHEN** an officer learns on day 20 who carried a letter on day 10
- **THEN** a review of the officer's day 12 choices cannot use that identification

### Requirement: Restorable histories

The design SHALL restore world state, personal knowledge, development, commitments and pending work from the applicable histories at each supported cutoff, isolate divergent continuations and preserve the shared past of retained branches. Retention and forgetting SHALL preserve those restore guarantees.

#### Scenario: Before delivery and before forgetting
- **WHEN** an appointment occurs on day 10, Guo Jia learns on day 15 and forgets the exchange on day 90
- **THEN** day 12 includes the appointment without his later knowledge and day 20 restores his recollection
- **AND** a promise made only on another continuation is absent from both views

### Requirement: Reproducible decisions

With equivalent history, inputs and controlled uncertainty, the design SHALL reproduce decisions independently of replay and processing order. It SHALL allow distant heroes to develop at varying levels of detail.

#### Scenario: A distant adviser
- **WHEN** the same distant officers consider a scarce assignment with the same evidence and random choices in a different processing order
- **THEN** the order alone changes neither the winner nor the number of assignments

### Requirement: Ownership of consequences

The design SHALL identify authority and origin separately for each fact, action and consequence. Moving from observation to control SHALL require a single dispatcher, renewed eligibility and verification of the native result before credit or retry.

#### Scenario: A release is reported twice
- **WHEN** a captive's release and an observed gratitude change reach the server twice
- **THEN** the same change is counted once, the reverse attitude stays independent and a distinct personal intention can still arise

#### Scenario: A restored request
- **WHEN** an earlier command reopens but the native outcome is uncertain
- **THEN** the design retains conflicting evidence, checks authority and availability again and prevents a second dispatch while completion remains unresolved
