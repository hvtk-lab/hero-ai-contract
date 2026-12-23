# Technical Design: Native Social Snapshots

- ADR: [ADR-0003](../adr/0003-native-relationships.md)
- Status: Bridge capture, persistence and live verification pending.

## Source mapping

Each hero ID owns outgoing observations. The session supplies the player ID.
The legacy nativeRelations map mixes history and runtime data and collapses independent sources.
Do not use it to construct the independent sources below.

| Native source | Wire field | Consumer and verification |
|---|---|---|
| Directory outside the roster | DayTickEvent.referencedHeroNames | Resolve by ID for display only. Roster names win. Names need not be unique. |
| Officer List for the NPC relative to the player | nativeSocial.playerRelationship | Read type, stage, displayed level, four metrics and native total together. Omit on the player row or if any read fails. |
| Native directional relationship levels | nativeSocial.outgoingLevels | Compare directed entries. A sworn pair can have no level entry. |
| Family, sworn, romance and spouse sources | nativeSocial.specialRelations | One normalized role per directed partner. |

Keep storage-specific scores, tier data and conflicting inputs in bridge
diagnostics. See [relationship findings](../../research/native-social/relationship-model.md).

## Wire semantics

ContractJson omits null fields. Missing and explicit null both mean unavailable.
Replace only a present source for its owner. An empty collection clears that source.
An absent key in a complete map differs from an entry with value zero. Never send
partial reads as complete or delete data for an omitted owner.

The atomic player observation takes precedence over legacy playerRelation and
nativePlayerMetrics. Continue filling those fields for older consumers from the
same read when available. Defaults in legacy payloads cannot prove a native
read succeeded. Use native total even when it differs from the four counters.
The legacy favor key carries the first contextual counter.

### Special relations

Read both directions independently. A child's row may report
`"specialRelations":{"dad":"FATHER"}` and the father's row may report
`CHILD`. A sibling (`BROTHER` or `SISTER`), a `SWORN_BOND` and a player
progression stage named `BROTHER` have different meanings.

Normalize per owner before serialization. Deduplicate identical observations.
A spouse listed in both native romance sources maps to `SPOUSE` once.
Classify a romance dictionary entry as `LOVER` only after verifying absence
from the spouse list. For stale sworn membership beside a confirmed lover
or spouse, use the romantic role under the existing bridge #55 policy.
Keep outgoing levels independent. Capture never edits a save.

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

## Migration and Rollout

The unreleased #29 format used separate membership collections, flat
stage and level values and a supplemental unknown-code map. Replace these
together before enabling capture. Do not mix development snapshots from
the two formats. Released v2.1.0 payloads omit `nativeSocial` and remain readable.

1. Rebuild Kotlin consumers with the new artifact. Optional JSON fields preserve
   old payloads but Kotlin constructor signatures change. Update C# fixture pins.
2. Store observations by campaign, day, owner and partner. Scope player progress
   to the active player. Apply the same transaction, replay and rewind rules as
   the day tick. Retain legacy fallback only for unavailable observations.
3. Enable bridge capture after consumer support. Avoid seeding a shared HOSTILE
   from legacy `nativeRelations` when directed data is available. Never backfill
   both directions from old pair rows. Keep `historicalAffinity` separate.
4. Project the selected owner's outgoing relationships in the journal. Keep
   simulated scores and incoming attitudes separately labelled.

## Testing and Verification

Kotlin tests cover legacy decoding, missing versus empty versus zero, unknown
codes, self links and one-way levels. Verify the event fixture in C# when
updating the bridge wire types.
Before enabling capture verify the following in a live campaign.

- Guo Tu has −3 toward Zhang He. The reverse can be absent.
- Stranger, stage 0, level −3 and total −350 coexist on one player-facing row.
- Zhang He's partner Zhang Xiong has role CHILD even outside the roster.
- Reloading an earlier save removes future observations without losing memories
  belonging to the restored timeline.

## Open Technical Questions

Measure full snapshot size and tick latency before enabling capture. Verify
special relationship branches against the running build before implementing
any simulation equivalents.

Verification varies by command. Player romance checks the native bond before
reporting success. Metric adjustments do not report the actual delta, and
the server cannot yet confirm NPC sworn bonds from a later native snapshot.
A future contract revision should distinguish applied,
already-satisfied, partially-applied, rejected, deferred, failed and
unverified outcomes, verified by re-reading native storage after execution
(T1) and after tick/reload. Until then, simulated and native states must stay
separately labelled.
