## 1. hero-ai-contract

- [x] 1.1 Reproduce lost source distinctions, add optional fields and check legacy decoding.
- [x] 1.2 Export and inspect API and fixture changes, update TD-0002 and verify JVM and Wasm consumers.

## 2. hero-ai-server

- [x] 2.1 Verify additive migration (9 → 10: `family_evidence_edges` + `family_evidence_coverage`) and changed owner history through production ingestion.
- [x] 2.2 Replay the golden batch, repeat, reload, rewind and compare campaigns. Check original roles and reverse target lookup.

## 3. game-bridge

- [ ] 3.1 Verify pinned runtime field bindings in-game and record evidence limits in `docs/native/binding-map.md`.
- [x] 3.2 Check isolated reads, compatibility, Kotlin fixture and plugin builds (`254/254` tests + 3 game-facing builds).
- [ ] 3.3 Verify the supported in-game read in both directions with Nero Nguyen, including a maternal control and an oath. Record build, package, costs and limits.

## 4. Review

- [ ] 4.1 Compare destinations and reconcile the missing father case across decisions, specs, code and tests.
- [ ] 4.2 Link reviewed component PRs and verification to [#65](https://github.com/hvtk-lab/hero-ai-contract/issues/65), then validate, sync and archive after review.

## Handoff

- **Branches:** `hero-ai-contract` (`feat/65-directed-family-evidence`, rebased onto `docs/hero-ai-delivery-roadmap`), `hero-ai-server` (`feat/65-directed-family-evidence` off `main`), `game-bridge` (`feat/65-directed-family-evidence` off `main`).
- **Decisions:** Wire follows `scenarioFamily` + `liveFamily` (`NativeFamilySnapshot`); Server uses normalized `family_evidence_edges` (indexed by `owner_id` and `target_id`) + `family_evidence_coverage` (`PRESENT` / `EMPTY` / `UNAVAILABLE`) per `docs/engineering/seams/milestone-2-relationship-graph.md`.
- **Checks passed:** Contract `apiCheck`, `jvmTest`, `compileKotlinWasmJs`, `check-decisions.mjs`, `check-seams.mjs`, `openspec validate --all --strict`; Server `gradlew test` (Room 9 → 10 + `FamilyEvidenceTest`); Bridge `dotnet test` (254/254) + plugin/sidecar/UI builds (0 warnings/errors).
- **Next action:** Run the read-only in-game verification (3.1 & 3.3) with Nero Nguyen on a local Steam save, record build/limits in `game-bridge/docs/native/binding-map.md`, then open/link PRs on `#65`.
