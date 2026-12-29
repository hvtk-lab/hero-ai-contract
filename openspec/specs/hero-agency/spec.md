# hero-agency Specification

## Purpose

Define the evidence and choices a Hero AI design must preserve when explaining individual action or restraint. These are design criteria for future behavior. They do not assert that a runtime decision engine has shipped.

## Requirements

### Requirement: Reasons to reconsider

The agency model SHALL support personal pressure, external requests, recognized situations, ongoing commitments and routine responsibilities as independent reasons to reconsider. It SHALL allow the hero to weigh competing motives, relationships and institutional constraints before choosing whether to act.

#### Scenario: Conflicting impulses
- **WHEN** a resentful officer is responsible for a besieged city
- **THEN** the design permits deferring a confrontation while retaining the grievance and its cause

#### Scenario: An urgent request
- **WHEN** a courier delivers an urgent order before the next routine review
- **THEN** the officer can consider the order without any personal pressure reaching a threshold

### Requirement: Time and perspective

A decision explanation SHALL distinguish occurrence, access to information, recognition and response, preserving uncertain times and relying only on evidence available to the hero. Capability MAY change interpretation of available clues.

#### Scenario: A warning arrives late
- **WHEN** a skilled administrator hears of a shortage after the relief route closes
- **THEN** their options reflect the delay and their skill supplies no earlier knowledge of the report

### Requirement: Commitments and independent participants

The model SHALL keep intentions, promises, proposals, responses and confirmed outcomes distinct. It SHALL permit interrupted plans and require renewed authority and availability checks before a consequential action.

#### Scenario: Two officers request one convoy
- **WHEN** the first allocation leaves no convoy for a second plan
- **THEN** the second plan can adapt, wait or fail without recording a second successful dispatch

#### Scenario: A challenge is won
- **WHEN** a contestant wins a rival challenge
- **THEN** the contest result leaves each participant's personal choices independent and establishes no romantic bond by itself

### Requirement: Consequences belong to informed viewers

The design SHALL distinguish private experience, participant knowledge, witnesses and later reports. It SHALL separate temporary relief from lasting judgments and player notification from who learned what.

#### Scenario: Private warning
- **WHEN** an adviser privately warns the ruler
- **THEN** an absent rival receives no knowledge from that conversation unless a later source conveys it

### Requirement: Bounded reactions and consistent history

The design SHALL allow deferred reactions, fair contention and silent background activity. It SHALL prevent duplicate observations from creating repeated rewards or experiences and remove consequences learned only on a discarded timeline.

#### Scenario: A repeated report and an earlier save
- **WHEN** the same report is synchronized twice and a save predating its delivery is restored
- **THEN** the hero has at most one experience from the delivery before restoration and none from it afterward, with dependent plans reconsidered
