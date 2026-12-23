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
| CDGIJNJECOF | nativeSocial.outgoingLevels | Compare directed entries. A sworn pair can have no level entry. |
| Native family roles by partner | nativeSocial.familyRoles | One kinship role per partner, relative to the owner. |
| CBNFNNLDMML keys | nativeSocial.swornBonds | Check each direction independently after a sworn command. |
| MMLDBKMOPMP keys | nativeSocial.romanticBonds | Check romance membership, including spouses. |
| DNHEHPOACFA IDs | nativeSocial.spouses | Check marriage separately from dictionary membership. Preserve discrepancies. |

Bond sets expose membership only. Keep scores and tier diagnostics in the bridge
until the consumer requires their semantics. See [storage research](../../research/native-social/relationship-storage.md).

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

### Family capture

On a child's row, `"familyRoles":{"dad":"FATHER"}` describes the father.
On the father's row the child may appear as `CHILD`. Read each direction
independently. A family `BROTHER` is a sibling. Sworn membership belongs
in `swornBonds` and progression belongs in the stage field.

Deduplicate identical observations. If two distinct roles resolve for one
partner, log the owner, partner and conflicting inputs in the bridge. Omit
the owner's entire `familyRoles` map for this tick, retaining other complete
sources. The consumer keeps the last confirmed family map. An empty map
would clear it, and sending only the remaining partners would silently drop
the conflicting partner. Never choose a winner by input order or mutate the
save during capture.

### Vocabulary and unknown codes

Bridge Interop maps native codes to string enums in `social/model`.
`social/observation` models the sources at one instant. A stage determines its
path locally. Do not send an extra path field or derive a stage from gender.
For example, `NONE` can coexist with `ANTAGONISTIC` and `BONDED` alone does
not establish a sworn bond. See [progression](../../research/native-social/relationship-progression.md).

| Observation | Known | Unmapped |
|---|---|---|
| Player stage | `"stage":"BROTHER"` | `"stage":"UNKNOWN","unknownStageCode":99` |
| Player level | `"level":"BONDED"` | Omit level and supply `"unknownLevelCode":8`. No synthetic tier. |
| Outgoing entry | `"outgoingLevels":{"a":"UNACQUAINTED"}` | `"outgoingLevels":{},"unknownOutgoingLevelCodes":{"a":8}` |

Replace both outgoing maps as a single source. Their keys must be disjoint.
When outgoingLevels is present, an omitted supplement means no unmapped codes.
Omit both when the read fails. A target is absent only if missing from both
maps of a complete read. Preserve unknowns for diagnostics and skip decisions
that require their meaning. A new wire enum name requires consumer support.

## Migration and Rollout

The unreleased array values from #29 are replaced by scalar enum strings.
Refresh bridge fixtures and rebuild development consumers together. Array
payloads are rejected, including singletons. Released v2.1.0 payloads omit
this optional source and remain readable.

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
