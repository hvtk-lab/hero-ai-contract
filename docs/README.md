# Hero AI Suite

[Play Heroes Have Souls](https://hvtk-lab.github.io/game-companion/) · [Resume or propose work](../openspec/README.md) · [Organization documentation rules](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md)

## Start with your question

| Question | Start here |
|---|---|
| What ships in a particular build? | [Feature map and release evidence](architecture/feature-map.md) |
| What runs where? | [System overview](architecture/system-overview.md) |
| What experience do we want? | [Vision reading guide](vision/README.md) |
| How do people, offices, activities and learning fit together? | [Domain map](architecture/domain-overview.md) → [Hero agency](architecture/hero-agency/README.md) |
| How do we represent a relationship? | [Observed and simulated states](architecture/relationship-domain.md) → [Overlapping roles](architecture/relationships/README.md) |
| What did we learn? | [Native observations](research/native-social/README.md) and [design references](research/references/README.md) |
| How do I change or verify the wire? | [Contract developer instructions](../AGENTS.md) and [fixtures](../fixtures/v1/) |

## Requirements and implementation

Read only the row relevant to your change. Design requirements can precede implementation. For a particular release, verify the corresponding tagged sources.

| Concern | Contract | Rationale and implementation |
|---|---|---|
| Decisions, knowledge and time | [Hero Agency design](../openspec/specs/hero-agency/spec.md) | [Pressures](architecture/hero-agency/pressures-and-judgment.md), [recognition](architecture/hero-agency/recognition-and-time.md), [consequences](architecture/hero-agency/decisions-and-consequences.md) |
| Campaign identity, replay and rewind | [Campaign continuity](../openspec/specs/campaign-continuity/spec.md) | [Sidecar decision](engineering/adr/0001-local-kotlin-sidecar.md) · [Storage and rewind](engineering/technical-designs/0001-campaign-isolation-and-rewind.md) |
| Knowledge of native relationships | [Native social observations](../openspec/specs/native-social-observations/spec.md) | [Observation decision](engineering/adr/0003-native-relationships.md) · [Snapshot mapping](engineering/technical-designs/0002-native-social-snapshots.md) |
| Kotlin and C# compatibility | [Golden fixture decision](engineering/adr/0002-golden-json-fixtures.md) | [Contract verification](../scripts/verify.sh) and [bridge tests](https://github.com/hvtk-lab/game-bridge/tree/main/tests/Hvtk.Bridge.Tests) |

For a lasting decision use the [ADR template](engineering/adr/0000-adr-template.md). For a complex implementation, update the relevant reference above. Follow [documentation ownership](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md) before adding another page.
