# ADR-0004 — Keep dated states alongside events and personal histories

- Status — Accepted for design
- Date — 2026-12-30
- Related work — [Campaign history](../../../openspec/specs/campaign-history/spec.md) · [Hero agency](../../../openspec/specs/hero-agency/spec.md)

## Context

A campaign can begin observation midway through a Governor's term. An appointment may reach two officers on different days. Restoring an earlier save can leave the office intact while removing one officer's knowledge of it.

## Decision

Keep historical states, events and their evidence distinguishable. Preserve how and when each hero learned, interpreted and revised an account. Resolve both histories at the selected campaign cutoff. See the [appointment example](../../architecture/foundations/README.md#one-appointment-three-histories).

## Alternatives considered

Current state alone loses the authority held at a past decision. Reconstructing everything from events assumes the game exposes every transition. Sharing a single account with every hero reveals private events and makes late warnings impossible to explain.

## Consequences

Partial histories remain useful. Corrections and rewinds have distinct meanings. Reconciliation and retention must preserve supported earlier views. The choice leaves storage, event transport and save identification open. Revisit if the game provides a complete, ordered and restorable history of events and individual access.
