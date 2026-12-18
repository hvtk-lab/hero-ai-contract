# ADR-0003 — Preserve native relationship observations

- Status: **Accepted** (contract ported to `main`; bridge capture and
  server reconciliation pending; see
  [TD-0002](../technical-designs/0002-native-social-snapshots.md))

## Context

Profile reads a directed dictionary. Guo Tu can have level −3 toward Zhang He
while Zhang He has no entry for Guo Tu. Sorting both IDs into a HeroPair loses
that distinction. Officer List can show Stranger and Antagonistic together.
Player metrics can reflect historical data from either direction.

## Decision

Keep native observations separate from simulated relationships. The hero row
owns outgoing levels and describes each partner's roles. The session supplies
the player identity. Preserve player stage, displayed level and total alongside
the existing player relation and four metrics. Transmit raw numeric codes.
Keep names of referenced nonparticipants separate from simulation eligibility.

## Outcomes

Use HeroPair for shared state such as compatibility. Never infer a reverse
entry, player stage, exact metrics or a mutual bond from a dictionary level.
Preserve simulation history when a new snapshot replaces native observations.
See [TD-0002](../technical-designs/0002-native-social-snapshots.md).
