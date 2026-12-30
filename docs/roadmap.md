# Hero AI roadmap

**Stop broad planning when one player outcome is ready to build.** Pick it from the [suite milestones](https://github.com/hvtk-lab/hero-ai-contract/milestones). Use the design topics below only to resolve questions that can change that outcome, its safety or how we verify it. A release can draw on several topics before any one of them is complete.

## Where to stop now

**Recommendation after 0B.3.** Pause the general decision series before D213. Take [Rival Challenges and Crush Marking](https://github.com/hvtk-lab/hero-ai-contract/milestone/2) and its [milestone issue #32](https://github.com/hvtk-lab/hero-ai-contract/issues/32) into implementation review. The player should hear about a rival proposal only when it would otherwise succeed. This exercises timing, personal choice and continuity without waiting for all of 0B.7.

Start with one testable change. In [server v1.3.0](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/RomanceEligibility.kt#L193-L202), interception precedes the success roll. Reproduce that ordering on the implementation branch. Test a failed proposal with no interruption, a successful one with a single eligible prompt and a player who steps aside after reload. If still eligible, the same proposal should continue once without another roll. Recheck a changed situation before applying effects.

That is a candidate first PR. [Workshop 1.4.1](vision/social-simulation.md#challenges-and-disputes) lets the player reject a rival. Under #32 the recipient would retain the final choice even if the player wins. Playable and quick challenges, marks, journal, localization and recovery also remain in scope. Keep the issue open through its exit checks. Agree on any smaller release explicitly and track the remaining scope before splitting it. A simulated result cannot verify a playable route.

## When to switch from planning to delivery

```mermaid
flowchart LR
    M["Milestone issue"] --> Q{"Can we test one player outcome?"}
    Q -->|No| D["Resolve the blocking question"]
    D --> Q
    Q -->|Yes| I["Implement and playtest"]
    I --> E{"Milestone exit checks ready for release?"}
    E -->|Gaps| I
    E -->|Yes| R["Run release and verify Workshop"]
    R --> F["Review player feedback"]
    F --> M
```

| Moment | Evidence to look for | Next action |
|---|---|---|
| Choose a release | A GitHub milestone groups the release. Its tracking issue names the player problem, exclusions, exit checks and in-game tester. | Reuse existing [suite issues](https://github.com/hvtk-lab/hero-ai-contract/issues). Link component issues and PRs from the tracking issue. |
| Stop designing | One player action has a known starting state, expected result, failure or interruption case and a way to verify both. The team knows who owns each affected component, what data changes and how to recover. | Resolve only blockers for that slice in the [shared change](../openspec/README.md#one-change-one-scope-list). Start with a test that reproduces the problem. Defer unrelated design decisions. |
| Implement and play | A reviewed change connects the affected components. Deterministic checks cover applicable isolation, retries, reload and rewind. | Have a player try the actual scenario. Record the build, results and remaining gaps on the issue. A missing native capability calls for a focused check or a scope decision. |
| Release | The agreed scope passes the milestone checks. | Follow the [release runbook](https://github.com/hvtk-lab/game-companion/blob/main/docs/RELEASE_RUNBOOK.md) through QA, approved publication and Workshop verification. Link reviewed PRs, component tags, package evidence, known limits and the [feature map](../openspec/feature-map.md) on the milestone issue. Close it when its exit criteria pass. |
| Resume planning | Compare the released behavior with the player goal, actual play and reported problems. | Prioritize regressions or the next playable improvement. Reopen the smallest design question the evidence exposes. Return to the [decision index](architecture/domain-overview.md#phase-0b-decision-index) if it changes the model. |

If a test fails, return to that slice. If a release exposes no new design question, move directly to the next issue. Keep the detailed task list and session handoff in OpenSpec.

## Design topics

These numbers locate questions. The [decision index](architecture/domain-overview.md#phase-0b-decision-index) records which answers have been adopted. The [0A investigation](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/investigations/phase-0a-relationship-and-kinship/README.md) supplies the starting evidence. Investigate further when a specific implementation depends on it.

| Phase | What we need to understand |
|---|---|
| 0B.1 · [Foundations](architecture/foundations/README.md) | World history, individual knowledge, memory and rewind. |
| 0B.2 · [Relationships and institutions](architecture/relationships/README.md) | Bonds, duties, households, allegiance, authority and succession. |
| 0B.3 · [Capabilities](architecture/capabilities/README.md) | Ability, contextual effectiveness and officer selection. |
| 0B.4 · [Intentions, deliberation and activities](architecture/activities/README.md) | Private plans, advice, negotiations, councils, orders, execution, attribution and reconsideration. Apply the [intervention questions](architecture/activities/README.md#player-intervention) to each activity. |
| 0B.5 · [Hero development](architecture/hero-development/README.md) | How experience, careers, values and relationships shape long-term aspirations. |
| 0B.6 · [Autonomous agency](architecture/hero-agency/README.md) | Why a hero recognizes an opportunity, weighs alternatives and acts or waits. |
| 0B.7 · [Player agency and intervention](vision/player-experience.md) | Generalize what players can initiate, discover, answer, influence or delegate. Respect timing, authority, resistance, attention and memory. |
| 0B.8 · [Strategic planning](vision/strategic-automation.md) | How institutions coordinate people and resources over time despite competing priorities. |
| 0B.9 · World simulation | Scheduling, concurrent work, information flow, fair contention, replay and computational limits. |
| 0B.10 · [Native integration and decision ownership](vision/native-game-integration.md) | Who controls each supported decision, how control changes hands and how outcomes are confirmed. |
| 0B.11 · Consolidation | Follow representative campaigns across domains and resolve contradictions that affect delivery. |
| 0C · Technical planning | For the chosen feature, identify the smallest changes to contracts, storage, integration, migration and tests. |

## Delivery goals

Use these goals to group related player improvements. GitHub milestones set actual release scope and order. A narrow intervention on an existing feature can ship before a general intervention system.

| Phase | Player-visible result |
|---|---|
| 1 · Living world foundations | Follow an event in the journal and see the right history after loading a save. |
| 2 · Autonomous social activities | Discover an initiative that NPCs pursued on their own. |
| 3 · Interaction and intervention | Initiate, respond, intervene or stand aside and understand what each participant decided. |
| 4 · Governance | Delegate work, investigate a problem and change direction within the player's authority. |
| 5 · Strategic automation | See factions coordinate a campaign and adapt when circumstances change. |
| 6 · Expansion and refinement | Use more supported activities with improvements informed by performance, balance and player feedback. |
