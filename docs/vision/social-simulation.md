# Social Simulation

Relationships are the first application of [NPC agency](product-vision.md).
A hero might independently repay a debt, ask the player whether an ally
can be trusted, or approach that ally directly. What happens next gives
each participant a different experience to remember.

## First prototype — NPC sworn brotherhood

One hero may want to swear an oath while the other still distrusts them.
Use each hero's memories and attitudes to explain their choices. Let each
side decide independently, then distinguish mutual agreement from a bond
confirmed by the game. See [Deliberation](deliberation.md) and the
[Relationship Domain](../architecture/relationship-domain.md).

Keep observed relationships separate from simulated intentions. Learn
caps, thresholds, and eligibility from native behavior. Where a rule
remains unknown, record actual outcomes and respect native limits.

## Milestones

### Milestone 1 — Native Relationship Reconciliation (current)

Make server and game agree on relationships without duplicates,
silent overwrites, or false success reports: directional native capture,
verified mutations, persistence with timeline rewind, three-way
reconciliation in shadow mode first, then controlled synchronization.

Exit criteria: for any pair, we can answer what the game stores, what
the mod intends, and whether the game applied and persisted a requested
change — correctly across tick, monthly processing, save, and reload.

### Milestone 2 — Autonomous Social Simulation

Directional dispositions, personality and native-constraint awareness,
social memories, biography baseline, and autonomous intentions —
including NPC ↔ NPC sworn brotherhood decided on both sides.

### Milestone 3 — Emergent Social World

Friendship and rivalry dynamics, loyalty and betrayal, reconciliation
between NPCs, evolving dispositions, and explainable social history.
