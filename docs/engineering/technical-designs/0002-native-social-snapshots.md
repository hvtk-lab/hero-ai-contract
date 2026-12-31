# Technical Design: Native Social Snapshots

[ADR-0003](../adr/0003-native-relationships.md) · [Observation requirements](../../../openspec/specs/native-social-observations/spec.md) · [Release evidence](../../../openspec/feature-map.md)

Bridge 1.4.1 captures these sources for contract 2.2.0. Server 1.3.0 consumes them through several paths. Capture alone does not verify a native write.

## Source mapping

Each hero ID owns outgoing observations. The session supplies the player ID.
Keep `historicalAffinity` separate from current observations. A legacy pair row cannot reconstruct both directions.

| Native source | Wire field | Consumer and verification |
|---|---|---|
| Directory outside the roster | DayTickEvent.referencedHeroNames | Resolve by ID for display only. Roster names win. Names need not be unique. |
| Officer List for the NPC relative to the player | nativeSocial.playerRelationship | Read type, stage, displayed level, four metrics and native total together. Omit on the player row or if any read fails. |
| Native directional relationship levels | nativeSocial.outgoingLevels | Compare directed entries. A sworn pair can have no level entry. |
| Scenario family data, sworn, romance and spouse sources | nativeSocial.specialRelations | One normalized role per directed partner. |

The family baseline can miss in-save changes. An unavailable role map cannot disprove kinship. See the [bridge binding map](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/binding-map.md) for source limitations.

Keep storage-specific scores, tier data and conflicting inputs in bridge
diagnostics. See [relationship findings](../../research/native-social/relationship-model.md).

## Wire semantics

[HeroSnapshot](../../../src/commonMain/kotlin/io/github/hvtklab/heroai/contract/hero/HeroSnapshot.kt) makes `nativeSocial` optional. `ContractJson` omits null fields. See the [completeness scenarios](../../../openspec/specs/native-social-observations/spec.md#requirement-source-completeness) before changing replacement behavior.

Use the atomic player observation when available. The compatibility field `nativePlayerMetrics` can contain defaults. It cannot establish a successful read. Preserve the native total even when it differs from the four counters.

## Special relations

[Bridge normalization](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/Bonds/SpecialRelationsNormalizer.cs) resolves overlapping sources before serialization. The [binding map](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/binding-map.md) tracks build-specific precedence and diagnostics. For serialized examples see [fixtures](../../../fixtures/v1/) and the contract tests below.

An empty `specialRelations` map reports no roles from that source for this owner at capture time. The server evaluates persisted rows separately. For example, a pending bond command can protect a pair from replacement while the bridge awaits confirmation. Check command state before interpreting a difference as a bond ending.

## Directed family evidence in development

[Issue #65](https://github.com/hvtk-lab/hero-ai-contract/issues/65) adds two optional fields to `nativeSocial`. The released mapping above still applies to older messages. [The replay](../../../fixtures/v1/family-replay.json) exercises the new fields.

| Field | Evidence |
|---|---|
| `scenarioFamily` | The scenario definition associated with this owner, when available. |
| `liveFamily` | Directly readable fields on the current hero record. |

For either source, `fathers`, `mothers` and `children` hold target ID sets. A sibling map describes each target as `BROTHER`, `SISTER` or `SIBLING` when specificity is unknown. Keep actual unmapped role codes in `unknownRoleCodes`, including zero. Sworn membership, dictionary scores and player stages supply none of these fields.

Read each slot independently. Missing or null leaves it unavailable. An empty collection reports a successful read with no entries. A child can list a father even when that father's row is absent. An owner omitted from the roster makes no observation. Keep legacy roles on their existing path without assigning a new source.

Server schema 10 retains changes per campaign and owner, with separate scenario and live snapshots. The tick dates the observation. On day 101 of the replay the child loses the live father read. The day 100 report remains in history even after day 102 reports an empty slot. Neither gap settles parentage. The session transaction excludes observations after a rewind cutoff.

Upgrade readers before enabling capture. Room adds an empty table without converting old roles. For rollback restore a closed pre-upgrade database backup with the previous components. Rebuild Kotlin consumers and verify the fixture bundle against the selected component versions.

## Consumers and compatibility

| Path | Effect and limits |
|---|---|
| [CaptureSocial](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/Bonds/BondInterop.cs) | Collects the three sources independently. Omits the snapshot if all are unavailable. |
| [Special roles](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SpecialRelationReconciler.kt) | Maintains directed role history with guards for missing maps and pending bond commands. |
| [NPC levels](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeOutgoingReconciler.kt) | Tracks changes against a native baseline. Handles increases and drops separately from unchanged simulated progress. |
| [Shadow comparison](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialShadowReconciler.kt) | Reports discrepancies for diagnosis. A report by itself cannot confirm a mutation. |

When adding enum names, upgrade readers before enabling writers that emit them. Older bridges may still send `unknownCode`. See [stage and level identity](../../../openspec/specs/native-social-observations/spec.md#requirement-stage-and-level-identity).

See [legacy decoding](../../../openspec/specs/native-social-observations/spec.md#scenario-legacy-payload). The unreleased flat #29 draft is outside the compatibility baseline. Kotlin constructor changes still require rebuilding consumers. Verify fixture and package pins together. See [campaign storage](0001-campaign-isolation-and-rewind.md) for rewind.

## Verification and limits

- [NativeSocialTest](../../../src/commonTest/kotlin/io/github/hvtklab/heroai/contract/hero/NativeSocialTest.kt) covers null, empty, zero, unknown codes, legacy decoding, owner validation and independent directions. [C# wire tests](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/tests/Hvtk.Bridge.Tests/Wire/WireTests.cs) exercise the mirror. [Normalization tests](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/tests/Hvtk.Bridge.Tests/Interop/SpecialRelationsNormalizerTests.cs) cover role resolution.
- Run `SpecialRelationReconcilerTest`, `NativeOutgoingReconcilerTest` and `BridgeTimelineTest` for persistence, retry and restore behavior.
- Use the [bridge worksheet](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/relationship-verification.md) for live checks. Record the build, observed directions and reload results there.

Measure snapshot size and latency for the roster under test. A metric command acknowledgment alone cannot establish the actual delta.
