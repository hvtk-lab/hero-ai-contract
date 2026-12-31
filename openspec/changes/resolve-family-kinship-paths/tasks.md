## 1. hero-ai-contract

- [x] 1.1 Create separate OpenSpec change `resolve-family-kinship-paths` linking Milestone 2 0C seam with runtime scenarios for `#66`.

## 2. hero-ai-server

- [x] 2.1 Extend `FamilyEvidenceDao` with cutoff-day query (`observed_day <= :day AND (ended_day IS NULL OR ended_day > :day)`).
- [x] 2.2 Add Server-only `FamilyKinshipModels` and `FamilyKinshipResolver` with `supportedPaths`, `quarantinedClaims`, `effectiveDay` kept separate from `observedDay`, bidirectional parent/child/sibling resolution, on-demand extended kinship, and order-independent conflict/cycle quarantine.
- [x] 2.3 Extend `FamilyEvidenceTest` with Cao Pi/Cao Zhi, Sun Ce's daughter/Sun Deng (plus maternal control), Liu Feng dispute/failed-read/withdrawal/rewind + adoption separation, reverse `CHILD` unspecified role, explicit sibling reports, impossible ancestry & cycles + input-order independence + clean maternal survival, surname/oath separation, Room 9 → 10 upgrade, replay, reload, rewind, and campaign isolation.

## 3. Verification

- [x] 3.1 Run Server test suite, Contract strict OpenSpec validation, and `node scripts/check-seams.mjs`.
- [x] 3.2 Review diffs and leave handoff linked to [#66](https://github.com/hvtk-lab/hero-ai-contract/issues/66).

## Handoff

[Issue #66](https://github.com/hvtk-lab/hero-ai-contract/issues/66) � Both repositories are on `feat/66-kinship-paths-rewind`. [Server PR #63](https://github.com/hvtk-lab/hero-ai-server/pull/63) includes the review fixes at `eda32bf`. Contract changes cover this OpenSpec delta, design and handoff only. Room stays at 10. The wire and Bridge are unchanged.

### Review fixes

- **F1.** Two complete, disjoint clean parent sets quarantine explicit sibling reports in both directions. Descendants cannot use them to establish extended paths. Missing parents alone leave the report usable. See `disjointEstablishedParentsQuarantineSiblingReportsAndDependentPaths`.
- **F2.** Each path includes supporting observations outside its route in `classificationEvidence`. The half-sibling case now cites both mothers. The uncle case cites the separate child who identifies the uncle as father. Earlier cutoffs exclude later reports. See `classificationKeepsOffPathEvidenceAtTheCutoff`.
- **F3.** `FamilyEvidenceDao.snapshotAt` reads edges and coverage in one Room transaction. The resolver runs after the transaction. See `explanationUsesOneSnapshotInsteadOfSeparateDaoReads`.

### Verification

The new F1 and F3 tests failed before the fixes. The full Server suite then passed with `gradlew.bat test` (168 passed, 0 skipped, including 11 in `FamilyEvidenceTest`). Room generated `performInTransactionSuspending` around `snapshotAt`. The regression guard catches separate DAO calls. A live concurrent rewind was not simulated.

Contract passed `openspec validate --all --strict` (16/16), `node scripts/check-seams.mjs` and `node scripts/check-decisions.mjs` (212 decisions). Both repositories passed `git diff --check`.

**Next action.** Nero Nguyen reviews the explanations and the local diffs before merge. See #66 for the companion PRs and verification results. No in-game checks ran during this pass. Read-only capture remains tracked under #65. No open design decisions.
