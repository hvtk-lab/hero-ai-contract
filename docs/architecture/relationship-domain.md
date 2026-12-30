# Relationship Domain

Use this page to reconcile game observations with simulation history. Start with the [relationship map](relationships/README.md) for attitudes, obligations, bonds and institutions. [ADR-0003](../engineering/adr/0003-native-relationships.md) explains why we preserve directed observations. [ADR-0005](../engineering/adr/0005-personal-relationships.md) explains why the participants can disagree.

## Directional by Default

In A → B, A owns the observation and the role describes B relative to A. A child's map can list a father while the father's map lists a child. Keep both directions separate. Guo Tu → Zhang He has level −3 in the [recorded example](../engineering/adr/0003-native-relationships.md#context). The reverse has no entry.

Existing models and commands use `HeroPair` to identify an unordered pair. Use explicit owner and target IDs for new directed observations. Reserve the pair alone for shared data such as compatibility. One direction cannot establish the reverse, a mutual bond or an exact score for the other hero.

## Five Axes, Kept Separate

These axes help compare integration data. The first four describe game observations. The fifth describes simulation state. None can tell us on its own [why Guo Jia trusts an adviser in one context](relationships/personal-attitudes.md) or [whether he believes a promise was broken](relationships/commitments-and-obligations.md).

| Axis | Meaning | Example |
|---|---|---|
| Type / role | Role of the target relative to the owner | Child vs Father across the same pair |
| Stage / path | Progression branch and position on it | Friend → GoodFriend → BestFriend |
| Level | Native-resolved numeric level, per direction | −3, 0, 2, 3, 5 |
| Metrics | Components of the NPC's relationship toward the player | Favor, Respect, Gratitude, Approval |
| Bond | Bond recorded by the simulation | `SWORN_BOND` pending game confirmation |

The bridge reports one normalized special role per directed partner. A spouse listed in both romance sources appears once as `SPOUSE`. That output limit still permits [concurrent personal and institutional ties](relationships/personal-and-household.md#check-household-service-when-the-oath-is-made).

Derive friendship, sworn, romance or blood paths only from known stages. Preserve unmapped codes. A missing stage differs from `NONE`. A negative level can accompany `Stranger` or stage `NONE`, and a sworn pair can lack a level entry. The [Liu Shi observations](relationships/personal-and-household.md#why-a-single-label-cannot-represent-the-evidence) show why level alone cannot recover a stage. Never take a maximum across native and simulated values to resolve these differences.

## Three States (and One Transition)

An **effective relationship** is the answer to a particular question on a selected campaign timeline and date. Identify the actor, viewer and proposed action where relevant. Two people can share an oath while only one knows of an alleged betrayal.

```mermaid
flowchart TD
    N[Native observations by owner] --> R[Resolve question at campaign date]
    S[Simulation history and pending actions] --> R
    R --> E[Evidence and gaps for this viewer]
    E --> V[Lookup or journal]
    R --> K[What the acting hero knows]
    K --> D[Hero weighs a choice]
    D -->|Private promise made| S
    D -->|Proposed game action| C[Check eligibility and authority]
    R --> C
    C -->|Supported and authorized| B[Bridge rechecks and attempts]
    C -->|Blocked, uncertain or unavailable| H[Defer or reconsider]
    B -->|Observe result| N
```

| State | Example and limit |
|---|---|
| Native observation | The game reports a sworn role for one owner. It leaves the other direction and private trust open. |
| Simulated relationship | Xun Yu privately promises protection. His obligation can guide him even if there is no corresponding game role. |
| Effective relationship | A journal uses the viewer's evidence. A hero acts on their own understanding. [Family eligibility](relationships/family-evidence.md#may-this-action-proceed) distinguishes ordinary gaps from credible conflicts. The game determines native eligibility. |
| Pending transition | A requested native change awaits verification. Agreement, dispatch and acknowledgment alone cannot establish the native outcome. |

On [restore](foundations/authority-and-reconciliation.md#a-restore-that-exposes-a-conflict), check reopened commands against evidence at the cutoff. A stale roster cannot undo a pending update. Retain conflicting observations and verify the outcome before any retry. See the [runtime guard](../../openspec/specs/social-simulation/spec.md#requirement-guard-pending-changes) and [restore design](../../openspec/specs/campaign-history/spec.md#requirement-ownership-of-consequences).

## Observation Completeness

Distinguish an **unavailable** source, a complete **empty** map, an **absent** partner in a complete map and an **explicit zero**. An unreadable source leaves a prior role unresolved. Use the [observation requirements](../../openspec/specs/native-social-observations/spec.md) for guarantees, [TD-0002](../engineering/technical-designs/0002-native-social-snapshots.md) for mapping and [native research](../research/native-social/README.md) for evidence.

## Existing Conflict Rules and Their Scope

- The bridge clears stale sworn entries when a spouse or lover bond
  exists, including on load (bridge PR #55). This cleanup rule does
  not establish a global priority order for server reconciliation.
- The server blocks sworn bonds between lovers or spouses. A player-marked
  crush also blocks sworn proposals between the player and that NPC.
  The mark does not restrict the NPC's sworn proposals with other NPCs
  (hero-ai-server PR #37).
- Stale level entries on NPC ↔ NPC sworn pairs are cleared on load;
  level promotion to 5 is player-path only (bridge PR #55).

Check restrictions for the particular operation. Use the [feature map](../../openspec/feature-map.md) for tagged coverage and [#27](https://github.com/hvtk-lab/hero-ai-contract/issues/27) for design context.
