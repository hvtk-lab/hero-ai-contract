# Relationship direction and identity

## Research question

Can one record describe both directions of a relationship?

## Scope and provenance

Save comparisons and a scenario scan on 2026-12-23 cover different populations. The original save survey lacks an exact build identifier.

## Observations

### Directional observations

**Confirmed in the [surveyed saves](https://github.com/hvtk-lab/hero-ai-contract/pull/28).**
The order of participants changes the result. Select each hero in turn
and compare both the displayed relationship and the presence of an outgoing
entry for the partner.

| Case | Observed in the surveyed saves |
|---|---|
| Guo Tu → Zhang He | Antagonistic (−3) |
| Zhang He → Guo Tu | Absent (no entry) |
| Zhang He → Xun Chen | Good Friend (3) |
| Zhang He → Ju Shou | Friend (2) |
| Zhang He → Zhang Xiong | Child |
| Zhang Xiong → Zhang He | Father |
| Stranger type + level −3 | Can coexist |
| Stage None + total 1 | Acquainted (1) |

Some positive relationships from level 2 gained a reciprocal entry in the
survey. A negative attitude could exist in one direction only. Kinship
labels can differ across the two directions.

### Player and NPC observations

**Confirmed.** The player-facing relationship exposed four counters, a
progression stage and a displayed level. Ordinary NPC relationships exposed
directed levels. See the [survey record](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/native-layout.md).

**Unknown.** The survey did not establish equivalent stages or four counters
for ordinary NPC pairs. A level alone cannot establish those values.

### Scenario kinship check

**Confirmed for one installation.** On 2026-12-23 a scan of 1,294 scenario
heroes found no partner repeated across sibling, parent, child, sworn and
spouse categories for a given owner. To repeat, group nonempty partner IDs
by owner and compare membership across those categories before normalization.
Save changes and custom scenarios were outside this check. See the
[implementation notes on special relations](../../engineering/technical-designs/0002-native-social-snapshots.md#special-relations).

## Interpretation

An absent reverse entry and an observed hostile reverse entry convey different information.

## Limitations and unknowns

The scenario scan cannot rule out overlapping roles after play or in custom scenarios.

## Related architecture and specifications

[Relationship domain](../../architecture/relationship-domain.md) · [Observation guarantees](../../../openspec/specs/native-social-observations/spec.md)

## Sources

- [surveyed saves](https://github.com/hvtk-lab/hero-ai-contract/pull/28)
- [survey record](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/native-layout.md)
