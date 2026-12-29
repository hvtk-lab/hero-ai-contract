# Native Relationship Progression

## Research question

Can the displayed score establish a transition or a universal cap?

## Scope and provenance

Player reloads, NPC samples and traced branches have different scopes. The December 25 survey measured hostility levels. The original build is unidentified.

## Observations

### Directional hostility

**Observed.** The December 25 survey found six hostile levels in NPC observations. In increasing severity they were `AT_ODDS`, `GRUDGE`, `ANTAGONISTIC`, `BITTER_ENEMIES`, `MORTAL_ENEMIES` and `BLOOD_FEUD`. The reverse observation could be positive, absent or unavailable.

**Unknown.** The survey left player transition thresholds, narrative causes and the effects of commands unresolved. See [directional evidence](relationship-model.md) and the [observation requirements](../../../openspec/specs/native-social-observations/spec.md).

### Player sworn progression

The [bridge reload study](https://github.com/hvtk-lab/game-bridge/pull/71) observed one player pair across three stages. Each observation kept type `SWORN_BOND`. The pair had no corresponding directional level entries.

| Stage | Displayed level | Observed total |
|---|---|---:|
| BROTHER | BONDED | 1440 |
| GOOD_BROTHER | KINDRED | 1625 |
| BEST_BROTHER | LIFEBOUND | 2531 |

These totals describe a single player pair. They establish neither transition thresholds nor the progression of NPC pairs.

### Stage survey

**Confirmed within the recorded survey.** The [progression study](https://github.com/hvtk-lab/hero-ai-contract/pull/28)
describes the player-facing branches below. The [native enum survey](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/native-layout.md)
records the build-specific mapping. The arrows group related stages in order.

**Scope.** The December 24 follow-up traced player friendship on Steam build
27142855. NPC-only applicability remains unverified. To check a threshold,
compare otherwise identical player
pairs immediately below, at and above it. Record the starting stage, traits,
counters and resulting stage.

### Recorded stages (18)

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

### Traced thresholds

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

### Personality effects (traced branches only)

| Personality | Traced effect |
|---|---|
| LikeFriends | −50 to friendship-entry threshold |
| CautiousFriends | +100 to friendship-entry threshold |
| Sincere | +50 to the three upward friendship thresholds and +20 Friendship on those promotions before the native cap check |

The entry check tries LikeFriends before CautiousFriends. Sincere applies
independently. The comparison is strict, so the UI marker alone does not
prove that reaching exactly that value causes promotion.

### Player profile limits and applied changes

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
can use different storage. The survey did not establish a universal write limit.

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

**Inferred.** The displayed percentage, requested change, observed change, cap and transition reward can differ. Negative changes have a separate native path. A missing banner or a smaller change alone cannot establish failure.

**Unknown.** The initial +124 from zero remains unexplained. Bonus flags and individual event effects could contribute. This pair does not establish a general formula or NPC-only behavior.

### Quarterly changes and family standing

The [Family guide](../references/README.md#family-holdings-and-personal-funds)
suggests a possible source of changes between the player and a retainer.
**Unknown.** A comparison across a quarter boundary could isolate family standing by holding the pair and other interactions constant, excluding mod writes, and measuring both directions before and after the tick and after reload. NPC-only applicability remains open.

### Historical initialization (player entry only)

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

## Interpretation

A score can accompany several effects. Stage and individual counters provide independent evidence.

## Limitations and unknowns

The Lu Meng and Lu Su sample cannot isolate every bonus or establish NPC-only transition rules.

## Related architecture and specifications

[Relationship domain](../../architecture/relationship-domain.md) · [Observation guarantees](../../../openspec/specs/native-social-observations/spec.md)

## Sources

- [bridge reload study](https://github.com/hvtk-lab/game-bridge/pull/71)
- [progression study](https://github.com/hvtk-lab/hero-ai-contract/pull/28)
- [native enum survey](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/native-layout.md)
