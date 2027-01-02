# Hero AI roadmap

**Stop broad planning when one player outcome is ready to build.** Pick it from the [suite milestones](https://github.com/hvtk-lab/hero-ai-contract/milestones). Use the design topics below only to resolve questions that can change that outcome, its safety or how we verify it. A release can draw on several topics before any one of them is complete.

## Where to stop now

[Milestone 2](https://github.com/hvtk-lab/hero-ai-contract/milestone/2) closed with [Workshop 1.5.0](../openspec/feature-map.md#workshop-150). Review [player feedback](https://steamcommunity.com/workshop/filedetails/discussion/3855394991/563676326119117436/) alongside the [technical seam](engineering/seams/milestone-2-relationship-graph.md).

**Resume 0B.4 at [D213](architecture/domain-overview.md#phase-0b-decision-index).** Which transitions between advice, an order and completed work need confirmation? Trace an NPC activity to its outcome without player input first. Then identify where a player could learn of it and still influence it. Use [rival challenges (#32)](https://github.com/hvtk-lab/hero-ai-contract/issues/32) as a test case. Keep the [released rival choice and proposed challenge](vision/social-simulation.md#challenges-and-disputes) distinct.

**Every activity we design from D213 onward should explicitly address player intervention.** Apply the [activity questions](architecture/activities/README.md#player-intervention) even when the player cannot intervene. Explain why and what the player can still learn or do.

## Information access across phases

Use [a hybrid approach by domain](vision/information-and-beliefs.md#information-access-by-domain). **Shared information does not imply shared understanding. Native visibility does not automatically grant in-world knowledge or authority.** Preserve the real-time map and native controls.

- **0B.4 and 0B.6.** For each activity, distinguish routine news, operational reports and private knowledge. Trace when two heroes learn a fact, how they interpret it and why they might choose differently.
- **0B.7 and 0B.8.** Separate what the player sees from what the character can advise, authorize or carry out. Recheck command and resources when a plan becomes an order and again at dispatch.
- **0B.9 and 0B.10.** Verify which map details the game exposes and when they change. Decide where shared updates suffice and where delayed or incomplete reports matter. Test a changed garrison count while an older report is still in transit.

## Learning from experience across phases

Follow [Level 3 campaign adaptation](vision/autonomous-decision-making.md#learning-from-campaign-experience) without machine learning or training. These are questions to revisit as needed. No algorithm or release scope is settled here.

| Phase | Question to discuss |
|---|---|
| 0B.4 · Activities | Where can an attempt fail, be refused or be interrupted? Compare state machines and behavior trees for one concrete activity. |
| 0B.5 · Development | How can a hero [learn the wrong lesson](vision/autonomous-decision-making.md#heroes-can-learn-the-wrong-lesson) from failure or lucky success? Trace confidence, trust and actual skill separately through correction and rewind. |
| 0B.6 · Agency | Under [bounded rationality](vision/autonomous-decision-making.md#bounded-rationality), which options does a hero miss, misunderstand or knowingly decline? Compare beliefs, desires and intentions (BDI) with utility scoring for choices that include waiting. |
| 0B.7 · Intervention | What can each participant discover in time? Who may advise, resist or redirect the action? |
| 0B.8 · Planning | How do time, evidence and competence limit the plans a hero considers? When do goals justify search (GOAP) or hierarchical task decomposition (HTN)? |
| 0B.9 · Simulation | How do agents compete for resources with different knowledge? Measure bounded reconsideration, CPU, memory, storage and replay on modest hardware. |
| 0B.10 · Native integration | What can the game confirm about an attempt, its outcome and who could observe it? |

## When to switch from planning to delivery

```mermaid
flowchart LR
    M["GitHub milestone and feature issues"] --> Q{"Can we test one player outcome?"}
    Q -->|No| D["Resolve the blocking question"]
    D --> Q
    Q -->|Yes| I["Implement and playtest"]
    I --> E{"Pre-release checks passed?"}
    E -->|Gaps| I
    E -->|Yes| R["Run release and verify Workshop"]
    R -->|Verified| C["Record evidence and close milestone"]
    C --> F["Review player feedback"]
    F --> M
```

| Moment | Evidence to look for | Next action |
|---|---|---|
| Choose a release | The GitHub milestone description states the player goal, exclusions and release exit criteria. | Assign [suite feature issues](https://github.com/hvtk-lab/hero-ai-contract/issues) to it. Keep each feature's acceptance checks, tester, component PRs and results on its issue. |
| Stop designing | One player action has a known starting state, expected result, failure or interruption case and a way to verify both. The milestone's 0C Technical Seam records the current release baseline, shared wire pattern, storage boundaries and issue handoff. | Lock the milestone's 0C Technical Seam under `docs/engineering/seams/`, link it from this page and the active change, and start with a test that reproduces the problem. Defer unrelated design decisions. |
| Implement and play | A reviewed change connects the affected components. Deterministic checks cover applicable isolation, retries, reload and rewind. | Have a player try the actual scenario. Record the build, results and remaining gaps on the issue. A missing native capability calls for a focused check or a scope decision. |
| Release | The agreed scope passes pre-release checks. | Follow the [release runbook](https://github.com/hvtk-lab/game-companion/blob/main/docs/RELEASE_RUNBOOK.md) through QA, approved publication and Workshop verification. Record component tags, package evidence, known limits and the [feature map](../openspec/feature-map.md) in the milestone description. Close the milestone only when all exit criteria pass. |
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

Use these goals to group related player improvements. GitHub milestones set actual release scope and order. The numbers below identify delivery goals independently of GitHub milestone numbers.

| Phase | Player-visible result |
|---|---|
| 1 · Living world foundations | Follow an event in the journal and see the right history after loading a save. |
| 2 · Autonomous social activities | Discover an initiative that NPCs pursued on their own. |
| 3 · Interaction and intervention | Initiate, respond, intervene or stand aside and understand what each participant decided. |
| 4 · Governance | Delegate work, investigate a problem and change direction within the player's authority. |
| 5 · Strategic automation | See factions coordinate a campaign and adapt when circumstances change. |
| 6 · Expansion and refinement | Use more supported activities with improvements informed by performance, balance and player feedback. |
