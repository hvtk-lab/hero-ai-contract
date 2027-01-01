## Why

[Issue #67](https://github.com/hvtk-lab/hero-ai-contract/issues/67) needs dated, source-scoped observations of clan membership, clan headship, player household affiliation, and retainer service (including temporary borrowed retainers) without conflating them with faction, office, location, surname, or personal bonds. Today, none of these observations travel on the wire or persist in Server history.

## What Changes

- Add runtime `clan-organization` scenarios covering Zheng Hun (K19), Cao Cao vs. Cao Song (K9), Xu Shu / Xun Yu (K16–K18), and Xiahou Yuan temporary borrowing (K20).
- Add `ClanId`, `NativeClanSnapshot`, `NativeHouseholdSnapshot`, and independently optional `scenarioClans`, `liveClans`, and `playerHousehold` fields on `DayTickEvent`, plus one shared anonymized golden fixture `fixtures/v1/organization-replay.json`.
- Add Bridge `GentryInfo.json` parsing, `OrganizationReader` with per-slot failure isolation over verified `FDJBDOAONLG` / `COFAFGHCFPE` bindings, C# wire DTOs, unit tests, and `binding-map.md` updates.
- Add Server Room `10 → 11` `@AutoMigration` (`organization_evidence_edges` + `organization_evidence_coverage`), `OrganizationEvidenceDao`, `OrganizationEvidenceRecorder`, `OrganizationAffiliationResolver`, and `OrganizationEvidenceTest`.

## Capabilities

### Modified Capabilities

- `clan-organization` gains runtime clan headship, clan membership, player household retainer, and temporary borrowed-retainer observation scenarios.

## Impact

Implements the `#67` slice of [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md) and follows ADR-0007 and locked decisions `Q1 = A`, `Q2 = A`, `Q3 = A`. Leaves legacy `specialRelations`, `#65` family evidence, and `#66` kinship resolution unchanged. Defers proposal eligibility to `#68`, viewer lookup DTOs/UI to `#69`, and intra-day ordered history to a later change.

| Repository | Operation | Path | Reason |
|---|---|---|---|
| hero-ai-contract | Edit | `openspec/specs/clan-organization/spec.md` | Sync runtime organization observation scenarios at archive. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/common/id/ClanId.kt` | Typed ID for native clan/gentry records (`GI...`). |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeClanSnapshot.kt` | Represent per-clan headship and member set independently. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeHouseholdSnapshot.kt` | Represent player household principal, active retainers, and borrowed retainers independently. |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/event/DayTickEvent.kt` | Carry optional `scenarioClans`, `liveClans`, and `playerHousehold` observations. |
| hero-ai-contract | Add | `src/commonTest/kotlin/io/github/hvtklab/heroai/contract/event/OrganizationObservationTest.kt` | Verify legacy decoding, null vs. empty completeness, and concurrent affiliations. |
| hero-ai-contract | Add | `src/jvmTest/kotlin/io/github/hvtklab/heroai/contract/event/OrganizationGoldenFixtureTest.kt` | Export and verify shared anonymized organization replay fixture. |
| hero-ai-contract | Add | `fixtures/v1/organization-replay.json` | Shared golden fixture for Contract, Bridge, and Server. |
| hero-ai-contract | Edit | `api/contract.api` | Record additive public Contract API. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/BridgeEventsWire.cs` | Mirror additive `DayTickEvent` clan/household wire fields. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/NativeSocialWire.cs` | Mirror `NativeClanSnapshot` and `NativeHouseholdSnapshot` wire records. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Capture/GameMetadataReader.cs` | Parse `GentryInfo.json` into `ScenarioClans`. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/Runtime/GameMetadata.cs` | Hold parsed `ScenarioClans`. |
| game-bridge | Add | `src/Hvtk.Bridge.Plugin/Interop/World/NativeOrganizationBindings.cs` | Bind verified `FDJBDOAONLG` and `COFAFGHCFPE` members. |
| game-bridge | Add | `src/Hvtk.Bridge.Plugin/Interop/Bonds/OrganizationReader.cs` | Isolate per-slot failures and partial enumerations for clans and player household. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Capture/SnapshotCapturer.cs` | Attach optional `scenarioClans`, `liveClans`, and `playerHousehold` to `DayTickEvent`. |
| game-bridge | Edit | `docs/native/binding-map.md` | Document build `27142855` clan/household bindings and limits. |
| game-bridge | Add | `tests/Hvtk.Bridge.Tests/Interop/OrganizationReaderTests.cs` | Verify isolated slot failures, headship, and concurrent borrowed retainers. |
| game-bridge | Edit | `tests/Hvtk.Bridge.Tests/Wire/WireTests.cs` | Verify verbatim `organization-replay.json` parity. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/OrganizationEvidenceModel.kt` | Define organization scope, source, slot, role, coverage, and explanation models. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/OrganizationEvidenceEdgeEntity.kt` | Store normalized organization/service edges indexed by scope/org and hero. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/OrganizationEvidenceCoverageEntity.kt` | Store per-slot availability transitions (`PRESENT`, `EMPTY`, `UNAVAILABLE`). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/RelationTypeConverters.kt` | Convert organization evidence enums to stable strings. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/OrganizationEvidenceDao.kt` | Query edges/coverage at cutoff day and revert/reopen on rewind. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/HeroAiDatabase.kt` | Additive Room `10 → 11` `@AutoMigration`. |
| hero-ai-server | Add | `schemas/io.github.hvtklab.heroai.server.infra.database.HeroAiDatabase/11.json` | Export Room v11 schema. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/service/OrganizationEvidenceRecorder.kt` | Diff normalized organization edges and coverage transitions per slot. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/OrganizationAffiliationResolver.kt` | Pure read-side cutoff query returning dated roles and coverage. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt` | Record organization evidence within the batch transaction. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt` | Revert/reopen organization evidence within the rewind transaction. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/HeroAiApplication.kt` | Wire `organizationEvidenceDao()` into ingestion and session services. |
| hero-ai-server | Add | `src/test/kotlin/io/github/hvtklab/heroai/server/service/OrganizationEvidenceTest.kt` | Test K19, K9, K16–K18, K20, Room `10 → 11` upgrade, replay, reload, rewind, and campaign isolation. |
| hero-ai-server | Add | `src/test/resources/organization-replay.json` | Verbatim exported golden fixture for standalone CI. |

> **Superseded clauses (`#81`):** `OrganizationCoverageStatus` is unified into `EvidenceCoverageStatus` and shares the pure Kotlin diff/coverage engine under [`separate-family-and-social-bonds`](../separate-family-and-social-bonds/proposal.md). Organization slot semantics and history remain intact.
