# Hero AI Suite — Documentation Index

Playing Heroes Have Souls? [Open the Player Guide](https://hvtk-lab.github.io/game-companion/) or [explore shipped gameplay and HTTP flows in the Feature Map](architecture/feature-map.md).

Documentation index for the **Hero AI Suite** (`hero-ai-contract`, `hero-ai-server`, `hero-ai-dashboard`, and the Hero AI wire of `game-bridge`).

*Organization-wide Constitution, Workflow, and PR template live in [`hvtk-lab/.github`](https://github.com/hvtk-lab/.github).*

[Resume a change or start a new one](../openspec/README.md) · [Accepted design requirements](../openspec/specs/hero-agency/spec.md)

## 0. Doc Map

| # | Question | Lives in |
|---|---|---|
| 1 | Why does HVTK Lab exist & how do PRs/Issues work? | [`hvtk-lab/.github`](https://github.com/hvtk-lab/.github) (`CONSTITUTION.md`, `WORKFLOW.md`) |
| 2 | What must an agent know before editing this repo? | `<repo>/AGENTS.md` |
| 3 | How do I play and configure Heroes Have Souls? | [Player Guide (`game-companion`)](https://hvtk-lab.github.io/game-companion/) |
| 4 | How is the Hero AI system structured end-to-end? | [`architecture/system-overview.md`](./architecture/system-overview.md) |
| 5 | What actually shipped in gameplay and HTTP flows? | [`architecture/feature-map.md`](./architecture/feature-map.md) |
| 6 | What is on the wire (DTOs & golden fixtures)? | `hero-ai-contract` Kotlin modules + exported JSON fixtures |
| 7 | Why was a single technical decision made? | [`engineering/adr/`](./engineering/adr/) |
| 8 | How is a specific subsystem designed technically? | [`engineering/technical-designs/`](./engineering/technical-designs/) |
| 9 | What are we building now / next? | GitHub Issues in `hero-ai-contract` (cross-repo) or each repo |
| 10 | Where is the product going? | [Vision and reading guide](./vision/README.md) |
| 11 | What is the relationship model (axes, states, conflicts)? | [`architecture/relationship-domain.md`](./architecture/relationship-domain.md) |
| 12 | Which native relationship behaviors affect the suite? | [`research/native-social/`](./research/native-social/README.md) |
| 13 | What can the game guide, other games and mods teach us? | [Design references](./research/references/README.md) |

## 1. Repositories in the Hero AI Suite

| Repository | Stack | Role |
|---|---|---|
| [`hero-ai-contract`](https://github.com/hvtk-lab/hero-ai-contract) | Kotlin Multiplatform (`kotlinx.serialization`) | Wire DTOs, golden JSON fixtures, Hero AI docs |
| [`hero-ai-server`](https://github.com/hvtk-lab/hero-ai-server) | Kotlin (`Ktor` + `Room 3` `@Fts5` + optional Rust `UniFFI`) | Local sidecar: engines, independent `memory.db`, optional LLM |
| [`hero-ai-dashboard`](https://github.com/hvtk-lab/hero-ai-dashboard) | Kotlin (`Compose Multiplatform` Desktop/Web) | On-demand UI for memories, hierarchy, suggestions, LLM config |
| [`game-bridge`](https://github.com/hvtk-lab/game-bridge) | C# (`.NET` / BepInEx 6 IL2CPP / Harmony) | Thin in-game forwarder & command executor |

## 2. Product & Architecture

**Start with the [domain map](architecture/domain-overview.md)** for the proposed design. Follow [capabilities](architecture/capabilities/README.md), [activities](architecture/activities/README.md) and [hero development](architecture/hero-development/README.md) from native observations to individual decisions.

- [Vision](./vision/README.md) — how individual judgment, delegated authority and competing loyalties shape strategy across the campaign map
- [Relationship Domain](./architecture/relationship-domain.md) — directional axes, native/simulated/effective states, conflict policy
- [Relationship design discussion](./architecture/relationships/README.md) — personal bonds, household service, governance, internal and external affairs, and military command

## 3. Engineering Index

- **ADRs**:
  - [ADR-0001: Decoupled Local Kotlin Sidecar](./engineering/adr/0001-local-kotlin-sidecar.md)
  - [ADR-0002: Golden JSON Fixtures for Kotlin–C# Sync](./engineering/adr/0002-golden-json-fixtures.md)
  - [ADR-0003: Preserve Native Relationship Observations](./engineering/adr/0003-native-relationships.md)
- **Technical Designs**:
  - [TD-0001: Campaign Isolation and Save/Load Rewind](./engineering/technical-designs/0001-campaign-isolation-and-rewind.md)
  - [TD-0002: Native Social Snapshots](./engineering/technical-designs/0002-native-social-snapshots.md)
- **Research**:
  - [Native Social Research](./research/native-social/README.md) — directionality, progression and evidence of social bonds
  - [Design references](./research/references/README.md) — life outside office, clan politics and campaign decisions
