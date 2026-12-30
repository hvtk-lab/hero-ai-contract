# Phase 0B.2.1–0B.2.3 · Personal relationships

## Why

A hero may admire a rival, feel a debt nobody else recognizes and mistake a failed attempt for betrayal. We need to explain those decisions without assigning the same feelings or knowledge to both people.

## What Changes

- Record D36–D59 as design decisions with dated examples and acceptance scenarios.
- Leave kinship policy, inheritance rules, formulas, wire types, storage, gameplay and release behavior unchanged.

## Capabilities

### New Capabilities

- `personal-relationships` — distinguish each hero's judgments, claims and obligations from shared bonds and events.

### Modified Capabilities

None.

## Impact

Only `hero-ai-contract` changes. Existing pages explain native evidence, household service and decisions. They leave the following personal relationship questions open. Suite architecture maintainers revise each topic when its answer changes. The relationship index links the three topics and decision record. The suite index and feature map link the new design spec.

| Operation | Repository path | Question or purpose |
|---|---|---|
| Add | `docs/architecture/relationships/personal-attitudes.md` | How can opinions diverge by context, source and date? |
| Add | `docs/architecture/relationships/commitments-and-obligations.md` | Who owes what, and who decides whether a promise was kept? |
| Add | `docs/architecture/relationships/personal-bonds.md` | How do relationships form, coexist, lapse and resume? |
| Edit | `docs/architecture/relationships/README.md` | Route decisions and distinguish future work. |
| Edit | `docs/README.md` | Index design guarantees alongside runtime specs. |
| Add | `docs/engineering/adr/0005-personal-relationships.md` | Explain why shared history needs separate personal accounts. Revisit if the representation of mutual commitments changes. |
| Add | `openspec/specs/personal-relationships/spec.md` | Define how to test the design at its boundaries. Revise with accepted guarantees. |
| Edit | `openspec/feature-map.md` | Identify design coverage separately from tagged behavior. |
