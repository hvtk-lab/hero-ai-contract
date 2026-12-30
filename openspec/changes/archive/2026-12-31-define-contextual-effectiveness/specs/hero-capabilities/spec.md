## ADDED Requirements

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
