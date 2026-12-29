## Context

The shared guide predates OpenSpec. Four project entry points describe overlapping rules and the technical designs still mix future rollout with implemented behavior. A new session needs to identify the current question before loading detailed material.

## Goals / Non-Goals

Provide one entry route per audience and a testable baseline for two existing cross-repository contracts. Leave runtime and public release behavior unchanged.

## Decisions

- One shared OpenSpec root keeps a single scope and handoff for a change spanning several repos. Separate installations would split progress. Use the organization guide for ownership and the contract guide for commands. No second copy of tasks in an issue.
- Preserve stable addresses for the vision topics, domain diagrams, research, accepted ADRs, developer procedures and pinned feature walkthrough. They answer different questions. Fold redundant policy and command text into links. Use lasting technical notes for mappings and test pointers. OpenSpec design records one change's tradeoffs.
- Preserve the five values at organization level and apply them through a hero's development in the vision. Reuse the existing agency requirements. Keep the rival scenario illustrative. The reported UI failure belongs in bridge diagnostics and does not identify a particular player's cause.
- Review the shared workflow and contract baseline together, then check links from each consumer. Use published main URLs for stable cross-repo destinations and local sibling paths while reviewing unmerged material. CI callers, release categories, templates, packaging inputs and generated integrations keep their native locations.

## Disposition of the remaining material

| Area | Decision |
|---|---|
| Organization and repository GitHub files | Keep shared lint, four callers, release categories, build, publication and Pages workflows executable in place. Match author guidance to their inputs. Keep licenses intact. |
| Contract vision, domain diagrams and research | Keep focused topic pages and evidence where the suite index leads. The domain map describes proposed responsibilities. The feature map identifies versioned implementations. |
| Engineering references | Keep three ADRs and both technical designs at stable URLs. Remove proposal-era rollout lists and consolidate ownership tables and duplicate build rules. |
| Integration and developer material | Keep the verification worksheet, package install text and application entry files local. Point developer tools at the bridge protocol and release checks at their owner. |
| OpenSpec | Keep generated skills, the prior archive and the Hero Agency design spec intact. Review the workflow configuration separately from those generated files. |

## Risks / Trade-offs

A design spec could be mistaken for a released feature. State the scope in each purpose and point to tagged evidence. A pinned walkthrough ages deliberately, so record later differences separately. Check references, exclusion boundaries and the five working trees before archiving. No product or protocol migration is required.
