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

The installed interop enum confirms the following code order. The earlier
progression trace identifies the second friendship variant as opposite-sex.
Use the observed stage even if the participants' metadata is unavailable.

| Native codes in progression order | Contract path |
|---|---|
| 0 | NONE |
| 1, 3, 5 | FRIENDSHIP |
| 2, 4, 6 | OPPOSITE_SEX_FRIENDSHIP |
| 7, 8, 9 | SWORN_BROTHERHOOD |
| 10, 11, 12, 13 and the separate Lover stage 14 | ROMANCE |
| 15, 16, 17 | BLOOD_RELATION |

These are build-specific values, not wire ordinals. Stage 0 can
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
