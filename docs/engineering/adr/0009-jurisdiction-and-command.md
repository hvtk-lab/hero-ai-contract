# ADR-0009 — Evaluate authority for each decision

- Status — Accepted for design
- Date — 2026-12-30
- Related work — [Jurisdiction and command](../../../openspec/specs/jurisdiction-and-command/spec.md) · [Political allegiance](0008-faction-allegiance.md)

## Context

A governor serving under an expedition commander may still hold office. A city needs someone to pay its bills. The commander's authority over movement alone cannot answer who may spend the city's money.

## Decision

Combine ordinary office powers with [scoped mandates](../../architecture/relationships/jurisdiction-and-delegation.md), restrictions and dated jurisdiction. Trace each grant to its source. Evaluate institutional authority, knowledge of orders, willingness, automation control and native feasibility independently.

## Alternatives considered

A single hierarchy would grant civil powers to a temporary commander. Isolated permissions would hide which grants depend on a revoked delegation. Resolving conflicts by arrival time would let a delayed old instruction displace a revision.

## Consequences

Review each affected duty, grant, pending action and commitment during [handover](../../architecture/relationships/command-and-handover.md). A late notice can explain an officer's choice without restoring authority. Revisit the model if a new kind of institutional power cannot be explained by the existing sources and limits.
