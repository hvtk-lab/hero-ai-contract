# ADR-0008 — Separate faction membership from allegiance

- Status — Accepted for design
- Date — 2026-12-30
- Related work — [Political requirements](../../../openspec/specs/faction-allegiance/spec.md) · [Clan organization](0007-clan-organization.md)

## Context

Guan Yu can accept duties under Cao Cao while intending to return to Liu Bei. A roster, Loyalty reading and public declaration each answer different questions. Only some observers may know the terms of his departure.

## Decision

Use [formal service](../../architecture/relationships/political-allegiance.md) to identify institutional standing and applicable duties. Allow multiple conditional commitments alongside one ordinary active membership and preserve evidenced exceptions. Keep native Loyalty, personal judgment, actions and [accounts of betrayal](../../architecture/relationships/political-transitions.md) independently dated.

## Alternatives considered

One score cannot explain loyal dissent or obedience under duress. Ignoring membership would hide the duties an institution can enforce. Assigning everyone the same account of a departure would reveal private agreements.

## Consequences

A collective transfer can change official service immediately while each officer learns and responds separately. Revisit the ordinary membership assumption if supported cases make concurrent formal service routine. Native actions still require verified eligibility and outcomes.
