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

The hero row owns independent directional levels, family roles, sworn bonds,
romantic dictionary membership and spouse-list membership. Capture each
source completely or omit it. Each partner has at most one family role
relative to the owner. Conflicting kinship labels make that owner's family
source unavailable. Other sources remain independent, including romantic
and spouse membership for the same partner.
Read player type, stage, displayed level,
metrics and total together. The session supplies the player identity.
The contract owns stable domain names. Bridge Interop translates build-specific
codes into string enums and preserves unmapped codes separately. Derive the
path only for known stages. Use hero IDs for every link and key display names
by ID outside the simulation roster.

## Outcomes

Use HeroPair for shared state such as compatibility. Never infer a reverse
entry, player stage, exact metrics or a mutual bond from a dictionary level.
Preserve simulation history when a new snapshot replaces native observations.
Named levels increase payload size relative to integers. Measure representative
ticks before optimizing. No consumer should need native enum ordinals.
See [TD-0002](../technical-designs/0002-native-social-snapshots.md).
