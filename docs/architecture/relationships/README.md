# How relationships coexist in a campaign

**Design discussion before Phase 0B.** A hero can be someone's sworn brother, household retainer and regional superior on the same day. If he loses his office, which of those descriptions should disappear?

Use this map with the [current relationship domain](../relationship-domain.md). It outlines proposed boundaries across the suite. It does not change the wire contract, prescribe tables or authorize save repair.

| Read next | Question |
|---|---|
| [Personal bonds and households](personal-and-household.md) | What changes when Cao Cao invites his sworn brother Xun Yu into his household? |
| [Authority, diplomacy and recruitment](faction-and-service.md) | Who holds authority, who acts for whom, and which relationships survive an assignment? |

## One campaign, several kinds of facts

```mermaid
flowchart LR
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
    M -->|"Diplomacy"| T["Another faction"]
    M -->|"Recruitment"| C["Candidate"]
```

The two mission arrows show alternative targets. A single assignment need not involve both.

| Question | Facts to retain | What a viewer can derive |
|---|---|---|
| How are they related? | Typed parent and sibling links, dates and sources | Father versus child, grandparents, cousins and other kin |
| What have they committed to? | Sworn, beloved, lover or spouse evidence and lifecycle | Current and former bonds, including conflicting observations |
| How does A regard B? | Directional metrics, stage, level, intent and source | A's attitude, an unresolved stage, or a pending proposal |
| Where do they belong? | Gentry, household and faction memberships separately | Clanmate, fellow retainer or faction colleague |
| Who has authority here? | Office, holder, jurisdiction, dates, duty and command | Local authority, administrative peers or temporary command |
| Who acts for whom? | Sponsor, agent, target, mandate, attempts and outcome | Envoy, recruiter, prospective recruit or former intermediary |
| What binds organizations? | Agreement parties, terms, effective dates and evidence | Active alliance, expired truce or disputed breach |
| What happened together? | Participation, location, date and historical context | Former colleagues, shared battles or repeated encounters |

Derive colleague relationships from shared service when queried. A faction of 300 officers has 44,850 possible pairs. Shared membership alone gives no reason to persist that many personal bonds.

## From evidence to a decision

```mermaid
flowchart TB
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
| 0A.1 · discussion | Distinguish genealogy, historical gentry, household service and concurrent personal bonds | Detailed investigation plan follows architecture review |
| 0A.2 · discussion | Identify offices, duties, command, diplomacy and recruitment, including who acts for whom | Political scoring, negotiation AI and recruitment formulas |
| 0B · proposed | Decide how to represent identity, time, ownership and contradictions across these cases | Database and wire migration decisions |
| Later integration | Verify capture, persistence, lookup and eligibility before enabling cleanup | Unverified native writes |

The bridge owns native reads and code translation. The contract owns shared vocabulary and wire observations. The server resolves context and policy. The UI presents the selected perspective. See [system overview](../system-overview.md), [native social research](../../research/native-social/README.md) and [governance vision](../../vision/faction-and-governance.md).
