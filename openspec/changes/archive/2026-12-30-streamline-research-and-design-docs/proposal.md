## Why

A new contributor tracing an officer's choices encounters several accounts of the same decision cycle. Some research pages also give rollout instructions. Make it clear where to look and which source changes when the evidence changes.

## What Changes

Combine the development narrative, separate research from policy, and add short task routes and optional change research. Keep the documentation structure stable by default.

## Capabilities

No requirement changes. No runtime, bridge reports, player material, generated skills or existing archive edits.

## Impact

All paths below are in `hero-ai-contract`. The change also includes a one-time [research.md](research.md) audit beside this proposal.

| Path | Operation | Reason |
|---|---|---|
| `openspec/README.md` | Edit | Describe optional research, disposition and page criteria |
| `openspec/config.yaml` | Edit | Apply the same guidance to new changes |
| `docs/README.md` | Edit | Route agents by task |
| `docs/vision/autonomous-decision-making.md` | Edit | Keep the player perspective and point to the model |
| `docs/architecture/hero-development/README.md` | Edit | Bring learning, career and aspirations together |
| `docs/architecture/hero-development/experience-and-learning.md` | Retire | Move the learning example and evidence distinctions into the overview |
| `docs/architecture/hero-development/career-and-social-development.md` | Retire | Integrate the career example and diagram |
| `docs/architecture/hero-development/motivations-and-aspirations.md` | Retire | Fold the appointment choice into development and link the agency cycle |
| `docs/architecture/hero-agency/README.md` | Edit | Keep decision mechanics with agency |
| `docs/architecture/hero-agency/decisions-and-consequences.md` | Edit | Relink learning |
| `docs/architecture/hero-agency/pressures-and-judgment.md` | Edit | Relink motivations |
| `docs/architecture/activities/outcomes-and-attribution.md` | Edit | Relink learning |
| `docs/architecture/capabilities/attributes-and-development.md` | Edit | Relink learning |
| `docs/architecture/relationships/README.md` | Edit | Distinguish offices from assignments and relink careers |
| `docs/architecture/relationships/personal-and-household.md` | Edit | Relink careers |
| `docs/research/native-social/README.md` | Edit | Index observations and external references at the existing address |
| `docs/research/native-social/relationship-model.md` | Edit | Label survey results and link the design |
| `docs/research/native-social/relationship-progression.md` | Edit | Separate samples, limits and open questions from policy |
| `docs/research/native-social/social-bonds.md` | Edit | Scope single-pair evidence |
| `docs/research/references/README.md` | Edit | Clarify the limits of guide evidence |
| `docs/engineering/technical-designs/0002-native-social-snapshots.md` | Edit | Retain enum rollout guidance with compatibility |
