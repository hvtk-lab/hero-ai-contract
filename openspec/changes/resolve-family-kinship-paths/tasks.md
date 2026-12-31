## 1. hero-ai-contract

- [x] 1.1 Create separate OpenSpec change `resolve-family-kinship-paths` linking Milestone 2 0C seam with runtime scenarios for `#66`.

## 2. hero-ai-server

- [x] 2.1 Extend `FamilyEvidenceDao` with cutoff-day query (`observed_day <= :day AND (ended_day IS NULL OR ended_day > :day)`).
- [x] 2.2 Add Server-only `FamilyKinshipModels` and `FamilyKinshipResolver` with `supportedPaths`, `quarantinedClaims`, `effectiveDay` kept separate from `observedDay`, bidirectional parent/child/sibling resolution, on-demand extended kinship, and order-independent conflict/cycle quarantine.
- [x] 2.3 Extend `FamilyEvidenceTest` with Cao Pi/Cao Zhi, Sun Ce's daughter/Sun Deng (plus maternal control), Liu Feng dispute/failed-read/withdrawal/rewind + adoption separation, reverse `CHILD` unspecified role, explicit sibling reports, impossible ancestry & cycles + input-order independence + clean maternal survival, surname/oath separation, Room 9 → 10 upgrade, replay, reload, rewind, and campaign isolation.

## 3. Verification

- [x] 3.1 Run Server test suite, Contract strict OpenSpec validation, and `node scripts/check-seams.mjs`.
- [ ] 3.2 Review diffs and leave handoff linked to [#66](https://github.com/hvtk-lab/hero-ai-contract/issues/66).

## Handoff

- **Branches:** `hero-ai-contract` (`feat/66-kinship-paths-rewind` off `main` `6fb45c4`), `hero-ai-server` (`feat/66-kinship-paths-rewind` off `main` `2ebb337`).
- **Scope:** Contract OpenSpec only + Server read-side DAO query, resolver, and tests. No Room schema change, wire change, or Bridge change (read-only Steam capture check remains under `#65`).
- **Checks passed:** Contract `openspec validate --all --strict` (16/16), `node scripts/check-seams.mjs`, `node scripts/check-decisions.mjs`; Server full suite (`163/165` on first pass before `batchSequence` fix in two new tests, then `FamilyEvidenceTest` `8/8` passing).
- **Next action:** Review the uncommitted diffs, commit on both feature branches with trailers, and link PRs/results to `#66`.
