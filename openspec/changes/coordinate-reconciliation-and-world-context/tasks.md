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
- [ ] The published Contract 3.0.0 suite and package are blocked at dependency resolution. Gradle received no GitHub Packages username. See `build/review-findings-after/published-contract.txt`.
- [ ] Attach evidence to the Server PR and have Nero Nguyen check old and new Steam saves before closing Milestone 2. Retention remains tracked by Server #67.

## Handoff

Server `refactor/world-context-and-reconciliation` and Contract `docs/81-world-context-and-reconciliation` start at their merged #81 baselines. D6 is `cf411e1`, R5 is `a70044f`, and D10 is `64b21ca`. Protocol v3 and Room v13 define the release boundary. Verify the published package when Maven read access is available, then review the branch and have Nero Nguyen run the Steam release checks.

The Server checkout holds the full suite report under `build/world-release-suite-final/`, the D10 baseline and refactored XML under `build/world-characterization/`, and the latency and SQL evidence under `build/world-benchmarks/`. Its packaged smoke used `build/distributions/hero-ai-server-0.1.0-world-context.zip`.
