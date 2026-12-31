## 1. hero-ai-contract

- [x] 1.1 Add `ClanId`, `NativeClanSnapshot`, `NativeHouseholdSnapshot`, and optional `DayTickEvent` fields (`scenarioClans`, `liveClans`, `playerHousehold`).
- [x] 1.2 Add `OrganizationObservationTest`, `OrganizationGoldenFixtureTest`, export `fixtures/v1/organization-replay.json` and `api/contract.api`, and verify JVM/Wasm/OpenSpec/seam checks.

## 2. game-bridge

- [x] 2.1 Add `GentryInfo.json` parsing in `GameMetadataReader`, verified `FDJBDOAONLG`/`COFAFGHCFPE` bindings in `NativeOrganizationBindings`, `OrganizationReader`, C# wire models, and `WorldLifecycleCoordinator` wiring.
- [x] 2.2 Document build `27142855` bindings and limits in `docs/native/binding-map.md`, add `OrganizationReaderTests` + `WireTests` parity, and verify `dotnet test` + all game-facing builds.

## 3. hero-ai-server

- [x] 3.1 Add Room `10 → 11` `@AutoMigration` (`organization_evidence_edges`, `organization_evidence_coverage`, exported `11.json`), `OrganizationEvidenceDao`, `OrganizationEvidenceRecorder`, and `OrganizationAffiliationResolver`.
- [x] 3.2 Add `OrganizationEvidenceTest` covering K19, K9, K16–K18, K20, Room `10 → 11` upgrade, replay, reload, rewind, and campaign isolation; run full `gradlew test`.

## 4. Review remediation & verification

- [x] 4.1 Fix F1 (`GameMetadataReader` JSON type/ID validation for `GentryInfo.json` + unit tests), F2 (`OrganizationAffiliationResolver` scoped coverage when hero has no active edge), F3 (`OrganizationEvidenceDao` `@Transaction` `snapshotAt`/`snapshotByHeroAt` + regression guard), F4 (`OrganizationEvidenceRecorder` campaign player principal validation + mismatch test), K19 refusal/repeated-capture checks, and Milestone 2 seam doc alignment.
- [ ] 4.2 F5 — Publish Contract with `#67` API + `organization-replay.json` through release workflow, then pin Server `libs.versions.toml` and Bridge `release/inputs.json` and run published-dependency CI checks.
- [ ] 4.3 Complete read-only Steam capture check with Nero Nguyen (live clans, player household, borrowed retainer, reload, rewind) and link results to [#67](https://github.com/hvtk-lab/hero-ai-contract/issues/67).

## Handoff

- **Branches:** `feat/67-clan-household-service` off `main` in `hero-ai-contract` (`a22a513` + seam/handoff update), `game-bridge` (`42eafe4` + F1 fix), and `hero-ai-server` (`6e943b2` + F2/F3/F4/K19 fixes).
- **Decisions:** `Q1 = A`, `Q2 = A`, `Q3 = A` (backed by build `27142855` ISIL and K20 screenshots).
- **Remaining before close:** F5 (publish Contract release, bump pins in Server and Bridge, run published-input CI) and 4.3 (Steam read-only capture check with Nero Nguyen).
