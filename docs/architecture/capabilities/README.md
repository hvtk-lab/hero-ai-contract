# Hero capabilities

[Domain map](../domain-overview.md) · [Design requirements](../../../openspec/specs/hero-capabilities/spec.md) · [Delivery status](../../../openspec/feature-map.md#capability-coverage)

**Phase 0B.3 · Design.** Cao Cao needs someone to organize sowing. The player can see the novice's talent. A governor has only the tutor's letter. What can the governor recommend, and what would have to happen before the novice starts work?

```mermaid
flowchart LR
    T["Ability and potential"] -.->|If disclosed| K["Evidence available to this evaluator"]
    R["Rating for this task and place"] -.->|If learned| K
    H["Tutor's letter and remembered work"] --> K
    K --> C["Compare staffing plans"]
    D["Deadline and competing duties"] -->|As understood| C
    C -->|Seek evidence| K
    C --> P["Conditional recommendation"]
    P --> V["Check mandate, support and eligibility"]
    V -->|Mentor unavailable| C
    V -->|Supported action| A["Offer or order"]
    A --> O["Verify response, work and result separately"]
    O -.->|If learned| K
```

## Phase 0B.3 decisions

| Design owner | Decisions | Question |
|---|---|---|
| [0B.3.1 · Ability and potential](attributes-and-development.md) | D173–D184 | Did the officer improve or recover? |
| [0B.3.2 · Strategy access and effectiveness](effectiveness-and-modifiers.md) | D185–D196 | Which benefits survive a transfer? |
| [0B.3.3 · Officer assessment and selection](officer-selection.md) | D197–D212 | Who should take the posting? |

[ADR-0011](../../engineering/adr/0011-capability-evidence.md) explains why several readings can coexist. [ADR-0012](../../engineering/adr/0012-officer-selection.md) explains why the comparison includes work left behind.

## Follow a recommendation

| Question | Example | Check |
|---|---|---|
| What does the officer bring? | Politics 99 and talent 17 describe different things. | [Potential and progress](../../../openspec/specs/hero-capabilities/spec.md#requirement-potential-and-progress) |
| What applies here? | A displayed Agriculture rating can already include a visible bonus. | [Two contexts](../../../openspec/specs/hero-capabilities/spec.md#scenario-agriculture-in-two-places) |
| Who knows? | The governor can trust the letter while remaining unaware of the exact score. | [A hidden talent](../../../openspec/specs/hero-capabilities/spec.md#scenario-a-hidden-talent) |
| Who covers the vacancy? | A deputy needed full time at court cannot also supervise full time. | [The same deputy twice](../../../openspec/specs/hero-capabilities/spec.md#scenario-the-same-deputy-twice) |
| Who can act? | The governor may advise while the ruler reserves appointment. | [Authority](../relationships/jurisdiction-and-delegation.md) |
| Would the candidate serve? | An officer can ask for support or object where the route allows it. | [Orders and accountability](../relationships/orders-and-accountability.md) |
| What happened? | Recalling the mentor can block the plan before anyone approaches the novice. | [Assignment checks](../activities/participation-and-lifecycle.md) |
| What survives? | A mistaken judgment can outlast the memory of its source. | [A lasting error](../../../openspec/specs/hero-capabilities/spec.md#scenario-a-lasting-error-about-a-harvest) |

The examples illustrate separate cases. Exact weights, scheduling and native measurements remain with implementation. See the [delegation vision](../../vision/authority-and-delegation.md) for the player's choices.
