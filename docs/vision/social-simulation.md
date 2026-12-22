# Vision — Social Simulation

*Why we are building it and where it is going. This is direction, not a
spec: required behavior belongs in `docs/specs/`, evidence in
`docs/research/`, mechanisms in technical designs.*

## Why

The game's heroes should have a social life of their own, not only
reactions to the player. The mod's long-term value is NPCs who form,
test, and remember relationships with each other — friendships,
rivalries, sworn bonds — in ways the player can observe, join, or
disrupt, rather than a second skin over player-triggered events.

Two truths bound everything below:

- **The native game is the ground truth for game state.** What the game
  stores and displays is what "is". The mod observes it, and may only
  change it through verified native paths.
- **The mod simulation is the source of new intention.** Experiences,
  proposals, and progress the game does not model live in the server,
  clearly separated from native observations (ADR-0003).

Success also means the Constitution's floor holds throughout: no save
corruption, deterministic tests before in-game reliance, and decisions a
developer can replay and explain.

## Direction

- **Behavior:** Utility-style scoring of candidate actions, with a
  decision trace as the explanation surface. Direction only — no
  specific algorithm is specified yet.
- **Personality baseline (later layer):** historical heroes may receive
  an initial disposition bias derived from biography. Decisions already
  taken: biography is only a starting bias, never foreknowledge — an
  NPC in 190 does not know a betrayal of 198; the game's own character
  writing is the primary source, external history is secondary; any
  extracted profile is produced offline, reviewed, and versioned, so
  gameplay needs no player API key, no internet, and no local model.
- **No invented native rules:** caps, thresholds, and eligibility come
  from tracing the game. Where native behavior is unknown, the mod
  tracks actual outcomes instead of simulating a guessed formula.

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

## Non-Goals

- No standalone documentation repository or spec framework; docs live
  with the code they describe (org `DOCUMENTATION.md`).
- No runtime LLM requirement for gameplay.
- No mod-side override of native limits or progression rules.
