# Native Relationship Progression

**Fact**, unless marked *Inference* / `?`. From the surveyed build; direct
transitions and NPC ↔ NPC applicability are not confirmed for every branch.

## Recorded stages (18)

- `None`
- `Friend → GoodFriend → BestFriend`
- `Friend2 → GoodFriend2 → BestFriend2` (opposite-sex friendship variant)
- `Brother → GoodBrother → BestBrother`
- `GirlFriend → Couple → Soulmate → LoveUntilDeath`
- `Lover`
- `SameBlood → SameBloodBetter → SameBloodBest`

`Brother` and `SameBlood` are separate branches. Do not conflate a sworn
brotherhood with a blood relation: the traces found no evidence that setting
the Brother stage is what makes an NPC ↔ NPC sworn bond display (see
[sworn-brotherhood.md](./sworn-brotherhood.md)).

For the wire, TD-0002 records the observed numeric mapping: stage 0 is
None, codes 1–6 are the two Friend/GoodFriend/BestFriend variants, 7–9 sworn
progression, 10–14 romantic stages, 15–17 blood relatives. Stage 0 can
accompany level −3, and level 5 can accompany several stages. Unknown stage
and level numbers must be preserved, never clamped or reinterpreted.

## Traced thresholds

| Transition | Basic condition |
|---|---|
| None → Friend | Total > 300 |
| None → Friend2 | Total > 400 |
| Friend → GoodFriend | Friendship > 200 and Total > 700 |
| GoodFriend → BestFriend | Friendship > 400 and Total > 1000 |

Rise and fall thresholds differ (hysteresis): two pairs at the same 650
points can legitimately sit at Friend vs GoodFriend depending on history.
Store the stage and process transitions; do not recompute stage from the
total at every tick. When debugging, check whether native rewrites the
stage after a tick.

## Personality effects (traced branches only)

| Personality | Traced effect |
|---|---|
| LikeFriends | −50 to friendship-entry threshold |
| CautiousFriends | +100 to friendship-entry threshold |
| Sincere | +50 to threshold, and +20 Friendship on promotion in some branches |

**Not confirmed:** whether these personalities change metric maxima. A
cautious NPC may need more points to reach BestFriend while sharing the
same maximum Respect as anyone else. Keep the mechanisms separate when
tracing: metric cap, gain modifier, progression threshold, eligibility.

## Historical initialization (player entry only)

When the player enters a scenario, historical levels seed player-facing
metrics directionally:

| Historical level | Player → NPC Friendship | NPC → Player Gratitude |
|---:|---:|---:|
| −1 | −100 | −100 |
| −2 | −200 | −200 |
| −3 | −350 | −350 |
| −4 | −550 | −550 |
| −5 | −750 | −750 |
| −6 | −950 | −950 |

**Fact** for player initialization; the direction chooses the target
metric. Do **not** reuse this table as a general NPC conversion formula.
For historical sworn pairs, follow `HKMNCMHPBLP` to find where runtime
state is written, and check whether that path is usable after init.
