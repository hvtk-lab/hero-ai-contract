# How relationships coexist in a campaign

[Domain map](../domain-overview.md) · [Activities](../activities/README.md) · [Career and relationships](../hero-development/README.md#career-and-relationships)

**Phase 0B.2 · Relationships and institutions.** A hero can be someone's sworn brother, household retainer and regional superior on the same day. If he loses his office, which of those descriptions should disappear?

The [relationship domain](../relationship-domain.md) explains the difference between a native observation and a simulated relationship. This map explores how several roles could coexist. An office can survive the end of a particular assignment. Use [activities](../activities/README.md) to identify who ordered, performed and received credit for the work. The proposed model leaves wire changes and save repair outside its scope.

## Personal relationships

The [design requirements](../../../openspec/specs/personal-relationships/spec.md) cover the first three topics. See [ADR-0005](../../engineering/adr/0005-personal-relationships.md) for the rationale and the [feature map](../../../openspec/feature-map.md) for runtime coverage.

| Phase | Decisions | Question |
|---|---|---|
| [0B.2.1 · Personal attitudes](personal-attitudes.md) | D36–D40 | Why seek someone's advice while withholding a secret? |
| [0B.2.2 · Commitments and obligations](commitments-and-obligations.md) | D41–D48 | Did the promised help fail, or was the promise broken? |
| [0B.2.3 · Personal bonds](personal-bonds.md) | D49–D59 | Can close friends be rivals, and what survives a rupture? |

## Evidence and open questions

Kinship, household and institutional policy remain open. These pages distinguish recorded cases from design questions.

| Read next | Question |
|---|---|
| [Personal bonds and households](personal-and-household.md) | What changes when Cao Cao invites his sworn brother Xun Yu into his household? |
| [Faction service and authority](faction-and-service.md) | Who grants titles, assigns work and orders missions? What survives a transfer? |

## One campaign, several kinds of facts

```mermaid
flowchart TB
    A["Hero A"] <-->|"Shared bond with two perspectives"| B["Hero B"]
    A -->|"A's attitude toward B"| B
    B -->|"B's attitude toward A"| A
    A -->|"Heads"| H["Household"]
    B -->|"Serves"| H
    B -->|"Belongs to"| G["Historical gentry"]
    A -->|"Rules"| F["Faction"]
    B -->|"Serves"| F
    B -->|"Holds office in"| D["District"]
    F -->|"Commissions"| M["Mission"]
    M -->|"Assigned to"| B
    M -->|"Acts on"| T["Target or project"]
```

The same officer might recruit a captive, conduct a secret talk or negotiate a treaty. The mission connects people temporarily. Its outcome may change a different relationship, such as the captive's allegiance or a treaty between factions.

| Question | Facts to retain | What a viewer can derive |
|---|---|---|
| How are they related? | Typed parent and sibling links, dates and sources | Father versus child, grandparents, cousins and other kin |
| What have they committed to? | Sworn, beloved, lover or spouse evidence and lifecycle | Current and former bonds, including conflicting observations |
| How does A regard B? | Directional metrics, stage, level, intent and source | A's attitude, an unresolved stage, or a pending proposal |
| Where do they belong? | Gentry, household and faction memberships separately | Clanmate, fellow retainer or faction colleague |
| Who has authority here? | Rank, title, office, jurisdiction, dates, duty and command | Local authority, administrative peers or temporary command |
| Who acts for whom? | Sponsor, agent, target, mandate, attempts and outcome | Envoy, recruiter, prospective recruit, rescuer or research contributor |
| What binds organizations? | Agreement parties, terms, effective dates and evidence | Active alliance, expired truce or disputed breach |
| What happened together? | Participation, location, date and historical context | Former colleagues, shared battles or repeated encounters |

Derive colleague relationships from shared service when queried. A faction of 300 officers has 44,850 possible pairs. Shared membership alone gives no reason to persist that many personal bonds.

## Which facts can change independently?

```mermaid
flowchart LR
    F["Faction service"] --> G["Governance"]
    F --> I["Internal affairs"]
    F --> E["External affairs"]
    F --> M["Military service"]
    G --> G1["Rank, title and office"]
    G --> G2["Loyalty, rewards and sanctions"]
    I --> I1["Domestic work and recruitment"]
    I --> I2["Technology research"]
    E --> E1["Diplomacy"]
    E --> E2["Rescue, assassination and subversion"]
    M --> M1["Command and deployment"]
    M --> M2["Battle and captivity"]
```

A title can outlast a duty. A mission can change a target's loyalty without changing service. An incident can be real while the sponsor's identity remains unknown to the victim. Ask separately what happened, whose status changed and who learned about it.

## From evidence to a decision

```mermaid
flowchart LR
    N["Native observations by source and direction"] --> R["Resolve facts at a campaign date"]
    S["Simulation history and pending actions"] --> R
    O["Memberships, offices and agreements"] --> R
    R --> V["Viewer-specific labels and evidence gaps"]
    R --> E["Eligibility for a specific action"]
    R --> X["Contradictions requiring more evidence"]
    E --> P["Proposed change"]
    P --> Q["Await confirmation"]
    Q --> N
```

1. Identify the campaign, timeline, participants and observation time. Keep the viewer separate from the owner of a measured attitude.
2. Preserve unavailable sources, empty maps, absent keys, explicit zero and unrecognized codes. A missing stage differs from a measured stage of `NONE`.
3. Keep observed, inferred and simulated values distinguishable. A proposal, an accepted offer and a confirmed membership may arrive at different times.
4. Resolve each question using the relevant evidence. A diplomatic alliance may affect travel without making two officers friends. A family invitation may change household service while leaving sworn status intact.
5. On rewind, evaluate the restored date and timeline. A discarded appointment, treaty, recruit or pending action must not reappear from a later checkpoint.

## Evidence and scope

**Recorded** means observed in the cited investigation within its stated scope. **Game text** establishes a named interaction or advertised rule. It leaves native storage, side effects and persistence open. **Proposed** describes the design or an illustrative scenario. **Open** marks a question for investigation.

| Phase | Decision it should support | Deferred work |
|---|---|---|
| 0A · recorded | Separate reciprocal descriptions, directional observations and unresolved progression | Automatic repair from partial evidence |
| 0A.1 · household | Distinguish genealogy, historical gentry, household service and concurrent personal bonds | NPC household succession |
| [0A.2 · capabilities](../capabilities/README.md) | Distinguish potential, effective skill, strategy ownership and activation | Detailed growth formulas |
| 0A.3 · governance | Separate rank, title, jurisdiction, appointment, rewards and loyalty | Political influence and title rivalry |
| 0A.4 · internal affairs | Identify who orders, performs and benefits from domestic work, recruitment and research | Efficiency and recruitment formulas |
| 0A.5 · external affairs | Distinguish diplomacy and the three schemes, including who knows the sponsor | Negotiation AI, rumors and retaliation |
| 0A.6 · military and transitions | Map command, captivity, availability, service changes and rewind | Autonomous strategy and battlefield behavior |
| 0B · design | Apply the [foundations](../foundations/README.md) to attitudes, commitments and bonds | Kinship and institutional policy, database and wire migration decisions |
| 0C and 0D | Verify observation resolution, persistence, viewer-specific lookup and wire compatibility | Automatic cleanup |
| Kinship and repair | Validate eligibility first, then test existing saves against independent evidence | Unverified native writes |

The bridge owns native reads and code translation. The contract owns shared vocabulary and wire observations. The server resolves context and policy. The UI presents the selected perspective. See [system overview](../system-overview.md), [native social research](../../research/native-social/README.md) and [governance vision](../../vision/faction-and-governance.md).
