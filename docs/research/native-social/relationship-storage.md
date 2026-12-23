# Native Relationship Storage

**Fact**, unless marked *Inference* / `?`. Symbols are from the surveyed
build (Unity `2021.3.43f1c1`, metadata v31); re-verify on any new build.

## Two different subsystems

| Component | Player ↔ NPC | NPC → NPC (ordinary) |
|---|---|---|
| Metrics | Friendship/Favor, Respect, Gratitude, Approval | Full set of four not confirmed |
| Stage | Has its own enum | Equivalent storage not confirmed |
| Level | Computed from stage and metrics | Directional dictionary (`CDGIJNJECOF`) |
| Family | Separate data | Separate data |

So a method written for player bonding must be checked for hidden player
state: player singleton, implicit main-hero ID, metrics/stage owned by the
player, dialogue and UI context. Nothing here proves such a method mutates
two independent NPCs correctly.

## BondState storage (`BondState`, surveyed build)

| Field | Offset | Role |
|---|---|---|
| `CBNFNNLDMML` | 0x110 | Sworn relationship dictionary |
| `MMLDBKMOPMP` | 0x118 | Spouse/lover dictionary |
| `DNHEHPOACFA` | 0x120 | Spouse list |
| `CDGIJNJECOF` | 0x128 | Directional relationship level dictionary |
| `ILJFHKOMGJA` | 0x50 | Tier score table |
| `BGJEFHOKDCC` | 0x58 | Tier definition index table |
| `KKDFAIDKLIL` | 0x48 | Tier/group table (role `?`) |
| `MMHFNHBINCL` | 0x60 | Tier/group table (role `?`) |
| `GCPLEILGACG` | 0x70 | Tier/group table (role `?`) |
| `GACLFBJHNHH` | 0x100 | Relation-entry list |
| `PAEABACMIMN` | 0x30 | Branch flag (role `?`) |

Panel display (**Fact**, traced): `UI_HeroInfoUI.AAOJHBLJKMA` (rows via
`CJMJNKBEDLK` / `EJEPMGAMGLI` / `KHFGEOOGGBH`) calls BondState getters
`JKIJFFOBHFE` / `IIFJKLAGMNK` / `PPBIOLGPCLK` with kinds {0,1,2,4,7,8}. The
getters resolve the per-hero tier tables into registry `BFJLNLIMPPN`
(11 definitions, thresholds 0/500/1000/2000/4000/6000/8000/11000/14000/
17000/20000) and return a definition index; the panel groups rows by
definition. Kinds 4/8 diagnostic calls threw at sync time; relevance `?`.

Other traced symbols: `BGCOHOCHGPD` resolves relation type,
`DDJGFAPIKFN` resolves relationship level (multiple overloads — identify
which overload each UI calls and the participant order), `EIFHBOLCBLH` is
relationship stage, `CMPHILOMNMC` handles stage transitions, `KKOJJNOMPCC`
computes a total/representative score, `HKMNCMHPBLP` initializes historical
relationships at scenario start.

## Directionality is load-bearing

**Fact** — In the surveyed save, Guo Tu → Zhang He is Antagonistic (−3)
while Zhang He → Guo Tu has no entry. Native auto-supplements the reverse
direction for some positive relations from level 2, but capture must keep
each observed direction separately. Use `sourceId`/`targetId` for attitudes
and `HeroPair` only for genuinely shared data such as compatibility.

Observation states must stay distinct:

| State | Meaning |
|---|---|
| Unavailable | Source could not be read (`null` on the wire) |
| Empty | Source read successfully, collection is empty |
| Absent | No key for the target in a successfully read, complete source |
| Explicit zero | Key present with value 0 |

Never infer a reverse entry, a player stage, exact metrics, or a mutual
bond from a single dictionary level. Never derive the four metrics from
one level.

## Type, stage, level and bond are separate axes

| Concept | Meaning |
|---|---|
| RelationType | Social role/type of the relation |
| RelationshipStage | Current progression stage |
| RelationshipLevel | Level resolved by native |
| RelationshipMetrics | Component scores |
| SocialBond | The mod's own domain concept |

`Stranger` type and Antagonistic (−3) level can be valid simultaneously.
Family roles are directional: Zhang He → Zhang Xiong resolves Child, the
reverse resolves Father. Do not force one label onto both directions when
native shows different roles per direction.

On 2026-12-23 a scan of the installed scenario metadata found no repeated
partner ID across `family`, `father`, `mother`, `children`, `brother` and
`couple` for any of 1,294 owners. To repeat, split each field on semicolons,
take the trimmed ID before the first slash and compare nonempty IDs per owner.
This observation covers one installation. Runtime saves and custom scenarios
can differ. See [TD-0002](../../engineering/technical-designs/0002-native-social-snapshots.md#special-relations)
for the conflict policy.
