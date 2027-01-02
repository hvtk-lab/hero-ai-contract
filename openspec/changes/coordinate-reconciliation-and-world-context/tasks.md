## 1. Baseline

- [x] Branch from Server `884fe24` and Contract `7f613b1`.
- [x] Run the sibling Contract baseline. All 279 Server tests pass, including both R1a.4 cases.
- [x] Capture the fixed-seed D10 characterization and three paired 128 MiB benchmark runs against merged Server `884fe24` and the refactored branch.
- [x] Sync [Server #68 issue acceptance](https://github.com/hvtk-lab/hero-ai-server/issues/68) with D1–D10 and R5.

## 2. Server

- [x] Rename the processor and entry point in `cf411e1` (D6). The full Server suite passed before later edits.
- [x] Verify rollback, retry, same-epoch replay, proof cutoff and writer order in `ScenarioProofStoreTest` and `BridgeTimelineTest`.
- [x] Load transaction-local snapshots, implement directed scores, and remove the persisted-observation fallback (R5). Verify the six score boundaries and unscored pairs in `SocialLookupProjectionTest` and `RelationshipDaoTest`. The `Review81` regression groups retain off-roster and unclassified-romance checks.
- [x] Extract ordered DayTick reconciliation. `EventToCommandFlowTest` covers withdrawal before a same-batch reply. `KinshipBondReconcilerTest`, `CrushReconciliationTest`, and the monthly and timeline tests cover repair and scheduling boundaries.
- [x] Run `GhostSwornBondTest` against `884fe24` and reproduce the stale `BEST_FRIEND` stance after the bond ended. The same test passes with `64b21ca`, including pending-command protection, receipt reuse, and a single bond-ended journal entry.
- [x] Compare the D10 fixture traces. Episode 1 ends on day 70745 in both runs. The outgoing baseline, unacked command before ACK, empty queue after ACK, receipt and empty pending choices match. The journal retains its single `BOND_ENDED` event, and its Lookup row changes from `BROTHER` at 1100 to `BLOOD_FEUD` at −950. The audit adds committed ACK and outgoing restoration and moves observation detail to DEBUG.
- [x] Verify post-commit audit and DEBUG diagnostics in `CrushReconciliationTest`, `DiagnosticLoggingBehaviorTest`, and `ScenarioProofStoreTest`.

## 3. Verification

- [x] Verify the Server suite against the sibling Contract. 284 tests pass. The two opt-in benchmark tests run separately at 128 MiB.
- [x] Build the Windows ZIP with the bundled runtime against the sibling Contract. Packaged smoke passed readiness, sync, Protocol v3 DayTick, Lookup, duplicate receipt and journal. Closing the host pipe stopped the server cleanly.
- [ ] Run the suite and Windows package against published Contract 3.0.0. Gradle lacked package credentials and GitHub Packages returned HTTP 401 for the available GitHub CLI credential.
- [x] Compare matched latency runs and verify the 600-hero average and 1,200-hero heap gates.
- [x] Record SQL and stage diagnostics alongside the matched timings.
- [x] Validate the OpenSpec change and technical seam with `openspec validate coordinate-reconciliation-and-world-context --strict` and `node scripts/check-seams.mjs`.
- [ ] Attach the verification evidence to a published Server PR.
- [ ] Nero Nguyen verifies old and new saves on Steam before the Milestone 2 release.

## Benchmark

The fixture uses fixed dates, RNG seeds, command IDs, and event order. Three alternating baseline and refactored runs used JDK 21, `-Xmx128m` and WARN logging. Each workload had 20 warm-up and 100 measured iterations. Times are the median of the three run percentiles in milliseconds.

| Heroes | Workload | Baseline p50 | Final p50 | Baseline p95 | Final p95 |
|---:|---|---:|---:|---:|---:|
| 600 | Lookup | 8.364 | 8.068 | 10.394 | 10.557 |
| 600 | Regular tick | 13.260 | 12.673 | 18.246 | 18.708 |
| 600 | Monthly tick | 13.437 | 12.753 | 17.978 | 18.582 |
| 1,200 | Lookup | 12.079 | 12.156 | 14.329 | 14.213 |
| 1,200 | Regular tick | 19.623 | 19.059 | 22.528 | 21.911 |
| 1,200 | Monthly tick | 19.667 | 19.283 | 22.393 | 21.806 |

The initial comparison exceeded the p95 threshold. The final comparison removes two unused Lookup status queries and alternates baseline and refactored runs. The largest remaining p95 increase was 0.604 ms. All measured workloads completed within 128 MiB. The conservative maximum sum of the separate G1 heap-pool peaks was 89.6 MiB at 600 heroes and 88.7 MiB at 1,200 heroes. The separate 600-hero Lookup regression averaged 10.70 ms against its 250 ms ceiling.

Reproduce with `scripts/benchmark-world-context.ps1 -Label after` in Server. The separate `-Diagnostics -Runs 1` mode records statements, graph preparation and memo use without including that overhead in the latency comparison.

Statement counts matched across both roster sizes. Repeated reads count multiple executions of the same statement text within one request.

| Workload | Baseline statements / reads / repeats | Final statements / reads / repeats |
|---|---|---|
| Lookup | 18 / 12 / 1 | 16 / 10 / 0 |
| Regular or monthly tick | 37 / 21 / 3 | 31–33 / 19 / 2 |

The measured fixture prepared one graph per Lookup or tick. Each Lookup resolved nine directed pairs, with nine misses and zero hits on a single projection. Each new request started with an empty memo. The paired query regression checks a hot hit, a fresh context, opposite directions, and parallel requests after a same-day edit. SQL count stayed constant as the roster doubled.

In the diagnostic run, observation recording and world loading dominated the timed reconciliation stages. Their individual p95 durations were 7 ms and 5–6 ms at 600 heroes, and 11–12 ms and 8 ms at 1,200 heroes. The remaining measured reconciliation stages were below the 1 ms logging resolution at p95 for this fixture.

## Pre-merge findings for Server #68

- [x] F1, `e20b883`. End confirmed sworn stages on both directions, even when outgoing is unreadable. Reapply the first readable hostile observation once. `GhostSwornBondTest` covers both missing directions, either direction, pending set protection, duplicate receipts, rollback and retry, database reopen, rewind, same-tier updates and campaign isolation.
- [x] F2, `e6746e7`. An active epoch fences event ingestion. Overview, Journal, Lookup, Mark Crush and Reply read proof at the current campaign, epoch and cutoff. `ScenarioProofStoreTest` checks legacy compatibility, rejected requests without side effects, the curated Cao facts in both directions, explicit clear, rollback, replay and epoch change.
- [x] F4, `9d5e679`. Reuse current lifecycle episodes and real SQLite IDs for ordered simulation changes. Local repair reads from the working state and ACK checks current rows. `ReconciliationSqlTest` verifies one bond SELECT for the initial simulation index and zero bond or relationship SELECTs for the local repair operation, at 1, 10 and 100 pairs. Injected write failures roll back before retry.
- [x] F5, `605957e`. Count actual graph preparations by transaction snapshot. The test deliberately prepares the same snapshot twice, changes proof, and checks scope isolation and retry.
- [x] F3, `15ab30d`. The application and benchmark share the production Overview factory. The Lookup test compares the explicit wiring and a control missing the Crush and bond evidence DAOs for player and NPC. The initial rich-fixture run exposed an unused campaign-wide bond coverage read in Lookup. Removing it preserves the directed edges used for Crush eligibility.
- [x] Run F1 and F2 before and after. The saved run on `9cb4ed4` has three failures across five tests. The sibling Contract suite on `1a1e627` passes 289 tests, including all #81 regressions. Four benchmark cases run separately. Reports are in the Server checkout under `build/review-findings-before/` and `build/review-findings-after/`.

### Pre-merge benchmark latency

Baseline `884fe24` and final `1a1e627` ran in three alternating pairs on JDK 21.0.13.1, with a 128 MiB heap and WARN logging. Each workload ran 20 warm-ups and 100 measured samples. Times are the median of the three run percentiles in milliseconds. Pairs 2–4 use the final Lookup implementation. The exploratory pair 1 used the campaign-wide bond coverage read that was removed after it exposed a rich-fixture Lookup slowdown.

| Fixture | Heroes | Workload | Baseline p50 | Final p50 | Baseline p95 | Final p95 | p95 change |
|---|---:|---|---:|---:|---:|---:|---:|
| family-clan | 600 | lookup | 9.973 | 9.279 | 18.069 | 16.493 | -1.576 ms (-8.7%) |
| family-clan | 600 | regular | 15.312 | 13.801 | 26.121 | 23.652 | -2.469 ms (-9.5%) |
| family-clan | 600 | monthly | 15.335 | 14.120 | 32.842 | 22.832 | -10.010 ms (-30.5%) |
| family-clan | 1200 | lookup | 12.916 | 13.452 | 17.009 | 17.086 | +0.077 ms (+0.5%) |
| family-clan | 1200 | regular | 21.183 | 21.244 | 26.991 | 28.278 | +1.287 ms (+4.8%) |
| family-clan | 1200 | monthly | 21.122 | 21.689 | 27.080 | 26.749 | -0.331 ms (-1.2%) |
| social | 600 | lookup | 8.343 | 8.414 | 11.150 | 10.791 | -0.359 ms (-3.2%) |
| social | 600 | regular | 27.000 | 21.334 | 33.661 | 28.183 | -5.478 ms (-16.3%) |
| social | 600 | monthly | 27.648 | 22.017 | 32.821 | 42.214 | +9.393 ms (+28.6%) **over gate** |
| social | 1200 | lookup | 17.163 | 16.609 | 24.618 | 34.017 | +9.399 ms (+38.2%) **over gate** |
| social | 1200 | regular | 57.549 | 46.117 | 90.378 | 90.843 | +0.465 ms (+0.5%) |
| social | 1200 | monthly | 56.897 | 46.436 | 92.615 | 90.534 | -2.081 ms (-2.2%) |

The 600-hero median run means for Lookup were 11.443 ms for the family and clan fixture and 9.153 ms for the social fixture, within the 250 ms ceiling. Both 1,200-hero fixtures completed without OOM. The highest sum of the final separate heap-pool peaks was 89.9 MiB at 600 and 38.1 MiB at 1,200.

The 600-hero social monthly tick and 1,200-hero social Lookup exceeded the combined p95 gate of 10% and 2 ms. Both had lower median p50. Per-run final p95 ranged from 29.176 to 67.038 ms for the monthly tick and 18.448 to 52.753 ms for Lookup. The raw XML for these formal paired runs is under Server `build/world-benchmarks/review-before-{2,3,4}/` and `review-after-{2,3,4}/`. Keep the full-fixture p95 gate open.

Three additional alternating pairs selected only the two social fixture tests, using the same heap, warm-up, measurements and logging. The 600-hero monthly tick fell from 68.188 to 47.945 ms at median p95, so the full-fixture miss did not reproduce in isolation. The 1,200-hero Lookup rose from 33.051 to 43.365 ms at median p95, while p50 fell from 18.085 to 17.109 ms. That tail regression reproduced. The reduced SQL and single graph preparation do not explain its cause. The isolated XML is under Server `build/world-benchmarks/tail-{before,after}-{1,2,3}/`.

### Pre-merge benchmark diagnostics

The benchmark and production use the same Lookup DAOs and proof provider. The baseline harness uses the equivalent DAOs from `884fe24`. It uses the same fixtures with a driver injection for measurement. Its exact sources and patch are in Server `build/world-benchmarks/review-baseline-harness/`.

| Workload | Baseline statements / reads / repeats | Final statements / reads / repeats |
|---|---|---|
| Lookup, either fixture | 19 / 13 / 1 | 18 / 12 / 0 |
| Family and clan regular or monthly tick | 37 / 21 / 3 | 31–33 / 19 / 2 |
| Social regular tick | 41 / 22 / 4 | 37 / 20 / 2 |
| Social monthly tick | 45 / 23 / 4 | 41 / 21 / 2 |

The statement counts match for both roster sizes. The rich runs at each size had one candidate in each measured month. Their first warm-up month evaluated 21 candidates at 600 heroes and 41 at 1,200 heroes. Both builds produced a pending choice and a queued repair at the benchmark checkpoint. The final debug log records 240 queued repairs across the two social fixtures.

Final graph diagnostics record one preparation per DayTick and Lookup and zero on session sync. Each Lookup recorded nine pair memo misses and zero hits. Observation recording and world loading accounted for most stage time. Their measured-sample p95 ranged from 9 to 13 ms and 8 to 9 ms in the family and clan fixture, and 14 to 33 ms and 8 to 16 ms in the social fixture. Kinship repair stayed within 1 ms at p95. Detailed data is in `build/world-benchmarks/review-before-diagnostics/run-1.xml` and `build/world-benchmarks/review-after-diagnostics/run-1.xml`.

### Pre-merge release checks

- [x] The Windows ZIP built against the sibling Contract and passed readiness, session sync, Protocol v3 DayTick, Lookup, replay, journal and clean host-pipe shutdown. Artifact `build/distributions/hero-ai-server-0.1.0-world-review.zip`. Smoke log `build/review-findings-after/windows-smoke.txt`.
- [x] OpenSpec strict validation, the seam checker and both repositories' diff checks pass.
- [ ] The published Contract 3.0.0 suite and package are blocked at dependency resolution. Gradle failed with `PKIX path building failed` (`certificate_unknown`) when contacting `https://maven.pkg.github.com/hvtk-lab/hero-ai-contract` (host clock `2027-01-02` / JDK truststore).
- [ ] Attach evidence to the Server PR and have Nero Nguyen check old and new Steam saves before closing Milestone 2. Retention remains tracked by Server #67.

## R1 & R2 pre-merge remediation (Server `dc3d7ce`)

- [x] **R1 (`c7ac5e1`)**: Reject legacy `POST /api/v1/session/sync` omitting `sessionEpoch` once an epoch-backed session is active by checking `BridgeSessionDao.requireNoActiveSession` inside the writer transaction before rewind calculation or campaign mutation (shared with `GameEventProcessor`). Reproduced red on `1a1e627` (`ServerRoutesTest.r1_1_legacySyncMissingEpochIsRejectedAndReplayPreservesSwornBond` returned HTTP 200 with `rewoundFromDay=70757` and `session_rewind`); passes after fix with HTTP 409 `session_required` (`currentEpoch=1`), replay HTTP 202 preserving partner B and bond, and sequence 2 processing cleanly. `SessionEpochGuardTest` covers R1.2 (same/earlier/later day, same/different campaign, zero table/proof/journal mutation), R1.3 (legacy allowed before epoch, blocked after upgrade, same-epoch replay preserves proof, epoch 2 rewinds and accepts sequence 1), and R1.4 (rewind rollback + retry, two-writer commit visibility).
- [x] **R1.5 (`903c995`, `dc3d7ce`)**: Apply the same `requireNoActiveSession` guard to `CommandQueueService.poll` and `CommandQueueService.ack` so legacy poll/ACK cannot access or mutate an epoch-backed queue or finish bond repairs (`ServerRoutesTest.r1_5_legacyPollAndAckBlockedWhenEpochActiveAndAllowedBeforeEpoch`), while keeping legacy paths working before any epoch exists.
- [x] **R2 (`902c000`)**: Add `BondEvidenceDao.findEdgesByHeroAt` using two indexed `UNION` branches (`owner_id = :heroId` and `target_id = :heroId`) on existing Room v13 indices for `WorldContextLoader.lookup` and `hasBlockingCrushBond`, make `SnapshotWorldContext` bond-edge indexing lazy, and reuse `SocialLookupProjector`'s clan index instead of re-grouping all organization affiliations per Lookup. `LookupBondEvidenceOptimizationTest` verifies `EXPLAIN QUERY PLAN` index usage, full DTO and `canMarkCrush` parity across directional/unclassified/ended/reverted/future/rewind/multi-campaign cases (R2.2), and constant row count and SQL read count with 500 added unrelated NPC bond edges (R2.3).
- [x] **Full sibling-Contract suite & Windows ZIP smoke**: The run on `dc3d7ce` discovered 300 tests. 296 passed, 4 opt-in benchmarks were skipped, and there were 0 failures and 0 errors. The packaged Windows ZIP `scripts/smoke.py` passes `/ready` (`protocolVersion=3`), DayTick v3 ingest, R1.1 legacy-sync `409 session_required` (`currentEpoch=1`), replay `202` preserving partner B in Lookup, valid sequence 2, and clean stdin-EOF shutdown.

### R2 paired benchmark results (`884fe24` vs `902c000`, JDK 21, `-Xmx128m`, WARN)

Three alternating pairs (20 warm-up + 100 measured samples each), raw XML saved in Server `build/world-benchmarks/r2-paired/`. Every workload passes the p95 gate (`>10%` AND `>2 ms` regression), 600-hero Lookup mean stays well under 250 ms (`9.694 ms` family-clan, `8.357 ms` social), and 1,200-hero runs complete without OOM (heap pool peaks `37.3 MiB` social, `39.1 MiB` family-clan; Lookup SQL `18` statements / `12` reads / `0` repeats).

| Scope | Fixture | Heroes | Workload | Base p50 | Final p50 | Base p95 | Final p95 | p95 delta | Gate |
|---|---|---:|---|---:|---:|---:|---:|---:|---|
| Full suite | family-clan | 600 | lookup | 9.343 | 8.796 | 16.208 | 15.417 | -0.791 ms (-4.9%) | PASS |
| Full suite | family-clan | 600 | regular | 15.067 | 14.028 | 30.213 | 20.011 | -10.202 ms (-33.8%) | PASS |
| Full suite | family-clan | 600 | monthly | 15.223 | 13.997 | 27.350 | 22.049 | -5.301 ms (-19.4%) | PASS |
| Full suite | family-clan | 1200 | lookup | 12.660 | 12.620 | 14.994 | 15.071 | +0.077 ms (+0.5%) | PASS |
| Full suite | family-clan | 1200 | regular | 20.993 | 20.411 | 22.966 | 23.010 | +0.044 ms (+0.2%) | PASS |
| Full suite | family-clan | 1200 | monthly | 20.890 | 20.680 | 23.923 | 23.748 | -0.175 ms (-0.7%) | PASS |
| Full suite | social | 600 | lookup | 8.451 | 8.195 | 10.432 | 9.729 | -0.703 ms (-6.7%) | PASS |
| Full suite | social | 600 | regular | 26.687 | 20.666 | 30.472 | 23.658 | -6.814 ms (-22.4%) | PASS |
| Full suite | social | 600 | monthly | 27.180 | 21.391 | 30.556 | 26.224 | -4.332 ms (-14.2%) | PASS |
| Full suite | social | 1200 | lookup | 16.638 | 15.423 | 19.869 | 18.741 | -1.128 ms (-5.7%) | PASS |
| Full suite | social | 1200 | regular | 54.224 | 41.869 | 71.591 | 65.296 | -6.295 ms (-8.8%) | PASS |
| Full suite | social | 1200 | monthly | 55.546 | 43.249 | 64.446 | 54.611 | -9.835 ms (-15.3%) | PASS |
| Isolated | social | 1200 | lookup | 17.173 | 16.491 | 22.559 | 20.590 | -1.969 ms (-8.7%) | PASS |
| Isolated | social | 600 | monthly | 33.830 | 26.746 | 55.272 | 45.218 | -10.054 ms (-18.2%) | PASS |

## Diagnostics separation D1–D4 (Server `e6fc2fe`)

- [x] **D1–D4 (`e6fc2fe`)**: Extracted per-DayTick `ReconciliationDiagnostics` for `native_outgoing_reconcile`, `bond_claim_conflict` (from typed `BondClaimConflict`), `kinship_repair_planned`/`committed`/`queued` (from typed `PlannedKinshipRepair`), `player_crush_reconcile`, `proposal_withdrawn`, `scenario_proof_rejected`, and `reconciliation_stages` stage timing. Removed all `DiagLog`/SLF4J/`summaryLine`/`conflictLogs`/`auditLines` references from the three reconcilers and removed inline log formatting and timing maps from `ReconciliationOrchestrator`. Verified `stageClock` is never read and the planned-repair formatter is never called when DEBUG is disabled; `GameEventProcessor.process` retains the post-commit audit boundary.
- [x] **Default sibling-Contract suite (`e6fc2fe`)**: XML totals `discovered=306`, `passed=302`, `skipped=4` (opt-in benchmarks), `failures=0`, `errors=0` (keeping the `dc3d7ce` milestone of `300/296/4/0/0`). Added `ReconciliationDiagnosticsTest` (D1.1–D4.5) and updated `SocialBondReconcilerTest` and `Review81R1ToR4RegressionTest` to assert typed `BondClaimConflict` records.
- [x] **Separate benchmarks (`e6fc2fe`, JDK 21, `-Xmx128m`)**:
  - `build/world-benchmarks/diagnostics-cleanup/` (WARN, 3 runs): all 12 workloads beat baseline `884fe24` at p95 (`social 1200 lookup` `19.869 → 18.250 ms` `-8.1%`, `social 600 monthly` `30.556 → 24.715 ms` `-19.1%`, `social 1200 monthly` `64.446 → 51.581 ms` `-20.0%`); max heap pool peaks `36.6 MiB` (`social 1200`), `37.9 MiB` (`family-clan 1200`).
  - `build/world-benchmarks/diagnostics-debug/` (DEBUG + SQL, 1 run): Lookup `18` statements / `12` reads / `0` repeats, `reconciliation_stages=1444`, `kinship_repair_planned=244`, `kinship_repair_queued=240`.
- [x] **Windows ZIP smoke (`e6fc2fe`)**: `distZip -PbundleWindowsRuntime=true` + `python scripts/smoke.py <launcher>` passed `/ready` (`protocolVersion=3`), DayTick v3, R1.1 legacy sync `409 session_required` (`currentEpoch=1`), replay `202` preserving partner `b`, sequence `2`, and clean stdin-EOF shutdown.
- [ ] **Published Contract 3.0.0 (`-PusePublishedContract=true`)**: Blocked locally by TLS/PKIX (`certificate_unknown`, host clock `2027-01-02`); run in CI or with valid truststore/credentials before merge.
- [ ] **Human QA**: Nero Nguyen to compare a repair tick with DEBUG on vs off and check old/new saves on Steam before closing Milestone 2.

## Handoff

Server `dc3d7ce` verification with the sibling Contract recorded 296 passed and 4 skipped out of 300 tests, with 0 failures and 0 errors. The four opt-in benchmarks ran separately. See the R2 results above and `build/world-benchmarks/r2-paired/` for the raw XML.

Server `refactor/world-context-and-reconciliation` (`e6fc2fe`) and Contract `docs/81-world-context-and-reconciliation` start at their merged #81 baselines. D6 is `cf411e1`, R5 is `a70044f`, D10 is `64b21ca`, R1 is `c7ac5e1`, R1.5 is `903c995`/`dc3d7ce`, R2 is `902c000`, and D1–D4 diagnostics separation is `e6fc2fe`. Protocol v3 and Room v13 define the release boundary. Verify `-PusePublishedContract=true` against published Contract `3.0.0` in CI or with valid TLS/package access, attach evidence to the Server PR, and have Nero Nguyen verify old and new Steam saves before closing Milestone 2.

The Server checkout holds the full suite report under `build/world-release-suite-final/`, the D10 baseline and refactored XML under `build/world-characterization/`, and the latency and SQL evidence under `build/world-benchmarks/`. Its packaged smoke used `build/distributions/hero-ai-server-0.1.0-world-context.zip`.
