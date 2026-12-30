## Context

[Issue #65](https://github.com/hvtk-lab/hero-ai-contract/issues/65) follows the [Phase 0A.1 controls](https://github.com/hvtk-lab/game-bridge/blob/e39a6f1/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-1-household-and-kinship-findings.md). K15 identifies candidate fields and a mother-only resolver caveat. Recheck the installed build before binding them.

## Goals / Non-Goals

Carry read-only observations through ingestion. Keep pair state, mutable bond handling, lookup, graph inference and release claims unchanged.

## Decisions

- A–B. Send optional scenarioFamily and liveFamily alongside the scalar compatibility map. One merged role would lose disagreements. Read direct fields, never infer a parent from a broad label.
- C–D. Each slot is nullable. Sets retain distinct IDs, including competing parents. Sibling roles describe the target, with SIBLING for unknown specificity. Keep any unmapped numeric role codes separately. Dictionary scores are not role codes.
- E–F. Store strictly directional observations in two normalized Room tables (`family_evidence_edges` indexed on both `owner_id` and `target_id`, plus `family_evidence_coverage` tracking `PRESENT`/`EMPTY`/`UNAVAILABLE` per owner, source and slot), following [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md). Capture day comes from the tick. A missing owner makes no report. An `UNAVAILABLE` read records a coverage transition without ending prior edges; only a subsequent complete read ends an omitted edge (`ended_day`). Repeated identical reads cost no additional rows. Reuse the batch transaction and day cutoff (`markRevertedAfter` reverts rows after the cutoff and reopens edges ended after the cutoff).

## Risks / Trade-offs

Two normalized tables avoid whole-campaign JSON decoding in `#66` and support reverse SQL queries by `target_id` (including deceased parents) while keeping `UNAVAILABLE` distinct from `EMPTY`. Existing same-day restore limits apply. A complete empty read can establish only absence from its source. Derived kinship traversal and conflict quarantine stay deferred to `#66`.

## Migration Plan

Contract and golden replay first, then server reader and Room 9 → 10, then Bridge writer. Rebuild Kotlin consumers. Leave existing rows untouched. Before deployment back up the closed database and its side files. To roll back use the previous component set with that backup. Do not downgrade a live v10 database. Published builds require reviewed upstream pins.
