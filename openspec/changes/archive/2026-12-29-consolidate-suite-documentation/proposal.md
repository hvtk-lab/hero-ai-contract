## Why

A contributor starting from the organization guide gets a different answer about requirements and task ownership from one starting in the contract checkout. Some guides also point to an old dashboard repository or describe implemented behavior as pending. Give a fresh session one route from a question to its owner and checks.

## What Changes

Connect the shared governance, issue forms, PR template, project instructions and release guides. Move two sets of established guarantees out of implementation proposals and into scenarios. Retain evidence, rationale and versioned history at their existing addresses. Keep Hero Agency as a design baseline.

## Capabilities

### New Capabilities

- `campaign-continuity` covers campaign identity, replay and restoration of active history.
- `native-social-observations` covers direction, independent sources, completeness and unknown values.

### Modified Capabilities

None. Hero Agency already covers independent decisions, recognition, timing and consequences.

## Impact

The following paths are relative to each checkout. The change artifacts and their archive move are implicit.

| Repository | Path | Operation | Reason |
|---|---|---|---|
| .github | `AGENTS.md` | add | Give maintainers an entry point and template checks |
| .github | `CONSTITUTION.md` | edit | Set shared design values and distinguish implementation choices |
| .github | `DOCUMENTATION.md` | edit | Replace competing maps with one routing and maintenance policy |
| .github | `CONTRIBUTING.md` | edit | Route a first change to the owner |
| .github | `WORKFLOW.md` | edit | Align issue, PR and release responsibilities with actual checks |
| .github | `VERSIONING.md` | edit | Describe component publication and Workshop staging |
| .github | `profile/README.md` | edit | Direct contributors to the shared process |
| .github | `PULL_REQUEST_TEMPLATE.md` | edit | Prompt for change scope, evidence and companion reviews |
| .github | `.github/ISSUE_TEMPLATE/feature.yml` | edit | Distinguish shared requirements from size |
| .github | `.github/ISSUE_TEMPLATE/bug.yml` | edit | Ask for scoped, shareable evidence |
| hero-ai-contract | `openspec/README.md` | edit | Give resumable commands and exceptions |
| hero-ai-contract | `openspec/config.yaml` | edit | Align generator guidance with ownership |
| hero-ai-contract | `openspec/specs/campaign-continuity/spec.md` | add | Extract active history guarantees |
| hero-ai-contract | `openspec/specs/native-social-observations/spec.md` | add | Extract snapshot guarantees |
| hero-ai-contract | `docs/README.md` | edit | Replace repeated maps with a suite index |
| hero-ai-contract | `docs/vision/product-vision.md` | edit | Apply organization values to a campaign and retain development |
| hero-ai-contract | `docs/vision/autonomous-decision-making.md` | edit | Connect impulse, call and review to the agency model |
| hero-ai-contract | `docs/vision/social-simulation.md` | edit | Preserve deferred rivalry choices as an example |
| hero-ai-contract | `docs/architecture/hero-agency/README.md` | edit | Show recognition and feasible decisions in the diagram |
| hero-ai-contract | `docs/architecture/hero-agency/decisions-and-consequences.md` | edit | Stress-test conflicting motives, expiry and memory |
| hero-ai-contract | `docs/architecture/system-overview.md` | edit | Separate observed topology from aspirations |
| hero-ai-contract | `docs/architecture/feature-map.md` | edit | Identify release baselines and evidence |
| hero-ai-contract | `docs/architecture/relationship-domain.md` | edit | Qualify reconciliation coverage and link requirements |
| hero-ai-contract | `docs/engineering/adr/0001-local-kotlin-sidecar.md` | edit | Clarify original assumptions and current launch path |
| hero-ai-contract | `docs/engineering/adr/0002-golden-json-fixtures.md` | edit | Correct consumer name and fixture scope |
| hero-ai-contract | `docs/engineering/adr/0003-native-relationships.md` | edit | Replace stale rollout label with implementation link |
| hero-ai-contract | `docs/engineering/technical-designs/0000-technical-design-template.md` | edit | Reserve for lasting implementation details |
| hero-ai-contract | `docs/engineering/technical-designs/0001-campaign-isolation-and-rewind.md` | edit | Document transaction and test coverage |
| hero-ai-contract | `docs/engineering/technical-designs/0002-native-social-snapshots.md` | edit | Replace stale migration checklist with source and test references |
| game-bridge | `docs/native/binding-map.md` | edit | Explain compatibility warning and evidence |
| game-bridge | `docs/native/devtools-ipc.md` | edit | Clarify mutation precautions and dev-only boundary |
| game-bridge | `release/README.md` | edit | Link release order and pin check |
| game-companion | `docs/CHANGELOG_STANDARD.md` | edit | Link shared version policy and make example reusable |
| game-companion | `docs/RELEASE_RUNBOOK.md` | edit | Clarify publication sequence, review and verification |
| game-bridge | `README.md` | edit | Connect users to local development and shared design |
| game-bridge | `AGENTS.md` | edit | Route shared work and consolidate local verification |
| game-companion | `README.md` | edit | Connect users to local development and shared design |
| game-companion | `AGENTS.md` | edit | Route shared work and consolidate local verification |
| hero-ai-contract | `README.md` | edit | Connect users to local development and shared design |
| hero-ai-contract | `AGENTS.md` | edit | Route shared work and consolidate local verification |
| hero-ai-server | `README.md` | edit | Connect users to local development and shared design |
| hero-ai-server | `AGENTS.md` | edit | Route shared work and consolidate local verification |

## Exclusions

No edits or review inside `game-bridge/docs/native/investigations/` or the `guide/` and `workshop/` trees of game-companion. No runtime, release artifact, CI execution policy, generated skill, prior archive or license changes. No decision on the paused #32 feature and no publication.
