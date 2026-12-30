# Faction service and authority

[Relationship map](README.md) · [Personal bonds and households](personal-and-household.md)

**Phases 0A.3–0A.6.** A ruler can authorize a mission, an officer can carry it out, and a faction can receive the benefit. Keep all three identities even when the same hero fills several roles.

For the design, see [jurisdiction and delegation](jurisdiction-and-delegation.md) and [how orders reach officers](orders-and-accountability.md). See [activity participation](../activities/participation-and-lifecycle.md) for authority at each step and [effectiveness](../capabilities/effectiveness-and-modifiers.md) for the scope of a strategy.

**Evidence boundary.** The installed game files under `ThreeKingdom_Data/StreamingAssets` provide the vocabulary. `Language/English.json` describes interactions. The catalogues under `Json` identify titles and technologies. These sources leave authority checks, storage, side effects and timing open. The diagrams describe questions for the investigation.

| Section | Main distinction |
|---|---|
| [0A.3](#0a3-governance-and-authority) | An officer's title, rank and actual authority |
| [0A.4](#0a4-internal-affairs) | Work requested, who performs it and who benefits |
| [0A.5](#0a5-external-affairs) | Who authorized an action, who carried it out and who knows |
| [0A.6](#0a6-military-service-and-transitions) | Temporary command, availability and lasting changes of service |

## 0A.3 Governance and authority

```mermaid
flowchart LR
    R["Ruler"] -->|"Rules"| F["Faction"]
    F -->|"Administers"| D["Viceroy district"]
    V["Viceroy"] -->|"Appointed over"| D
    D -->|"Includes"| C["City A"]
    F -.->|"Possible direct administration"| B["City B"]
    G["Governor"] -->|"Governs"| C
    C -->|"Includes"| K["County"]
    M["Magistrate"] -->|"Administers"| K
    O["City officer"] -->|"Stationed in"| C
    O -->|"Performs"| T["Domestic duty"]
    O -->|"Temporarily serves in"| U["Military unit"]
    L["Commander"] -->|"Commands"| U
```

The diagram connects officials to jurisdictions. A county within a city does not prove that every city officer reports to its magistrate. Test direct orders, delegated permissions and territorial oversight separately.

| Fact | Example | Question it answers |
|---|---|---|
| Formal membership | Officer belongs to a faction | Whom does the hero officially serve? |
| [Political allegiance](political-allegiance.md) | Officer remains committed to the Han | Whom or what does the hero support? |
| Rank | Second rank | Which posts or titles can this officer qualify for? |
| Title | Marshal or Chancellor | What distinction, income or benefits were granted? |
| Appointment | Viceroy of a district, Governor of a city, Magistrate of a county | Where and when does the office apply? |
| Station and location | Posted in one city, visiting another | Where is the officer assigned and where are they now? |
| Duty | Agriculture, commerce, training or a commission | What is the officer doing and who assigned it? |
| Command | Commander, deputy, unit participant, private troops | Who can direct this operation and for how long? |
| Event participation | Same battle side, opponent, captor or captive | What happened between these heroes? |

Consider Xun Yu as Viceroy, Guo Jia as Governor of a city in his district and Cheng Yu as Magistrate of a county under that city. Removing Xun Yu from office ends the basis for district authority. Check faction service, household membership and sworn ties independently. A vacant office, a transferred city or a temporary military command can change who exercises authority without changing anyone's rank.
### Title, appointment and power

`OfficialRank.json` and `OfficialTitle.json` record separate concepts. The installed title catalogue contains 96 non-ruler entries. The English names below follow that file. For example, the game translates 丞相 as Prime Minister and 光禄勋 as Chancellor.

| Catalogue examples | Field to check | Open question |
|---|---|---|
| Emperor, King, Duke | Ruler flag | Does succession preserve or replace the title? |
| Prime Minister, Grand Minister, Grand General | Required rank 1 | Can two officers hold the same title? |
| Marshal (车骑将军), Chancellor (光禄勋) | Required rank 2 | Can the holder also govern a district or city? |

Trace who granted or revoked the title, who held it before and after, and which salary, army capacity, civil or military effects actually changed. Check whether title benefits grant command rights. The similar names 大都督 (a title) and 都督 (Viceroy) make a useful control.

### Loyalty, rewards and punishment

Separate faction membership, native Loyalty, household service and personal approval. Identify whether the loyalty value belongs to the officer's relationship with a ruler, faction or office. Record the issuer, recipient, equipment or merit changes, and any measured effect of rewards, sanctions or unpaid salaries. A score change alone cannot establish gratitude, resentment, [patronage](clans.md#how-influence-reaches-another-generation) or rivalry.

## 0A.4 Internal affairs

### Domestic duties and technology research

Two officers posted to one city may have different work, schedules and beneficiaries. For agriculture, commerce, security, construction and other duties, verify the native task catalogue and who can assign, cancel or complete each task.

```mermaid
flowchart LR
    A["Authorizing official"] --> P["Research project"]
    L["Host city"] --> P
    C["Contributor if observed"] --> P
    P --> B["Owner of the result"]
    P --> Q["Credit or merit if observed"]
```

The game text describes faction research in a city, a restriction on Viceroy research, cancellation and household technology. Compare `Technology.json` and `CityTechnology.json` with live project ownership. Verify who selects the project, who may override it, where points are spent and who receives benefits. A host city alone cannot establish ownership. Leave the executor unknown if the game exposes no assigned hero.

### Recruitment links a sponsor, an agent and a candidate

See [political transitions](political-transitions.md) for negotiation, coercion and disputed departures.

```mermaid
flowchart TB
    F["Hiring faction"] -->|"Sponsors"| A["Recruitment attempt"]
    R["Recruiting officer"] -->|"Approaches on its behalf"| A
    A --> C["Candidate"]
    C -->|"Declines or remains undecided"| W["No confirmed transfer"]
    W -.->|"Possible new attempt"| A
    C -->|"Accepts"| P["Await service evidence"]
    P -->|"Membership confirmed"| J["Faction service begins"]
    C -->|"Joins elsewhere"| X["Competing outcome"]
    J -.->|"Separate decision"| O["Office or duty"]
    C -.->|"Assess independently"| Y["Private commitments"]
```

**Example.** Cao Cao sends Xun Yu to recruit a free officer. If the officer joins Cao Cao's faction, Xun Yu remains the recruiter in that event. The recruit does not automatically become Xun Yu's personal retainer, direct subordinate, friend or debtor. A second faction can secure the candidate before Xun Yu returns.

| Situation | Minimum distinction to preserve |
|---|---|
| Free officer | Candidate availability, approach, result and actual start of service |
| Captive | Captor, custody, release and service are separate observations |
| Serving officer | Existing membership and any actual departure or defection. Verify whether an approach is possible in this context. |
| Repeat attempt | One mission can contain several attempts. Preserve the result of each without duplicating a hire. |
| Competing offers | Record the sponsor of each offer and the actual destination. A failed attempt need not be a personal rejection. |
| Returning officer | Keep earlier service dates and departure history distinct from the new appointment |
| Household invitation | Record the receiving family and scope. [One action can change service and faction](service-and-resources.md#obligations-and-control). Confirm each result independently. |

Questions for 0A.4 include who can initiate recruitment, how willingness differs from loyalty, whether a recommendation has a distinct sponsor, and whether success changes gratitude toward the recruiter, ruler or neither. Check which of these are observable before proposing any scoring formula.

## 0A.5 External affairs

### Diplomacy involves organizations and people

```mermaid
flowchart TB
    A["Faction A"] -->|"Authorizes"| N["Negotiation"]
    E["Envoy"] -->|"Represents A in"| N
    N -->|"Approaches"| B["Faction B"]
    P["Receiving official"] -->|"Participates in"| N
    E -.->|"Personal attitude"| P
    N -->|"If confirmed"| T["Agreement with terms and dates"]
    T -->|"Party"| A
    T -->|"Party"| B
```

**Example.** Cao Cao sends Xun Yu to negotiate a ceasefire. Xun Yu may have a close personal relationship with the receiving official. The ceasefire binds the factions. Its expiration does not establish personal hostility between the two negotiators.

| Scope | Keep distinct | Questions for 0A.5 |
|---|---|---|
| Faction standing | Diplomatic favor, support, conflict and other observed standings | Who owns each value? Does the reverse exist independently? Does no agreement imply anything about hostility? |
| Mission | Sponsor, authorizing official, envoy, counterpart, request and response | Can a delegate commit a faction? What happens on recall or a change of ruler? |
| Agreement | Parties, type, term, start, expiry, breach and renewal | Which rights change under an alliance or ceasefire? Can terms overlap? |
| Personal consequences | Meetings, promises, credit, blame or memory | Which effects are measured on heroes, households or factions? Which remain narrative possibilities? |

Record a proposal separately from a signed agreement. Retain a breach as an event with an actor, affected parties and date. Verify consequences such as passage rights directly. A temporary truce alone does not justify assuming an alliance, friendship or unrestricted travel.
### Schemes and attribution

The game describes three schemes. Record the ordering authority, acting officer, target city, individual targets, timing and observed outcome. A target may be an entire group of officers.

| Scheme | Game text | Keep separate |
|---|---|---|
| Rescue (解救) | An officer can rescue a captive who then travels to a destination | Captor, rescuer, sponsor, release, return and any observed gratitude |
| Assassination (谋害) | An attack can inflict a wound | Attempt, injury, death, attribution and later retaliation |
| Subversion (密谈, Secret Talk) | Talks can reduce one officer's loyalty or affect officers in a city | Measured loyalty change, withdrawal, recruitment attempt and actual new service |

```mermaid
flowchart TB
    S["Sponsor"] -->|"Orders"| A["Agent"]
    A -->|"Conducts secret talk"| T["Target officer"]
    T -->|"Measure separately"| L["Native Loyalty reading"]
    L -.->|"Possible later event"| W["Withdrawal"]
    W -.->|"Separate decision"| R["Recruitment attempt"]
    R -.->|"Verify independently"| F["New faction membership"]
```

If Cao Cao orders Xiahou Dun to rescue Xun Yu, who receives credit? If a Governor is wounded, does the Governor know the attacker or the sponsor? Keep the actual event, the player's information and each hero's beliefs separate. An unknown sponsor must remain unknown in that viewer's account. See [information and beliefs](../../vision/information-and-beliefs.md).

## 0A.6 Military service and transitions

Compare faction armies, household troops, deputies and hired forces. Identify the unit, commander, mandate and deployment period. A governor might serve under someone else's command in battle. Verify both roles before deriving who can issue a particular order.

### Availability across duties and missions

```mermaid
flowchart TB
    A["Available"] --> B["Assigned"]
    B --> C["Travelling"]
    B --> D["Working"]
    C --> D
    D --> E["Complete, fail or cancel"]
    E --> F["Returning"]
    F --> G{Available for this duty?}
    E --> G
    G -->|Yes| A
    G -->|No| I[Defer or reassign]
    G -->|Unclear| H[Check current role and commitments]
```

Check [acting terms and resumption](command-and-handover.md#who-can-resume-civil-work) independently. This example allows local work to skip travel. Check actual phases for each duty. Game text indicates that a scheme can block visits and that the final operation can continue after the timer reaches zero. Keep home city, assigned city, actual location, destination and visit availability separate. Confirm whether capture, recall or reassignment interrupts the task.

### Cases that connect the systems

| Campaign change | What to reevaluate | What should require separate evidence |
|---|---|---|
| An envoy leaves office during negotiations | Mandate, replacement and pending response | Existing treaty termination |
| A truce expires during a recruitment mission | Travel rights, target availability and mission status | Personal hatred or automatic refusal |
| A captive accepts service | Custody and confirmed destination | Household admission, military command or gratitude |
| A city changes faction | Jurisdiction, station, incumbents and current duties | Each officer's service, allegiance or reason for leaving |
| A recruiter becomes the recruit's Governor | Appointment date and geographic scope | A permanent patronage or reporting relationship |
| A commander is captured, rescued or released | Custody, deployment, task availability and return | Defection or a permanent change of command |
| An officer withdraws, defects or rebels | Service dates, mandate, titles and pending missions | Automatic loss of family or personal ties |
| A [ruler dies](institutional-succession.md) or a [faction dissolves](division-and-restoration.md) | Successor, control, new employer and treaties | Any [assumption of a private promise](inheritance-and-handover.md#who-owes-what) |
| A prisoner is executed | Death, custody, surviving relatives and witness evidence | Knowledge of the order or a universal vengeance response |
| An earlier save is restored | Which attempts, terms, memberships and commands existed then | Any outcome recorded solely on the discarded timeline |

## Applying the evidence

[Phase 0B.2.7](README.md#jurisdiction-authority-and-command) treats people, organizations, territories, appointments, temporary assignments and dated outcomes independently. Preserve the difference between a principal and someone acting on its behalf. Distinguish a shared agreement from either party's directional standing.

Before using a new observation, compare the next tick, same-save reload and rewind against a fresh load of the earlier checkpoint. Check for stale missions, duplicate rewards and duties that leave officers unavailable.

Verify exact native reporting lines and office compatibility during implementation. Diplomatic modifiers, recruitment probability, AI strategy and behavioral effects remain open. The [delegation vision](../../vision/authority-and-delegation.md) and [governance vision](../../vision/faction-and-governance.md) describe why these questions matter.
