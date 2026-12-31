# Hero AI Suite

[Play Heroes Have Souls](https://hvtk-lab.github.io/game-companion/) · [Resume or propose work](../openspec/README.md) · [Organization documentation rules](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md)

## Short reading paths

Read the affected repository's `AGENTS.md` first. For shared work, check [OpenSpec status and handoff](../openspec/README.md#resume-first). Then pick the row for your task. Stop once you have the relevant question, evidence and checks.

| Task | First stop | Follow only as needed |
|---|---|---|
| Resume work | Active change's `tasks.md` → Handoff | Proposal scope, relevant delta and linked research |
| Choose the next release or pause planning | [Suite roadmap and first implementation candidate](roadmap.md) | [When to build, release and resume](roadmap.md#when-to-switch-from-planning-to-delivery) · [GitHub milestones](https://github.com/hvtk-lab/hero-ai-contract/milestones) |
| Resume Phase 0B planning | [Decision index and open questions](architecture/domain-overview.md#phase-0b-decision-index) | [Design review](../openspec/README.md#review-a-design-change) and the latest related handoff |
| Investigate native behavior | [Research index](research/native-social/README.md) | Owning bridge report → [research handling](../openspec/README.md#research-in-a-change) |
| Explore a player experience | [Vision questions](vision/README.md) | [Design references](research/references/README.md) → relevant domain concept |
| Change the model | [Domain map](architecture/domain-overview.md) | [Relationships and institutions](architecture/relationships/README.md), [evidence and reconciliation](architecture/relationship-domain.md), [capabilities](architecture/capabilities/README.md), [activities](architecture/activities/README.md), [agency](architecture/hero-agency/README.md) or [development](architecture/hero-development/README.md) |
| Change a guarantee or wire payload | Applicable spec below → [change workflow](../openspec/README.md#one-change-one-scope-list) | [Contract checks](../AGENTS.md) and [fixtures](../fixtures/v1/) |
| Debug or review a release | [Tagged feature map](../openspec/feature-map.md) → affected tests | [Runtime boundaries](architecture/system-overview.md) and relevant implementation note |
| Maintain documentation | [Page criteria](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md#before-creating-a-permanent-page) | Update the existing owner and verify inbound links |

## Requirements and implementation

Read only the row relevant to your change. Design requirements can precede implementation. For a particular release, verify the corresponding tagged sources.

| Concern | Contract | Rationale and implementation |
|---|---|---|
| Historical state, evidence and personal perspective | [Campaign history design](../openspec/specs/campaign-history/spec.md) | [Foundations](architecture/foundations/README.md) · [Decision record](engineering/adr/0004-campaign-history.md) |
| Personal attitudes, obligations and bonds | [Personal relationships design](../openspec/specs/personal-relationships/spec.md) | [Relationship map](architecture/relationships/README.md) · [Decision record](engineering/adr/0005-personal-relationships.md) |
| Kinship, marriage and lineage | [Family relationships design](../openspec/specs/family-relationships/spec.md) | [Family topics](architecture/relationships/README.md#kinship-marriage-and-lineage) · [Decision record](engineering/adr/0006-family-relationships.md) |
| Clan organization and retainer service | [Clan organization design](../openspec/specs/clan-organization/spec.md) | [Clans and service](architecture/relationships/README.md#clan-organization-households-and-retainer-service) · [Decision record](engineering/adr/0007-clan-organization.md) |
| Faction membership and allegiance | [Political design](../openspec/specs/faction-allegiance/spec.md) | [Service and allegiance](architecture/relationships/README.md#faction-membership-and-allegiance) · [Decision record](engineering/adr/0008-faction-allegiance.md) |
| Jurisdiction, authority and command | [Authority design](../openspec/specs/jurisdiction-and-command/spec.md) | [Offices, orders and handover](architecture/relationships/README.md#jurisdiction-authority-and-command) · [Decision record](engineering/adr/0009-jurisdiction-and-command.md) |
| Institutional continuity, succession and dissolution | [Succession design](../openspec/specs/institutional-succession/spec.md) | [Rival heirs, inheritance and partition](architecture/relationships/README.md#institutional-continuity-succession-and-dissolution) · [Decision record](engineering/adr/0010-institutional-succession.md) |
| [Hero capabilities](architecture/capabilities/README.md#phase-0b3-decisions) | [Capability design](../openspec/specs/hero-capabilities/spec.md) | [Attributes and learning](architecture/capabilities/attributes-and-development.md) · [Effectiveness](architecture/capabilities/effectiveness-and-modifiers.md) · [Selection](architecture/capabilities/officer-selection.md) · [Evidence ADR](engineering/adr/0011-capability-evidence.md) · [Selection ADR](engineering/adr/0012-officer-selection.md) |
| Decisions, knowledge and time | [Hero Agency design](../openspec/specs/hero-agency/spec.md) | [Pressures](architecture/hero-agency/pressures-and-judgment.md), [recognition](architecture/hero-agency/recognition-and-time.md), [consequences](architecture/hero-agency/decisions-and-consequences.md) |
| Campaign identity, replay and rewind | [Campaign continuity](../openspec/specs/campaign-continuity/spec.md) | [Sidecar decision](engineering/adr/0001-local-kotlin-sidecar.md) · [Storage and rewind](engineering/technical-designs/0001-campaign-isolation-and-rewind.md) |
| Knowledge of native relationships | [Native social observations](../openspec/specs/native-social-observations/spec.md) | [Observation decision](engineering/adr/0003-native-relationships.md) · [Snapshot mapping](engineering/technical-designs/0002-native-social-snapshots.md) |
| Simulation and player decisions | [Encounters](../openspec/specs/social-simulation/spec.md), [milestones](../openspec/specs/relationship-milestones/spec.md), [battles](../openspec/specs/battle-consequences/spec.md) | [Tagged implementations and tests](../openspec/feature-map.md#capability-coverage) |
| Kotlin and C# compatibility | [Golden fixture decision](engineering/adr/0002-golden-json-fixtures.md) | [Contract verification](../scripts/verify.sh) and [bridge tests](https://github.com/hvtk-lab/game-bridge/tree/main/tests/Hvtk.Bridge.Tests) |

For a lasting decision use the [ADR template](engineering/adr/0000-adr-template.md). For a complex implementation, update the relevant reference above. Follow [documentation ownership](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md) before adding another page.
