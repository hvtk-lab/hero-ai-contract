# TD-0002 — Native social snapshots

- Decision [ADR-0003](../adr/0003-native-relationships.md)
- Status **Wire format and bridge capture implemented locally. Server reconciliation and live verification pending.**

## Summary

Extend v1 hero rows with optional nativeSocial and day ticks with optional
partnerNames. Only send these fields when the corresponding reads succeed.

## Current state

Legacy nativeRelations mixes historical metadata and selected runtime links.
The server seeds unordered pairs and the journal hides strangers. These paths
cannot reconstruct missing direction or a role such as child versus father.

## Wire semantics

| Field | Meaning |
|---|---|
| heroId | Owner of all outgoing observations, including on the player row |
| nativeSocial.outgoingLevels | Partner ID to raw signed level, including explicit zero |
| nativeSocial.rolesByPartner | Partner ID to the set of roles held by that partner relative to the owner |
| nativeSocial.playerProgress | Atomic read of stageCode, displayed numeric level and native total for a non-player row |
| playerRelation, nativePlayerMetrics | Existing Officer List relation and metrics. The v1 key favor carries the first contextual counter |
| partnerNames | Day tick dictionary for referenced IDs outside the roster. Roster names take precedence |

Missing or null means unavailable. For each present level or role map, replace
only that owner's corresponding map. An empty map clears it. A missing key in
a complete map means absent. Never send a partial map as complete. Omitted
owners imply no deletion. Never add directory entries to simulation rounds.
Only attach playerProgress alongside successfully captured type and metrics.
Use the native total even when it differs from the sum. Preserve unknown stage
and level numbers. Unknown role codes require a compatible wire update.

For the observed game build, stage 0 is None. Codes 1–6 are the two variants
of Friend, GoodFriend and BestFriend. Codes 7–9 cover sworn progression,
10–14 romantic stages and 15–17 blood relatives. Stage 0 can accompany level
−3. Level 5 can accompany several stages. Thresholds and personality modifiers
belong to gameplay, outside the serializer.

## Migration and rollout

1. Rebuild Kotlin consumers with the new artifact. Optional JSON fields preserve
   old payloads but Kotlin constructor signatures change. Update C# fixture pins.
2. Store observations by campaign, day, owner and partner. Scope player progress
   to the active player. Apply the same transaction, replay and rewind rules as
   the day tick. Retain legacy fallback only for unavailable observations.
3. Enable bridge capture after consumer support. Avoid seeding a shared HOSTILE
   from legacy nativeRelations when directed data is available. Never backfill
   both directions from old pair rows. Keep historicalAffinity separate.
4. Project the selected owner's outgoing relationships in the journal. Keep
   simulated scores and incoming attitudes separately labelled.

## Verification

Kotlin tests cover legacy decoding, missing versus empty versus zero, unknown
codes, self links and one-way levels. The event fixture exercises C# round-trip.
Before enabling capture verify the following in a live campaign.

- Guo Tu has −3 toward Zhang He. The reverse can be absent.
- Stranger, stage 0, level −3 and total −350 coexist on one player-facing row.
- Zhang He's partner Zhang Xiong has role CHILD even outside the roster.
- Reloading an earlier save removes future observations without losing memories
  belonging to the restored timeline.

## Open technical questions

Measure full snapshot size and tick latency before enabling capture. Verify
special relationship branches against the running build before implementing
any simulation equivalents.
