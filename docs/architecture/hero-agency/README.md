# Hero agency

[Domain map](../domain-overview.md) · [Pressures and judgment](pressures-and-judgment.md) · [Recognition and time](recognition-and-time.md) · [Decisions and consequences](decisions-and-consequences.md)

**Design direction.** A hero's turn is a chance to reconsider something that matters. It can end in private reflection, an attempt to influence another person, a group decision or no visible action. The [design requirements](../../../openspec/specs/hero-agency/spec.md) describe the intended guarantees. See the [feature map](../../../openspec/feature-map.md) for shipped behavior.

## When to reconsider

```mermaid
flowchart TB
    P["Internal pressure"] --> H["Hero reconsiders"]
    Q["Request or warning"] --> E["Available evidence"]
    C["Contacts, access and delay"] --> E
    X["Observed change in the world"] --> E
    E --> T{"Recognized in time?"}
    S["Skills and prior knowledge"] --> T
    T -->|Yes| H
    T -->|Late| L["Reassess remaining options"] --> H
    T -->|Unnoticed| U["No response to this clue yet"]
    D["Promise or deadline"] --> H
    R["Routine responsibility"] --> H
    H --> K["Review beliefs, commitments and open options"]
    K --> W["Weigh motives, people and constraints"]
    W --> A["Express intent or propose"]
    W --> B["Wait, adapt or decline"]
    A --> F["Observe responses and confirmed effects"]
    B --> M["Remember relevant choices"]
    F --> M
    M -.->|Later and only if relevant| H
```

Consider three perspectives together. They are questions about one choice, not three independent scores.

| Perspective | Ask | Example |
|---|---|---|
| Vertical · individual | What do I want, believe, fear or remember? | Xun Yu remembers a failed harvest and wants to avoid another. |
| Horizontal · interpersonal | Whose trust, requests or safety matter? Who might know more? | He owes a recruit an answer and trusts a local steward. |
| Social depth · institutions | What does my position allow? Which resources, facilities and consequences matter? | He may inspect a storehouse but need the Governor to release grain. |

[Relationships](../relationships/README.md) identify whose interests matter. [Capabilities](../capabilities/README.md) inform what the hero recognizes and can attempt. [Activities](../activities/README.md) carry a decision through time. [Development](../hero-development/README.md) explains how that experience changes a later choice.

## Explaining a choice

[Hero development](../hero-development/README.md#aspirations-and-choices) explains how a longer history shapes priorities. At the decision point, a useful trace identifies the trigger, the evidence available then, competing commitments, feasible alternatives and the outcome. Utility scoring is one possible way to compare options. The scoring method remains open.

## Keep the campaign responsive

Stagger routine reviews and make room for urgent reports and expiring opportunities. Revisit the relevant people, commitments and beliefs. Avoid rescanning every pair or triggering a chain of immediate reactions to the same news. Equivalent contenders deserve a fair chance regardless of iteration order. A quiet officer still gets routine opportunities to act.

During a gradual transition from weekly interactions, give one mechanism responsibility for resolving each encounter. Repeated observations can update a decision without creating duplicate encounters. Cadence, processing budgets, tie-breaking algorithms and migration order remain open.

A developer may inspect that trace. The player can discover only what reaches their character through play.
