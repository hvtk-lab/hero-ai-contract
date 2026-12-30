## Context

[Issue #65](https://github.com/hvtk-lab/hero-ai-contract/issues/65) follows the [Phase 0A.1 controls](https://github.com/hvtk-lab/game-bridge/blob/e39a6f1/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-1-household-and-kinship-findings.md). K15 identifies candidate fields and a mother-only resolver caveat. Recheck the installed build before binding them.

## Goals / Non-Goals

Carry read-only observations through ingestion. Keep pair state, mutable bond handling, lookup, graph inference and release claims unchanged.

## Decisions

- A–B. Send optional scenarioFamily and liveFamily alongside the scalar compatibility map. One merged role would lose disagreements. Read direct fields, never infer a parent from a broad label.
- C–D. Each slot is nullable. Sets retain distinct IDs, including competing parents. Sibling roles describe the target, with SIBLING for unknown specificity. Keep any unmapped numeric role codes separately. Dictionary scores are not role codes.
- E–F. Append changed owner snapshots to an independent Room table. Keep the two sources in separate columns, normalize collection order and compare within the campaign. Capture day comes from the tick. A missing owner makes no report. A present owner with lost coverage leaves earlier observations accessible. Repeated identical reads cost no additional rows. Reuse the batch transaction and day cutoff. Save same-day changes in receipt order without claiming native chronology.

## Risks / Trade-offs

Owner snapshots require decoding for later graph work but avoid a row per slot per tick. Check roster cost. Existing same-day restore limits apply. A complete empty read can establish only absence from its source. Recover the earlier report from history without projecting it as a fresh read.

## Migration Plan

Contract and golden replay first, then server reader and Room 9 → 10, then Bridge writer. Rebuild Kotlin consumers. Leave existing rows untouched. Before deployment back up the closed database and its side files. To roll back use the previous component set with that backup. Do not downgrade a live v10 database. Published builds require reviewed upstream pins.
