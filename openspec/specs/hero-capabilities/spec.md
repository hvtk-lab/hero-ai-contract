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

### Requirement: Provenance and access

The design SHALL distinguish a reference, grant, ownership, current access, authority and actual activation. It SHALL preserve independent sources and variants, including benefits that apply passively.

#### Scenario: An epithet mentions a strategy

- **WHEN** a description references a strategy absent from the observed list and a similarly named variant is available
- **THEN** the reference proves no grant and the variant inherits neither the other's cost nor its cooldown

#### Scenario: Two providers

- **WHEN** two officers provide the same strategy and one leaves the faction
- **THEN** the remaining source is evaluated under current conditions and any ongoing effect is checked separately
- **AND** two providers alone establish neither a doubled bonus nor uninterrupted access

### Requirement: Beneficiary and duration

The design SHALL scope each effect by applicable target, context and time. It SHALL distinguish requirements, committed costs, actual charges and cooldowns from the outcome of an action.

#### Scenario: A local benefit

- **WHEN** a passive city benefit is observed in Luoyang and the officer travels to Xuchang
- **THEN** applicability in Xuchang requires fresh evidence and the local effect may remain in Luoyang

#### Scenario: An instant action with a delayed result

- **WHEN** activation and a charge are confirmed but a recruitment result is pending
- **THEN** the cost stands independently of the recruit and the cooldown needs its own evidence before another use

### Requirement: Contextual effectiveness

The design SHALL keep proficiency, effective attributes, ratings, previews and results independent. It SHALL use an applicable native rating once, preserve unknown contributions and distinguish incomparable contexts.

#### Scenario: Agriculture in two places

- **WHEN** Xun Yu shows Agriculture 170 while traveling and 198 on Economy duty with two visible effects
- **THEN** preserve both contexts without applying the displayed bonuses again or inferring output, a trained gain or a universal combination rule

#### Scenario: Research has a dash

- **WHEN** Research proficiency is known and the duty panel shows a dash
- **THEN** the rating remains unavailable and neither prohibition nor a zero contribution follows

#### Scenario: A duel forecast

- **WHEN** aggregate combat prowess and debate defense are visible but a duel preview is unavailable
- **THEN** neither value substitutes for duel odds, a shared action point balance or a victory

### Requirement: Evaluator knowledge

The design SHALL ground each assessment in the evaluator's accessible evidence at the time, keep confidence separate from accuracy and allow distinct self-assessment, private judgment and communicated advice.

#### Scenario: A hidden talent

- **WHEN** the player sees a novice's exact talent and a governor has only a tutor's favorable letter
- **THEN** the governor can infer potential from the letter without knowing the score or the tutor's undisclosed motives

#### Scenario: One story repeated

- **WHEN** two officials knowingly quote the same report of a failed harvest
- **THEN** an evaluator aware of the common source can question their independence and still favor an experienced candidate

### Requirement: Posting horizon and opportunity cost

The design SHALL compare plausible alternatives for the same objective, including present ability, time to contribute, growth conditions, continuity and the consequences for vacated duties. It SHALL keep scarce support and replacement capacity bounded across the plan.

#### Scenario: One season or three

- **WHEN** only a veteran can meet an imminent sowing deadline but a later three-season posting permits supervised practice
- **THEN** the evaluator can recommend the veteran now and a trial for the novice later without claiming future growth or abandoning the court duty silently

#### Scenario: The same deputy twice

- **WHEN** supervising the novice and covering the veteran's court work each require the same deputy full time
- **THEN** a plan relying on both at once remains infeasible and the evaluator can compare a delayed start or another replacement

### Requirement: Recommendation and execution

The design SHALL distinguish perceived fit, hard constraints, motivation, authority, response and confirmed execution. It SHALL allow conditional advice, seeking evidence or deferral and require revalidation before acting.

#### Scenario: The mentor is recalled

- **WHEN** a mentor becomes unavailable after a conditional recommendation but before an appointment
- **THEN** the original recommendation retains its assumptions and the plan needs another review before dispatch
- **AND** no refusal, appointment or successful work follows from the recall alone

#### Scenario: An office changes without consultation

- **WHEN** a native appointment is already confirmed without a known response
- **THEN** record the appointment with willingness unknown and allow a later objection without inventing a prior veto

### Requirement: Review of decisions

The design SHALL preserve the original reasons, competing alternatives, uncertainty and review conditions for each choice. It SHALL allow later evidence to change future assessments without rewriting earlier actions and restore judgments independently of the underlying result.

#### Scenario: A lasting error about a harvest

- **WHEN** Guo Jia blames a novice in 202, forgets the messenger in 204, opposes the novice in 205 and learns of a flood in 206
- **THEN** he can revise his opinion while his earlier opposition stands
- **AND** restoring the end of 205 retains the belief and opposition without the forgotten source in his recollection or the later correction

#### Scenario: Equivalent candidates

- **WHEN** an evaluator replays a choice with the same candidates, evidence, prior commitments and controlled uncertainty in another processing order
- **THEN** iteration order alone changes neither the recommendation nor the number of appointments
