# Relationship Domain

The conceptual model for relationships in the Hero AI Suite. Native
behavioral evidence lives in [`research/native-social/`](../research/native-social/README.md);
wire semantics in [TD-0002](../engineering/technical-designs/0002-native-social-snapshots.md);
the observation decision in [ADR-0003](../engineering/adr/0003-native-relationships.md).

## Directional by Default

Attitudes are directed: A toward B and B toward A are separate facts
and may differ or be absent independently (Guo Tu → Zhang He is
Antagonistic −3; the reverse has no entry). Existing relationship
models and commands use `HeroPair` to identify an unordered pair.
For new observations, use explicit source and target IDs for attitudes
and reserve the pair alone for shared data such as compatibility. Never
infer a reverse entry, a mutual bond, or exact scores from one
direction.

## Five Axes, Kept Separate

| Axis | Meaning | Example |
|---|---|---|
| Type / role | Social role each direction holds | Child vs Father across the same pair |
| Stage / path | Progression branch and position on it | Friend → GoodFriend → BestFriend |
| Level | Native-resolved numeric level, per direction | −3, 0, 2, 3, 5 |
| Metrics | Component counters (player ↔ NPC) | Favor, Respect, Gratitude, Approval |
| Bond | The mod's own social bond (e.g. `SWORN_BOND`) | Simulation-side commitment |

Friendship, sworn, romance, and blood are distinct progression branches.
The bridge resolves one special role per directed partner. A spouse listed
in both native romance sources appears once as `SPOUSE`. An independent
level can still describe attitude toward that partner. Verify allowed
transitions per branch. `Stranger` type with level −3 is valid, stage
None can carry a negative level, and a native sworn pair legitimately
has **no level entry** — so no generic rule like
`max(native.level, mod.level)` may be applied across axes.

## Three States (and One Transition)

```mermaid
flowchart LR
    G[Native Game] --> N[Native Observations]
    S[Mod Simulation] --> M[Simulated Relationships]
    N --> R[Reconciliation]
    M --> R
    R --> E[Effective Relationship]
    R --> C[Pending Transitions]
    C --> B[Bridge Execution]
    B --> G
    E --> UI[Lookup and Journal]
    E --> AI[Social Decisions]
```

| State | Meaning |
|---|---|
| Native observation | What the game actually stores and displays |
| Simulated relationship | What the mod has experienced, proposed, or intends |
| Effective relationship | The reconciled result both sides act on |
| Pending transition | A simulated change not yet confirmed by native execution |

Only the first two exist as captured/simulated data today; the
reconciliation engine that derives the last two is planned in
[issue #27](https://github.com/hvtk-lab/hero-ai-contract/issues/27).
Until it lands, simulated and native states must stay separately
labelled, and success must not be reported from simulation alone.

## Observation Completeness

Any captured map distinguishes: **Unavailable** (source unreadable),
**Empty** (read, zero entries), **Absent** (no key for this partner in
a complete read), and **Explicit zero** (key present, value 0).
Collapsing these states is what loses directionality; the wire rules
for preserving them are in TD-0002.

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

Reconciliation should evaluate each axis separately and preserve these
rules when deciding which transitions are valid.
