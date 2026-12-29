# ADR-0003 — Preserve native relationship observations

**Accepted.** See [TD-0002](../technical-designs/0002-native-social-snapshots.md) for implementation coverage.

## Context

Profile reads a directed dictionary. Guo Tu can have level −3 toward Zhang He
while Zhang He has no entry for Guo Tu. Sorting both IDs into a HeroPair loses
that distinction. Officer List can show Stranger and Antagonistic together.
Player metrics can reflect historical data from either direction.

## Decision

Keep each owner's native observations separate from shared pair state and from simulation history. Translate game storage at the bridge boundary so a new build can change its bindings without spreading native identifiers through the system.

## Alternatives considered

A single unordered pair is convenient for compatibility, but it loses the direction of an attitude. Replacing simulated history with each snapshot also erases the distinction between what a hero experienced and what the game currently reports.

## Outcomes

Reconciliation must compare sources explicitly. This adds payload and bookkeeping costs while preserving the evidence needed to explain a disagreement. See the [observation requirements](../../../openspec/specs/native-social-observations/spec.md) for the guarantees.
