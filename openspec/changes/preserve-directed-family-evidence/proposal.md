## Why

[Issue #65](https://github.com/hvtk-lab/hero-ai-contract/issues/65) needs evidence that a failed family read leaves a known parent intact. The scalar role combines scenario and live inputs and can disappear on an unrelated read failure.

## What Changes

- Keep scenario and verified runtime observations independent of the compatibility map. Retain direction, availability, unknowns and disagreements through retries and restores.
- Check one anonymized example in all three components. Verify build-specific readings separately.

## Capabilities

### Modified Capabilities

- `native-social-observations` gains runtime family capture and ingestion scenarios.

## Impact

D11–D13, D21–D25, D31–D32, D60–D65 and D79–D84 already cover provenance, identity, replay and family authority. This change implements the `#65` slice of [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md). Keep the relationship diagrams, family design, ADRs, legacy normalization and tagged feature map unchanged. Defer path resolution, clan service, eligibility and lookup to #66–#69. No writes to native relationships, D213 planning or publication. The build check must establish which live sources can be read.

| Repository | Operation | Path | Reason |
|---|---|---|---|
| hero-ai-contract | Edit | `openspec/specs/native-social-observations/spec.md` | Sync the runtime delta at archive. |
| hero-ai-contract | Edit | `docs/engineering/technical-designs/0002-native-social-snapshots.md` | Explain source and upgrade boundaries. |
| hero-ai-contract | Edit | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeSocialSnapshot.kt` | Carry two optional sources. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/observation/NativeFamilySnapshot.kt` | Represent independent slots. |
| hero-ai-contract | Add | `src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/model/SiblingRole.kt` | Keep unspecific sibling evidence. |
| hero-ai-contract | Add | `src/commonTest/kotlin/io/github/hvtklab/heroai/contract/hero/NativeFamilyTest.kt` | Check legacy and partial reads. |
| hero-ai-contract | Add | `src/jvmTest/kotlin/io/github/hvtklab/heroai/contract/event/FamilyGoldenFixtureTest.kt` | Generate the replay. |
| hero-ai-contract | Add | `fixtures/v1/family-replay.json` | Share one anonymized batch. |
| hero-ai-contract | Edit | `api/contract.api` | Record public API. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/model/FamilyEvidenceModel.kt` | Name source, slot, coverage status and directed role enums. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/FamilyEvidenceEdgeEntity.kt` | Store normalized directed edges indexed by owner and target. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/FamilyEvidenceCoverageEntity.kt` | Record per-slot availability transitions (`PRESENT`, `EMPTY`, `UNAVAILABLE`). |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/RelationTypeConverters.kt` | Convert family evidence enums to stable strings. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/FamilyEvidenceDao.kt` | Query edges by owner or target, read coverage and revert/reopen on rewind. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/HeroAiDatabase.kt` | Migrate 9 to 10. |
| hero-ai-server | Add | `schemas/io.github.hvtklab.heroai.server.infra.database.HeroAiDatabase/10.json` | Export Room schema. |
| hero-ai-server | Add | `src/main/kotlin/io/github/hvtklab/heroai/server/service/FamilyEvidenceRecorder.kt` | Diff normalized edges and coverage transitions per slot. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt` | Record within the batch transaction. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt` | Restore within the sync transaction. |
| hero-ai-server | Edit | `src/main/kotlin/io/github/hvtklab/heroai/server/HeroAiApplication.kt` | Wire the DAO into both paths. |
| hero-ai-server | Add | `src/test/kotlin/io/github/hvtklab/heroai/server/service/FamilyEvidenceTest.kt` | Exercise upgrade, replay and restore. |
| hero-ai-server | Add | `src/test/resources/family-replay.json` | Use a verbatim exported fixture in standalone CI. |
| game-bridge | Edit | `src/Hvtk.Bridge.Core/Wire/NativeSocialWire.cs` | Mirror additive fields. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Capture/GameMetadataReader.cs` | Keep scenario slots independently. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/Runtime/GameMetadata.cs` | Hold the scenario snapshot. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/World/NativeHeroBindings.cs` | Bind verified family fields. |
| game-bridge | Add | `src/Hvtk.Bridge.Plugin/Interop/Bonds/FamilyReader.cs` | Isolate failures and validate IDs. |
| game-bridge | Edit | `src/Hvtk.Bridge.Plugin/Interop/Bonds/BondInterop.cs` | Forward both sources without changing normalization. |
| game-bridge | Edit | `tests/Hvtk.Bridge.Tests/Hvtk.Bridge.Tests.csproj` | Link pure reader tests. |
| game-bridge | Add | `tests/Hvtk.Bridge.Tests/Interop/FamilyReaderTests.cs` | Check live and scenario controls. |
| game-bridge | Edit | `tests/Hvtk.Bridge.Tests/Wire/WireTests.cs` | Read the exported example. |
| game-bridge | Edit | `docs/native/binding-map.md` | Record build evidence and limits. |

> **Superseded clauses (`#81`):** References to collapsed `specialRelations` compatibility preservation are superseded by [`separate-family-and-social-bonds`](../separate-family-and-social-bonds/proposal.md) (protocol v3 `NativeBondSnapshot` and Room v13 separation). Directed family evidence history and decisions remain intact.
