## Context

[Issue #66](https://github.com/hvtk-lab/hero-ai-contract/issues/66) builds on `#65` (`hero-ai-contract` v3.0.0, Server PR #62, Bridge PR #109) and implements the `#66` slice of [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md). Path resolution lives purely in Server read-side logic over `family_evidence_edges` and `family_evidence_coverage`.

## Goals / Non-Goals

- **Goals:** Recompute `supportedPaths` and `quarantinedClaims` from non-reverted evidence active at a requested cutoff day; preserve `observedDay` separately from `effectiveDay` (`null` when unknown); derive structural `PARENT`, `CHILD`, `SIBLING` (full/half/unresolved), `GRANDPARENT`, `GRANDCHILD`, `PARENT_SIBLING` (aunt/uncle), `SIBLING_CHILD` (niece/nephew), and `FIRST_COUSIN` paths in both directions (including through deceased intermediaries and preserving each distinct lineage path, source, direction, and observation date); quarantine conflicting or impossible ancestry without input-order bias; keep unrelated clean paths intact.
- **Non-Goals:** No Room 10 migration or schema change; no wire DTO or golden fixture change; no Bridge capture change; no changes to legacy `special_relations`, adoption, marriage, oaths, clan recognition, proposal rules (`#67`/`#68`), or viewer-facing UI lookup (`#69`).

## Decisions

1. **Cutoff recomputation:** `FamilyEvidenceDao.findEdgesAt(campaignKey, day)` queries `is_reverted = 0 AND observed_day <= :day AND (ended_day IS NULL OR ended_day > :day)`. Room wraps both reads in one transaction in `snapshotAt`. Graph computation runs after the snapshot returns. Coverage uses the existing `findLatestCoverageAt(campaignKey, day)`. Querying an earlier day before or after a later correction or withdrawal reproduces that day's exact conflict or clean state.
2. **Keep unknown dates unknown:** `FamilyEvidenceStep` stores `observedDay: Int` and `effectiveDay: Int? = null`. Observation dates are never substituted for parentage start/end dates.
3. **Directional normalization and unspecified roles:** `FATHER`/`MOTHER` establish `child -> parent` with known `ParentalRole`; reverse `CHILD` edges establish `child -> parent` with `ParentalRole.UNSPECIFIED` when no directed `FATHER`/`MOTHER` edge exists for that pair. Explicit `BROTHER`/`SISTER`/`SIBLING` edges remain usable in both directions without inventing sex for the reverse endpoint. `UNKNOWN` role codes never establish descent or sibling paths.
4. **Order-independent quarantine preserving clean unrelated lines:**
   - Sort and deduplicate evidence canonically (never letting database `id` or arrival order pick a winner).
   - Quarantine `SELF_PARENTAGE` (`owner == target` for `FATHER`/`MOTHER`/`CHILD`) and `SELF_SIBLING` (`owner == target` for `BROTHER`/`SISTER`/`SIBLING`) first.
   - Quarantine `DUAL_PARENTAL_ROLE` (same hero listed as both `FATHER` and `MOTHER` for a child), `CONFLICTING_FATHER` (`> 1` distinct fathers for a child), and `CONFLICTING_MOTHER` (`> 1` distinct mothers for a child), including reverse `CHILD` claims for those conflicted `(child, parent)` pairs.
   - Check `TOO_MANY_PARENTS` (`> 2` distinct total parents including reverse `CHILD` edges) on the remaining unquarantined parents per child so a clean single maternal line survives when the paternal slot has two competing fathers.
   - Detect `ANCESTRY_CYCLE` via strongly connected components (Tarjan's algorithm) on the remaining parent-child graph so every edge participating in a cycle is quarantined symmetrically while acyclic branches survive.
   - After parent quarantine, exclude explicit sibling claims when both clean parent sets have two members and no overlap. Keep the claims reviewable as `DISJOINT_SIBLING_PARENTS`.
5. **Derived path deduplication:** Group supporting evidence steps (`source`, `slot`, `role`, `direction`, `observedDay`, `effectiveDay`) on each genealogical hop so every distinct lineage route (for example, Sun Jian and Lady Wu for first cousins) produces its own `FamilyKinshipPath` without exponential duplication across `SCENARIO` and `LIVE` sources.
   - Keep observations used to classify full or half siblings in `classificationEvidence` when the route does not already cite them. Preserve their stored direction and observation date. Gendered UI labels (such as aunt/uncle or grandmother/grandson) remain a presentation concern for `#69` using hero metadata rather than sex heuristics on family edges.
6. **Separation from non-descent ties:** `FamilyKinshipResolver` reads only `family_evidence_edges` and `family_evidence_coverage`. Adoption, marriage, oaths, clan recognition, and shared surnames never supply descent paths.
7. **Component-scoped quarantine output:** `resolve(heroA, heroB, day)` returns quarantined claims in the connected component(s) touching `heroA` or `heroB` (across both supported and quarantined edges) so unrelated families in the same campaign do not clutter a clean query while disputes involving a queried hero (or their clean maternal line) remain visible.

## Risks / Trade-offs

- **Tarjan SCC on cyclic graphs:** Quarantining edges within any SCC of size `> 1` guarantees input order never picks a winner, even in overlapping cycles. Edges strictly entering or leaving a cycle (not part of the cycle itself) remain clean unless conflicted by another rule.
- **No storage change:** Because Room schema stays at v10, no new migration or rollback procedure is required beyond existing `#65` guidance.
