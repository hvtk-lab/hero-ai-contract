# Authority, diplomacy and recruitment

[Relationship map](README.md) · [Personal bonds and households](personal-and-household.md)

**Phase 0A.2 scope for discussion.** A ruler can authorize a mission, an officer can carry it out, and a faction can receive the benefit. Keep all three identities even when the same hero fills several roles.

**Evidence boundary.** The installed English localization names viceroy districts, governors, county magistrates, domestic officers, envoys, diplomatic favor and support, alliance and ceasefire terms, and recruitment of free officers and captives. It also describes retries and candidates recruited elsewhere. These names identify gameplay cases. The diagrams below propose how to describe them. Exact authority, source fields, eligibility and side effects still require investigation.

## 1. Who has authority here?

```mermaid
flowchart TB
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
| Allegiance | Officer belongs to a faction | Whom does the hero serve? |
| Rank and title | Second rank, named title | What standing or eligibility does the officer have? |
| Appointment | Viceroy of a district, Governor of a city, Magistrate of a county | Where and when does the office apply? |
| Station and location | Posted in one city, visiting another | Where is the officer assigned and where are they now? |
| Duty | Agriculture, commerce, training or a commission | What is the officer doing and who assigned it? |
| Command | Commander, deputy, unit participant, private troops | Who can direct this operation and for how long? |
| Event participation | Same battle side, opponent, captor or captive | What happened between these heroes? |

Consider Xun Yu as Viceroy, Guo Jia as Governor of a city in his district and Cheng Yu as Magistrate of a county under that city. Removing Xun Yu from office ends the basis for district authority. Check faction service, household membership and sworn ties independently. A vacant office, a transferred city or a temporary military command can change who exercises authority without changing anyone's rank.

## 2. Diplomacy involves organizations and people

```mermaid
flowchart LR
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

| Scope | Keep distinct | Questions for 0A.2 |
|---|---|---|
| Faction standing | Diplomatic favor, support, conflict and other observed standings | Who owns each value? Does the reverse exist independently? Does no agreement imply anything about hostility? |
| Mission | Sponsor, authorizing official, envoy, counterpart, request and response | Can a delegate commit a faction? What happens on recall or a change of ruler? |
| Agreement | Parties, type, term, start, expiry, breach and renewal | Which rights change under an alliance or ceasefire? Can terms overlap? |
| Personal consequences | Meetings, promises, credit, blame or memory | Which effects are measured on heroes, households or factions? Which remain narrative possibilities? |

Record a proposal separately from a signed agreement. Retain a breach as an event with an actor, affected parties and date. Verify consequences such as passage rights directly. A temporary truce alone does not justify assuming an alliance, friendship or unrestricted travel.

## 3. Recruitment links a sponsor, an agent and a candidate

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
```

**Example.** Cao Cao sends Xun Yu to recruit a free officer. If the officer joins Cao Cao's faction, Xun Yu remains the recruiter in that event. The recruit does not automatically become Xun Yu's personal retainer, direct subordinate, friend or debtor. A second faction can secure the candidate before Xun Yu returns.

| Situation | Minimum distinction to preserve |
|---|---|
| Free officer | Candidate availability, approach, result and actual start of service |
| Captive | Captor, custody, release and service are separate observations |
| Serving officer | Existing allegiance and any actual departure or defection. Verify whether an approach is possible in this context. |
| Repeat attempt | One mission can contain several attempts. Preserve the result of each without duplicating a hire. |
| Competing offers | Record the sponsor of each offer and the actual destination. A failed attempt need not be a personal rejection. |
| Returning officer | Keep earlier service dates and departure history distinct from the new appointment |
| Household invitation | Record the receiving household. Confirm any faction change independently. |

Questions for 0A.2 include who can initiate recruitment, how willingness differs from loyalty, whether a recommendation has a distinct sponsor, and whether success changes gratitude toward the recruiter, ruler or neither. Check which of these are observable before proposing any scoring formula.

## 4. Cases that connect the systems

| Campaign change | What to reevaluate | What should require separate evidence |
|---|---|---|
| An envoy leaves office during negotiations | Mandate, replacement and pending response | Existing treaty termination |
| A truce expires during a recruitment mission | Travel rights, target availability and mission status | Personal hatred or automatic refusal |
| A captive accepts service | Custody and confirmed destination | Household admission, military command or gratitude |
| A city changes faction | Jurisdiction, station, incumbents and current duties | Every officer's allegiance or defection |
| A recruiter becomes the recruit's Governor | Appointment date and geographic scope | A permanent patronage or reporting relationship |
| An earlier save is restored | Which attempts, terms, memberships and commands existed then | Any outcome recorded solely on the discarded timeline |

## What should influence Phase 0B?

Agree now on representing people, organizations, territories, appointments, temporary assignments and dated outcomes independently. Preserve the difference between a principal and someone acting on its behalf. Distinguish a shared agreement from either party's directional standing.

Leave exact reporting lines, office compatibility, diplomatic modifiers, recruitment probability, AI strategy and behavioral effects for later evidence and design. The [delegation vision](../../vision/authority-and-delegation.md) and [governance vision](../../vision/faction-and-governance.md) describe why these questions matter.
