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

## Handoff

Server `refactor/world-context-and-reconciliation` and Contract `docs/81-world-context-and-reconciliation` start at their merged #81 baselines. D6 is `cf411e1`, R5 is `a70044f`, and D10 is `64b21ca`. Protocol v3 and Room v13 define the release boundary. Verify the published package when Maven read access is available, then review the branch and have Nero Nguyen run the Steam release checks.

The Server checkout holds the full suite report under `build/world-release-suite-final/`, the D10 baseline and refactored XML under `build/world-characterization/`, and the latency and SQL evidence under `build/world-benchmarks/`. Its packaged smoke used `build/distributions/hero-ai-server-0.1.0-world-context.zip`.
