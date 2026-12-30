# How a campaign shapes a hero

**Conceptual design for Phase 0B.** Cao Cao needs a Governor. Xun Yu has a strong record, a personal bond with Cao Cao and a skill the court may need for recruitment. Who may appoint him? What would [his departure cost](capabilities/officer-selection.md#which-plans-can-work)? Who would learn of his promotion, and how might it change their next decision?

This map describes proposed responsibilities. See [system overview](system-overview.md) for the running components and [feature map](../../openspec/feature-map.md) for shipped behavior. Wire types, persistence, balancing and automation policy remain separate decisions.

**Evidence guide.** Recorded Guandu examples come from the `game-bridge` reports under `docs/native/investigations/phase-0a-relationship-and-kinship/` on build 27142855. See 0A.1 K16–K18 for household changes, 0A.2 section 11 for Agriculture and 0A.3 section 5 for credit. Future career paths and psychological responses are illustrative.

## Start with the question

| Question | Read |
|---|---|
| What survives a rewind, and who knows what happened? | [Domain foundations](foundations/README.md) |
| What connects the people and organizations? | [Relationships](relationships/README.md) |
| What can each person do or learn, and who knows? | [Capabilities](capabilities/README.md) |
| Who can act, on whose behalf, and what happened? | [Activities](activities/README.md) |
| How does a person change through experience? | [Hero development](hero-development/README.md) |
| Why reconsider now, and what could the hero choose? | [Hero agency](hero-agency/README.md) |

## Phase 0B decision index

These ranges record accepted design decisions. Each topic index links the pages that define them. For delivery, check the [feature map](../../openspec/feature-map.md).

| Accepted design | Decisions |
|---|---|
| [0B.1 · Campaign history and personal perspective](foundations/README.md) | D1–D35 |
| [0B.2.1–0B.2.3 · Attitudes, obligations and personal bonds](relationships/README.md) | D36–D59 |
| [0B.2.4 · Kinship, marriage and lineage](relationships/README.md#kinship-marriage-and-lineage) | D60–D84 |
| [0B.2.5 · Clan organization, households and retainer service](relationships/README.md#clan-organization-households-and-retainer-service) | D85–D104 |
| [0B.2.6 · Faction membership and allegiance](relationships/README.md#faction-membership-and-allegiance) | D105–D124 |
| [0B.2.7 · Jurisdiction, authority and command](relationships/README.md#jurisdiction-authority-and-command) | D125–D148 |
| [0B.2.8 · Institutional continuity, succession and dissolution](relationships/README.md#institutional-continuity-succession-and-dissolution) | D149–D172 |
| [0B.3.1 · Ability and potential](capabilities/README.md#phase-0b3-decisions) | D173–D184 |
| [0B.3.2 · Strategy access and effectiveness](capabilities/README.md#phase-0b3-decisions) | D185–D196 |
| [0B.3.3 · Officer assessment and selection](capabilities/README.md#phase-0b3-decisions) | D197–D212 |

**Before advancing the index**, check [where to stop planning and what to build](../roadmap.md#where-to-stop-now). A release may need only one activity question.

**Next open design question.** When resuming [0B.4 · Activities](activities/README.md#questions-for-any-activity) at D213, which transitions need confirmation between advice, an order and completed work? Check [when a player can still intervene](activities/README.md#player-intervention) at each transition.

Follow the [design review](../../openspec/README.md#review-a-design-change) before changing the index. Check the current handoff for any work still in progress.

## Who owns each decision?

```mermaid
flowchart LR
    N["Native game"] -->|State, available actions, results| B["Game Bridge"]
    B -->|Dated observations| S["Hero AI Server"]
    S -->|Supported request| B
    B -->|Recheck and execute| N
    S -->|Viewer-specific account| U["Game UI and dashboard"]
    C["Hero AI Contract"] -.->|Shared meanings| B
    C -.->|Shared meanings| S
    C -.->|Shared meanings| U
```

- **Native game** determines eligibility, applies its rules and records native outcomes, including changes to resources and relationships. It can reject an action that looked available a moment ago.
- **Game Bridge** translates native identities and values, reports available evidence and changes, and executes supported commands. An observed office change may lack an appointing actor.
- **Contract** supplies shared vocabulary and compatibility rules. Native offsets, translated menu strings and build-specific indices stay at the integration boundary.
- **Server** reconciles observations, assembles events, maintains each hero's perspective and evaluates possible decisions. It can propose an action within an established mandate. A proposal or successful dispatch does not establish execution.
- **UI** presents a selected perspective and explains decisions using information available to that viewer. Player access to the map does not confer the same knowledge on every officer.

The server models [how relationships between NPCs develop](../vision/social-simulation.md) from each hero's experiences. If the game already awarded gratitude for a rescue, preserve that change and avoid awarding it twice. An unreadable score leaves the native effect unknown. See [native game integration](../vision/native-game-integration.md) for when to take over a decision.

## What belongs together?

```mermaid
flowchart TB
    H["Hero"] --> I["Identity and personality"]
    H --> K["Capabilities and potential"]
    H --> R["Bonds and directed attitudes"]
    H --> L["Lineage, clans and retainer service"]
    H --> F["Faction service and career"]
    H --> PC["Political commitments"]
    PC --> D
    F --> J["Office, jurisdiction and command"]
    J --> U["Authority for this action"]
    B["Grants, policies and restrictions"] --> U
    U -->|May authorize| A["Activity"]
    K -->|May affect performance| A
    W["Resources and availability"] -->|Constrain| A
    A --> E["Observed events and outcomes"]
    E -->|Native changes| F
    E -->|Native learning| K
    E -->|If learned| M["Beliefs and memories"]
    M --> D["Motivation and intentions"]
    I --> D
    M --> P["Perceived ties and obligations"]
    R --> P
    P --> D
    D --> Y["Hero weighs options now"]
    M -->|Recognized situation and perceived mandate| Y
    Y -->|Propose or attempt| A
    Y -->|Defer or reconsider| D
```

Use stable identities and time bounds for people, clans, households, lineages, factions, territories and units. Distinguish who owns a resource, who can spend it and who receives it. An officer can use faction supplies, hold personal equipment and receive household support simultaneously. Record costs and rewards only when observed.

A shared bond can mean different things to its participants. Guo Jia may see Xun Yu as a [friend and rival](relationships/personal-bonds.md), [trust his military advice](relationships/personal-attitudes.md) and believe Xun Yu [broke a promise](relationships/commitments-and-obligations.md). Guo Jia acts on the account he has, even when it is wrong. [Reconcile native evidence](relationship-domain.md) separately for an action or a viewer's account.

Personal trust, [allegiance](relationships/political-allegiance.md), native Loyalty, membership, title, rank, appointment and temporary command may all change independently. An officer can lose authority and still owe a favor.

[Agency](hero-agency/README.md) connects the other four subjects. An outcome can change the world before a hero hears of it. A later warning can change their intentions without changing the original event. Separate what the hero could notice, what they understood and what they could still do.

## From a changed office to a new intention

The following sequence is illustrative. Each step needs its own evidence or explicit interpretation.

| Layer | Example | Limit |
|---|---|---|
| Native state | Xun Yu holds Luoyang's governorship | The office alone says nothing about the previous holder. |
| Observation | Two dated reads show a change of incumbent | The change occurred within an interval. |
| Event | A witnessed order identifies Cao Cao as the appointing ruler | Without that order, keep the actor unknown. |
| Knowledge | Guo Jia hears the announcement at council | Other officers might hear later or never. |
| Interpretation | Guo Jia suspects favoritism | His suspicion remains his own. |
| Memory | He remembers hoping for the same office | Require an earlier aspiration or candidacy to support that account. |
| Development | Recognition becomes more important to him | One disappointment need not change his personality. |
| Intention | He seeks a difficult assignment | He may reconsider competing obligations. |
| Action | He proposes a duty if authorized and available | Wait for the native response before recording service. |

## When is native investigation sufficient?

Investigate a distinction when it changes identity, direction, authority, visibility, available choices, attribution or learning. Use a [native effectiveness reading](capabilities/effectiveness-and-modifiers.md#read-the-native-answer-at-the-right-stage) once in its applicable context. A hero can rely on it only if they learned it. Defer exact coefficients and rounding unless a decision depends on them. Keep missing evidence open rather than filling it with a plausible story.

The [activity questions](activities/README.md#questions-for-any-activity) guide future work across internal affairs, external affairs and military service. Keep model boundaries consistent even when only some domains have observations today.
