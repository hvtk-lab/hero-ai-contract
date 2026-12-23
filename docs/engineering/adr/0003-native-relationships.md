# ADR-0003 — Preserve native relationship observations

- Status: **Accepted** (bridge capture and
  server reconciliation pending; see
  [TD-0002](../technical-designs/0002-native-social-snapshots.md))

## Context

Profile reads a directed dictionary. Guo Tu can have level −3 toward Zhang He
while Zhang He has no entry for Guo Tu. Sorting both IDs into a HeroPair loses
that distinction. Officer List can show Stranger and Antagonistic together.
Player metrics can reflect historical data from either direction.

## Decision

The contract defines the domain vocabulary. Bridge Interop validates and
normalizes native storage before sending a snapshot. Each owner reports
one special role per partner, directional levels and an atomic player
relationship. A spouse can appear in two native collections but has one
wire role. Keep raw conflicts in bridge diagnostics. Omit any incomplete
map without suppressing the other observations.

Wrap a known level or stage and its unmapped alternative in one value.
Exactly one of the enum and the raw code must be present. Derive the path
only for known stages. The session supplies player identity. Key referenced
names by hero ID outside the simulation roster.

## Outcomes

Use HeroPair for shared state such as compatibility. Never infer a reverse
entry, player stage, exact metrics or a mutual bond from a dictionary level.
Preserve simulation history when a new snapshot replaces native observations.
Named levels increase payload size relative to integers. Measure representative
ticks before optimizing. No consumer should need native enum ordinals.
See [TD-0002](../technical-designs/0002-native-social-snapshots.md).
