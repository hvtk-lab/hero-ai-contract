## 1. hero-ai-contract

- [x] 1.1 Add `ClanId`, `NativeClanSnapshot`, `NativeHouseholdSnapshot`, and optional `DayTickEvent` fields (`scenarioClans`, `liveClans`, `playerHousehold`).
- [x] 1.2 Add `OrganizationObservationTest`, `OrganizationGoldenFixtureTest`, export `fixtures/v1/organization-replay.json` and `api/contract.api`, and verify JVM/Wasm/OpenSpec/seam checks.

## 2. game-bridge

- [x] 2.1 Add `GentryInfo.json` parsing in `GameMetadataReader`, verified `FDJBDOAONLG`/`COFAFGHCFPE` bindings in `NativeOrganizationBindings`, `OrganizationReader`, C# wire models, and `WorldLifecycleCoordinator` wiring.
- [x] 2.2 Document build `27142855` bindings and limits in `docs/native/binding-map.md`, add `OrganizationReaderTests` + `WireTests` parity, and verify `dotnet test` + all game-facing builds.

## 3. hero-ai-server

- [x] 3.1 Add Room `10 → 11` `@AutoMigration` (`organization_evidence_edges`, `organization_evidence_coverage`, exported `11.json`), `OrganizationEvidenceDao`, `OrganizationEvidenceRecorder`, and `OrganizationAffiliationResolver`.
- [x] 3.2 Add `OrganizationEvidenceTest` covering K19, K9, K16–K18, K20, Room `10 → 11` upgrade, replay, reload, rewind, and campaign isolation; run full `gradlew test`.

## 4. Verification & Handoff

- [ ] 4.1 Complete read-only Steam capture check with Nero Nguyen (live clans, player household, borrowed retainer, reload, rewind) and link results to [#67](https://github.com/hvtk-lab/hero-ai-contract/issues/67).

## Handoff

- **Branches:** `feat/67-clan-household-service` off `main` in `hero-ai-contract`, `hero-ai-server`, and `game-bridge`.
- **Decisions:** `Q1 = A`, `Q2 = A`, `Q3 = A` (backed by build `27142855` ISIL and K20 screenshots).
- **Checks passed:** Contract `apiCheck`, `jvmTest`, `compileKotlinWasmJs`, `openspec validate --all --strict` (17/17), `check-seams.mjs`, `check-decisions.mjs`; Bridge `dotnet test` (259/259) + `Hvtk.Bridge.Core`, `Hvtk.Bridge.Plugin`, `Hvtk.Sidecar.Host`, `Hvtk.Social.UI` builds (0 warnings/errors); Server full `.\gradlew.bat test` (`BUILD SUCCESSFUL`, Room `10 → 11` schema `11.json` exported).
- **Next action:** Review diffs, commit on `feat/67-clan-household-service` in all 3 repos, and run the read-only Steam capture check (4.1) with Nero Nguyen.
