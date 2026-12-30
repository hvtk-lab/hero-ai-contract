# Phase 0B.1 · Campaign history and personal perspective

## Why

Two dated observations can establish that an office changed hands while leaving the cause unknown. A hero may confidently blame the wrong person. A restored save may predate the accusation but follow the appointment. Future designs need a common answer to what survives.

## What Changes

Consolidate D1–D35 in the architecture, record the choice to keep historical states alongside events and specify the new design guarantees. Use Phase 0A as evidence with explicit limits. Exclude runtime changes, migrations, capture work, retention settings, scoring, scheduling and native takeover.

## Capabilities

### New Capabilities

- `campaign-history` — design requirements for evidence, identity, restoration and ownership of effects.

### Modified Capabilities

- `hero-agency` — add fallible judgment, communication choices and persistent intentions.

## Impact

Only `hero-ai-contract` changes. Suite architecture maintainers own the five foundation pages. The domain overview links their index, which links each topic. Revise each page when its answer changes. Existing domain pages cover individual activities and relationships. None resolves the following questions across domains.

| Operation | Repository path | Question or purpose |
|---|---|---|
| Add | `docs/architecture/foundations/README.md` | How do the decisions fit together across a restore? |
| Add | `docs/architecture/foundations/identity-and-continuity.md` | What persists across service, succession and branches? |
| Add | `docs/architecture/foundations/world-history-and-evidence.md` | What history can dated evidence establish? |
| Add | `docs/architecture/foundations/knowledge-and-perspective.md` | How can one event leave different personal histories? |
| Add | `docs/architecture/foundations/authority-and-reconciliation.md` | Who owns a disputed fact, effect or decision? |
| Edit | `docs/architecture/domain-overview.md` | Route readers to the shared model. |
| Edit | `docs/README.md` | Connect the suite index to the design specification. |
| Add | `docs/engineering/adr/0004-campaign-history.md` | Record why incomplete evidence requires both states and events. Revisit on changes to history reconstruction. Link from foundations. |
| Add | `openspec/specs/campaign-history/spec.md` | Define shared history scenarios. |
| Edit | `openspec/specs/hero-agency/spec.md` | Extend personal decision scenarios. |
| Edit | `openspec/feature-map.md` | Index history as design only. |
