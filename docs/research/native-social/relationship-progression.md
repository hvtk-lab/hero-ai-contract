# Native Relationship Progression

## Directional hostility

The six levels in increasing severity are `AT_ODDS`, `GRUDGE`, `ANTAGONISTIC`,
`BITTER_ENEMIES`, `MORTAL_ENEMIES` and `BLOOD_FEUD`. The bridge owns their
native code and localization mappings. A negative observation can have a
positive reverse observation, an absent reverse entry or an unavailable
reverse map. Never synthesize the reverse value.

The December 25 survey found all six in NPC observations. It did not establish
player transition thresholds, narrative causes or the effect of any command.
Older readers need a contract upgrade before writers send the three new names.
Retain legacy unknown codes as received.

## Player sworn progression

The [bridge reload study](https://github.com/hvtk-lab/game-bridge/pull/71) observed one player pair across three stages. Each observation kept type `SWORN_BOND`. The pair had no corresponding directional level entries.

| Stage | Displayed level | Observed total |
|---|---|---:|
| BROTHER | BONDED | 1440 |
| GOOD_BROTHER | KINDRED | 1625 |
| BEST_BROTHER | LIFEBOUND | 2531 |

These totals are samples. Do not infer a transition from the score alone or apply player progression to NPC pairs.

Older bridges can still send `unknownCode`. Preserve that observation as supplied. Deploy consumers that understand the new enum names before enabling writers that send them. The bridge owns translation of native codes.

## Stage survey

**Confirmed within the recorded survey.** The [progression study](https://github.com/hvtk-lab/hero-ai-contract/pull/28)
describes the player-facing branches below. The [native enum survey](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/native-layout.md)
records the build-specific mapping. The arrows group related stages in order.

**Unknown.** Direct transitions and NPC-only applicability were not verified
for every branch. To check a threshold, compare otherwise identical player
pairs immediately below, at and above it. Record the starting stage, traits,
counters and resulting stage.

## Recorded stages (18)

- `None`
- `Friend → GoodFriend → BestFriend`
- `Friend2 → GoodFriend2 → BestFriend2` (opposite-sex friendship variant)
- `Brother → GoodBrother → BestBrother`
- `GirlFriend → Couple → Soulmate → LoveUntilDeath`
- `Lover`
- `SameBlood → SameBloodBetter → SameBloodBest`

`Brother` and `SameBlood` describe separate branches. A player-facing stage
alone cannot establish an [NPC sworn relationship](social-bonds.md).
Stage None can accompany a negative level. Several stages can share level 5.

## Traced thresholds

| Transition | Basic condition |
|---|---|
| None → Friend | Total > 300 |
| None → Friend2 | Total > 400 |
| Friend → GoodFriend | Friendship > 200 and Total > 700 |
| GoodFriend → BestFriend | Friendship > 400 and Total > 1000 |

Rise and fall thresholds differ (hysteresis): two pairs at the same 650
points can legitimately sit at Friend vs GoodFriend depending on history.
**Inferred.** A total alone cannot reconstruct the current stage.

## Personality effects (traced branches only)

| Personality | Traced effect |
|---|---|
| LikeFriends | −50 to friendship-entry threshold |
| CautiousFriends | +100 to friendship-entry threshold |
| Sincere | +50 to threshold, and +20 Friendship on promotion in some branches |

**Unknown.** The effect of these personalities on metric maxima remains unverified. A
cautious NPC may need more points to reach BestFriend while sharing the
same maximum Respect as anyone else. Keep the mechanisms separate when
tracing: metric cap, gain modifier, progression threshold, eligibility.

## Quarterly changes and family standing

The [Family guide](../references/README.md#family-holdings-and-personal-funds)
suggests a possible source of changes between the player and a retainer.
To test it, compare the same pair across a quarter boundary with different
family standings. Record both directions before and after the tick and
after reload. Keep other interactions and mod writes out of the comparison.
Check NPC pairs separately. Until verified, leave the cause of an observed
change open and avoid applying a second adjustment.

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

**Unknown.** No equivalent conversion was established for ordinary NPC pairs.
