# Technical Design: Native Social Snapshots

[ADR-0003](../adr/0003-native-relationships.md) · [Observation requirements](../../../openspec/specs/native-social-observations/spec.md) · [Release evidence](../../architecture/feature-map.md)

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

### Special relations

Read both directions independently. A child's row may report
`"specialRelations":{"dad":"FATHER"}` and the father's row may report
`CHILD`. A sibling (`BROTHER` or `SISTER`), a `SWORN_BOND` and a player
progression stage named `BROTHER` have different meanings.

[Normalization](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/Bonds/SpecialRelationsNormalizer.cs) deduplicates each owner’s sources. A spouse present in both romance collections produces one `SPOUSE` role. After spouse absence is verified, the romance dictionary contributes `BELOVED` for confirmed unmarried courtship or `LOVER` otherwise. A confirmed romantic role takes precedence over stale sworn membership. This capture rule does not authorize a save edit.

If an input is unavailable or a conflict remains unresolved (for example
`FATHER` and `BROTHER` for the same partner), log the owner, partner and
relevant inputs. Omit the owner's entire `specialRelations` map for that tick.
Preserve the previous confirmed map and send other complete observations.
Never select a role by iteration order. An empty map clears all roles.

### Vocabulary and unknown codes

Bridge Interop maps native codes to string enums in `social/model`.
`social/observation` models the sources at one instant. A stage determines its
path locally. Do not send an extra path field or derive a stage from gender.
For example, `NONE` can coexist with `ANTAGONISTIC` and `BONDED` alone does
not establish a sworn bond. See [progression](../../research/native-social/relationship-progression.md).

| Observation | Known | Unmapped |
|---|---|---|
| Player stage | `"stage":{"stage":"BROTHER"}` | `"stage":{"unknownCode":99}` |
| Player level | `"level":{"level":"BONDED"}` | `"level":{"unknownCode":8}` |
| Outgoing entry | `"outgoingLevels":{"a":{"level":"UNACQUAINTED"}}` | `"outgoingLevels":{"a":{"unknownCode":8}}` |

Every wrapper requires exactly one non-null value, either its enum or
`unknownCode`. A successful read of an unmapped number keeps the code
in place. A failed read makes the corresponding observation unavailable.
Skip decisions that require the meaning of an unknown code.

## Consumers and compatibility

| Path | Effect and limits |
|---|---|
| [CaptureSocial](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/Bonds/BondInterop.cs) | Collects the three sources independently. Omits the snapshot if all are unavailable. |
| [Special roles](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SpecialRelationReconciler.kt) | Maintains directed role history with guards for missing maps and pending bond commands. |
| [NPC levels](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeOutgoingReconciler.kt) | Tracks changes against a native baseline. Handles increases and drops separately from unchanged simulated progress. |
| [Shadow comparison](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeSocialShadowReconciler.kt) | Reports discrepancies for diagnosis. A report by itself cannot confirm a mutation. |

Retain decoding for payloads without `nativeSocial`. The unreleased flat #29 draft is outside the compatibility baseline. Kotlin constructor changes still require rebuilding consumers. Verify fixture and package pins together. See [campaign storage](0001-campaign-isolation-and-rewind.md) for rewind.

## Verification and limits

- [NativeSocialTest](../../../src/commonTest/kotlin/io/github/hvtklab/heroai/contract/hero/NativeSocialTest.kt) covers null, empty, zero, unknown codes, legacy decoding, owner validation and independent directions. [C# wire tests](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/tests/Hvtk.Bridge.Tests/Wire/WireTests.cs) exercise the mirror. [Normalization tests](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/tests/Hvtk.Bridge.Tests/Interop/SpecialRelationsNormalizerTests.cs) cover role resolution.
- Run `SpecialRelationReconcilerTest`, `NativeOutgoingReconcilerTest` and `BridgeTimelineTest` for persistence, retry and restore behavior.
- Use the [bridge worksheet](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/relationship-verification.md) for live checks. Compare Guo Tu → Zhang He (−3) with a potentially absent reverse entry. Check Stranger with stage 0, level −3 and total −350, and Zhang Xiong as Zhang He's CHILD outside the roster. Record build and actual observations before drawing conclusions.

Measure snapshot size and latency for the roster under test. Distinguish dispatch, native readback and reload. A metric command acknowledgment alone cannot establish the actual delta. Future outcome categories could distinguish partial, already satisfied, deferred and unverified actions.
