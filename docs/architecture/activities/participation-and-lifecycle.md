# Participation, authority and time

[Activities](README.md) · [Attribution](outcomes-and-attribution.md)

Cao Cao may approve a request from Xun Yu while a third officer performs it. The faction may pay, a city may benefit and Xun Yu may gain professional credit. Preserve every supported role even when a single hero fills several of them.

```mermaid
flowchart LR
    P["Proposal"] -->|Refused| F["No assignment through this proposal"]
    P -->|Accepted| V["Check mandate, availability and eligibility"]
    V -->|Condition fails| B["Reconsider"]
    V -->|Assignment confirmed| A["Assigned"]
    A -->|Local| W["Working"]
    A --> T["Traveling"]
    T --> W
    W --> R["Resolved"]
    A --> I["Interrupted"]
    W --> I
    I -->|Resumed| W
    I -->|Canceled| C["Ended early"]
    R --> U["Check return and availability separately"]
    C --> U
```

These are possible observations. A direct order may skip the proposal. If [a mentor is recalled](../../../openspec/specs/hero-capabilities/spec.md#scenario-the-mentor-is-recalled) after agreement, review the plan. The recall alone establishes neither a refusal nor an appointment. A report can first arrive after completion. Leave unobserved steps unknown. A countdown reaching zero or a menu closing does not establish success.

## Before there is an assignment

```mermaid
flowchart LR
    I["Private intention"] --> P["Plan"]
    P --> C["Promise or commitment"]
    P --> Q["Proposal"]
    C --> Q
    Q -->|Counteroffer| P
    Q -->|Accepted terms| G["Agreement"]
    G -->|If authorized and confirmed| A["Activity"]
```

These paths are optional. A promise can outlive a failed proposal. Keep the initiator, recipient, terms, deadline and revision history when known. Track each person's reply independently. If a recruit accepts a competing offer while an envoy travels, reconsider the plan before treating the return journey as a successful hire. See [decisions and consequences](../hero-agency/decisions-and-consequences.md).

## Check authority at the time of the decision

| Moment | Question |
|---|---|
| Proposal | Who asked and who can approve? Is this personal work or faction business? |
| Dispatch | Who currently holds the [mandate](../relationships/jurisdiction-and-delegation.md)? Which territory, budget, officer and duration does it cover? |
| Execution | Is the executor still available? Has capture, injury or reassignment changed the situation? |
| Settlement | Which parties actually paid, benefited or received recognition? |
| Return | Which [acting powers](../relationships/command-and-handover.md#who-can-resume-civil-work) remain, which tasks resumed and is the officer available? |

A district can contain a city without giving its Viceroy every city permission. Verify each action independently. A player opening a district screen establishes no NPC mandate. If a mandate expires between planning and dispatch, recheck authority and native eligibility. A [delayed revocation](../relationships/command-and-handover.md#when-the-revocation-arrives-late) can leave an officer sincerely mistaken. Keep that belief separate from the authority required for automated dispatch.

Track station, present location, destination, task and availability separately. An officer can continue to hold civil office while away. A new Governor need not inherit a predecessor's personal promises. Preserve assignment history even if the office changes mid-task.

See [authority and delegation](../../vision/authority-and-delegation.md) and [military transitions](../relationships/faction-and-service.md#0a6-military-service-and-transitions).
