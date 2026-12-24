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

**Scope.** The December 24 follow-up traced player friendship on Steam build
27142855. NPC-only applicability remains unverified. To check a threshold,
compare otherwise identical player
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

| Transition | Basic condition before personality adjustments |
|---|---|
| None → Friend | Total > 300 |
| None → Friend2 | Total > 400 |
| Friend or Friend2 → corresponding GoodFriend | Friendship > 200 and Total > 700 |
| GoodFriend or GoodFriend2 → corresponding BestFriend | Friendship > 400 and Total > 1000 |
| Friend or Friend2 → None | Total < 150 |
| GoodFriend → Friend | Total < 400 |
| GoodFriend2 → Friend2 | Total < 500 |

Rise and fall thresholds differ (hysteresis): two pairs at the same 650
points can legitimately sit at Friend vs GoodFriend depending on history.
**Inferred.** A total alone cannot reconstruct the current stage.

## Personality effects (traced branches only)

| Personality | Traced effect |
|---|---|
| LikeFriends | −50 to friendship-entry threshold |
| CautiousFriends | +100 to friendship-entry threshold |
| Sincere | +50 to the three upward friendship thresholds and +20 Friendship on those promotions before the native cap check |

The entry check tries LikeFriends before CautiousFriends. Sincere applies
independently. The comparison is strict, so the UI marker alone does not
prove that reaching exactly that value causes promotion.

## Player profile limits and applied changes

**Static trace.** The three getters below return 200 by default. The 300
check takes precedence over the 100 check. These are positive ceilings.

| Metric | 300 | 100 |
|---|---|---|
| Respect | Appreciate | Proud |
| Gratitude | Grate | Indifferent |
| Approval | Persistent | Free |

The surveyed profile displays a Friendship ceiling of 700 at level 3,
800 at level 4 and 600 otherwise, plus 100 when a separate flag is set.
The flag's gameplay meaning remains open. Special relationship branches
can use different storage. Do not apply this profile display rule as a
universal write limit.

**Observed.** In a Lu Meng–Lu Su save, Friendship rose from 242 to 380
after a +100 event. The game showed a Friend banner, dialogue and a
one-point reward. It retained Friend at 347 and 257, then returned to
Acquainted at 130 without a visible banner or dialogue. The other three
metrics remained zero. The profile showed limits of 600/300/300/100 and
Social Effects of 118%. A follow-up capture confirmed Sincere, Appreciate,
Grate and Free in the save. The three secondary limits matched the trait
rules for all 557 NPCs in that roster. At 600 Friendship with the other
counters still zero, Lu Su remained Friend. This supports tracking each
counter and the observed stage independently.

**Implication.** Distinguish the displayed Social Effects percentage,
requested change, observed change, cap and transition reward. Negative
changes have a separate native path. Read back the resulting metrics and
stage before deciding whether a command succeeded. A missing banner or a
smaller change alone cannot establish failure.

**Open.** The initial +124 from zero remains unexplained. Check other
bonus flags and individual event effects before attributing all
changes to a single multiplier. No general formula or NPC-only behavior
is established by this pair.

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
