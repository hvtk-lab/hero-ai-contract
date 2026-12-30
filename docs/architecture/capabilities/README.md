# Hero capabilities

[Domain map](../domain-overview.md) · [Attributes and development](attributes-and-development.md) · [Effectiveness and modifiers](effectiveness-and-modifiers.md)

**Decision.** Cao Cao needs agriculture improved quickly. A high displayed score helps him compare available candidates. For a long posting he may also value growth, continuity and other duties the candidate would have to abandon.

```mermaid
flowchart LR
    A["Attributes and training"] --> R["Native duty rating"]
    P["Task proficiency"] --> R
    E["Gear and condition"] --> R
    S["Active effects in scope"] -.->|May already be included| R
    R -->|Evidence for selection| Q["Candidate assessment"]
    H["History known to the evaluator"] --> Q
    T["Talent and learning opportunities"] --> Q
    Q --> D["Proposed assignment"]
    D -->|Recheck before acting| V["Authority and availability"]
    V -->|If carried out| O["Observed work and outcome"]
```

Arrows show questions about inputs. Verify them for each activity. Ratings may describe different units, contexts or times.

| Distinction | How it affects selection |
|---|---|
| Capability | Can the officer perform this work effectively here? |
| Authority | Who can assign the work, spend the resources and approve exceptions? |
| Availability | Is the officer free at the relevant place and time? |
| Motivation | Would the officer accept, given known goals, loyalties and obligations? |
| Opportunity cost | Which other task, benefit or unique source of expertise would be lost? |

Compare a candidate with the best available replacement for the work they leave behind. A second holder may preserve access to an agriculture strategy while a unique recruitment opportunity disappears. Check actual activation and eligibility in both positions.

The evaluator can use only known observations. An adviser with incomplete information may recommend an interview or trial assignment. See [officer selection](officer-selection.md) for the trade-offs. Exact weights and scheduling remain open. See [authority and delegation](../../vision/authority-and-delegation.md).

## Phase 0B.3 decisions

[Design scenarios](../../../openspec/specs/hero-capabilities/spec.md) · [Why preserve several readings?](../../engineering/adr/0011-capability-evidence.md)

| Design owner | Decisions | Question |
|---|---|---|
| [0B.3.1 · Ability and potential](attributes-and-development.md) | D173–D184 | Did the officer improve or recover? |
| [0B.3.2 · Strategy access and effectiveness](effectiveness-and-modifiers.md) | D185–D196 | Which benefits survive a transfer? |
| [0B.3.3 · Officer assessment and selection](officer-selection.md) | D197–D212 | Who should take the posting? |
