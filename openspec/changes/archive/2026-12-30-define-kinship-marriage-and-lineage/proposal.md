# Phase 0B.2.4 · Kinship, marriage and lineage

## Why

An adopted heir can learn of hidden ancestry, remain loyal to his adoptive family and face competing claims. A single label cannot explain what each participant knew at an earlier date or what action was permitted.

## What Changes

- Record D60–D84 using dated evidence and separate perspectives (D1–D35), scoped duties and mutual commitments (D41–D59). Keep all earlier decisions.
- Leave household service, inheritance, population generation, exact eligibility thresholds and native repair open. No runtime, save, wire or release changes.

## Capabilities

### New Capabilities

- `family-relationships` — design guarantees for kinship, institutions, family history and decisions under uncertainty.

### Modified Capabilities

None.

## Impact

Only `hero-ai-contract` changes. The native evidence page covers observed labels. The personal bond pages explain individual choices. Neither owns genealogy, clan authority, family continuity or disputed eligibility. Suite architecture maintainers update the four topics when those answers change. The relationship index links each and the ADR. The suite index and feature map link the spec.

| Operation | Repository path | Question or purpose |
|---|---|---|
| Add | `docs/architecture/relationships/kinship-and-lineage.md` | Which paths connect relatives across generations? |
| Add | `docs/architecture/relationships/clans.md` | Who can speak for a clan when branches disagree? |
| Add | `docs/architecture/relationships/marriage-and-children.md` | What continues after a marriage or caregiving arrangement changes? |
| Add | `docs/architecture/relationships/family-evidence.md` | What can a record establish or block at a given date? |
| Edit | `docs/architecture/relationships/README.md` | Index the decisions and route open questions. |
| Edit | `docs/architecture/domain-overview.md` | Extend the accepted range and advance the discussion. |
| Edit | `docs/architecture/relationships/personal-and-household.md` | Connect native observations to policy and qualify remaining gaps. |
| Edit | `docs/architecture/relationship-domain.md` | Show unresolved eligibility on the existing decision path. |
| Edit | `docs/README.md` | Index the design and its rationale. |
| Add | `docs/engineering/adr/0006-family-relationships.md` | Explain why descent, recognition and permission differ. Revisit if evidence authority changes. |
| Add | `openspec/specs/family-relationships/spec.md` | Own family acceptance scenarios. Revise with approved guarantees. |
| Edit | `openspec/feature-map.md` | Distinguish design coverage from release claims. |

Retain the governance vision, native investigation, shipped rules and existing scenarios. They describe intent, measurements or earlier guarantees. No pages retire and no companion changes are required.
