# Faction membership and allegiance

## Purpose

Define how the design represents official service, political commitments, changes of sides and contested judgments. These scenarios describe future behavior.

## ADDED Requirements

### Requirement: Political standing
The design SHALL distinguish dated faction membership, independent standing, unknown status, position, appointment, duty, participation, availability and influence. It SHALL support one ordinary active formal faction by default while preserving evidenced exceptions and competing claims.

#### Scenario: A borrowed commander
- **WHEN** an officer serves Cao Cao, commands an allied contingent temporarily and privately supports Liu Bei
- **THEN** the assignment and commitment alone grant no second membership or standing authority
- **AND** a documented competing claim can coexist with the confirmed service without silently replacing it

#### Scenario: A missing officer
- **WHEN** an officer disappears from a city list
- **THEN** the absence alone establishes neither independence nor defection
- **WHEN** a resignation and subsequent period without service are confirmed
- **THEN** the independent officer can retain political commitments and seek a new employer

### Requirement: Political judgment over time
The design SHALL allow concurrent, conditional allegiances with different targets, strength, limits and stability. It SHALL distinguish legitimacy, confidence and evolving convictions from native Loyalty, Honor, Alignment, personal attitudes and intentions.

#### Scenario: A limit to support
- **WHEN** Xun Yu trusts Cao Cao to govern but believes a proposal threatens the Han
- **THEN** he can oppose that proposal while supporting Cao Cao in other matters and later reconsider as he learns what happened

#### Scenario: A higher reading
- **WHEN** Zheng Hun's faction remains Cao Cao while Loyalty changes from 95 to 180 across several changes
- **THEN** preserve both readings without assigning a cause, a new private commitment or a second reward

### Requirement: Conflict and compliance
The design SHALL preserve individual choice under competing duties, clan pressure and institutional rules. It SHALL distinguish declarations, beliefs, promises, intentions, conduct and observers' conclusions. Pre-execution resistance SHALL require a supported opportunity.

#### Scenario: An order to send grain
- **WHEN** a governor's kin across the border request grain and the ruler orders the same supply dispatched north
- **THEN** a loyal governor with discretion may seek different terms and a hostile one may comply to avoid suspicion
- **WHEN** the game has already dispatched the grain
- **THEN** the dispatch stands and a later protest cannot become an earlier refusal

### Requirement: Consent and concealed service
The design SHALL distinguish sponsors, agents, candidates, affected parties, terms, consent, custody, acceptance and confirmed service. It SHALL preserve concealed principals, authorization and disclosure separately from formal membership and observers' suspicions.

#### Scenario: A captive protects dependents
- **WHEN** a captive accepts a recruiter's offer under threat and service begins later
- **THEN** retain the pressure, agreed protections and actual start independently of release, personal bonds and household admission
- **AND** years of protection can foster genuine commitment without erasing the coercion

#### Scenario: An authorized deception
- **WHEN** an officer publicly promises a rival support during a secret mission authorized by the ruler
- **THEN** a witness may suspect defection without learning the mandate or confirming any change of membership

### Requirement: Individual outcomes of political change
The design SHALL distinguish departure, destination, route and cause across service episodes. It SHALL preserve a collective transition and each supported individual result independently of awareness, willingness and private obligations.

#### Scenario: A governor rebels
- **WHEN** a rebellion transfers a city and two named officers while a third officer's status is unavailable
- **THEN** retain both confirmed transfers even if one officer was coerced and leave the third officer's position unresolved
- **AND** private forces, family property and personal commitments each need their own evidence

#### Scenario: A return to politics
- **WHEN** a former officer joins a rival after years of confirmed retirement
- **THEN** preserve both episodes and the interval without classifying the earlier retirement as defection

### Requirement: Accusations and memory
The design SHALL separate conduct, obligations, accusations, rulings, consequences and personal reputations. It SHALL restore political facts, knowledge, memories, intentions and pending work at the selected continuation and cutoff.

#### Scenario: Permission kept private
- **WHEN** Guo Jia misses a 202 agreement permitting Xun Yu's departure, hears of his exit in 203 and forgets the source
- **THEN** he can still believe Xun Yu betrayed the faction and oppose his reappointment in 205 without any formal charge
- **WHEN** the terms reach him in 207
- **THEN** he may revise his belief while the earlier opposition remains part of his history
- **WHEN** the campaign returns to 204
- **THEN** the agreement, actual departure and mistaken belief remain, excluding the later opposition, disclosure and plans based on them
