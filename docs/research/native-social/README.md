# Research index

For **native observations**, start with the question below. For player-facing guidance and inspiration from other projects, see [design references](../references/README.md). A guide describes an advertised rule. A save or trace can show how it behaved in a particular case.

## Native social research

The original survey covered Steam app 3020510, Unity 2021.3.43f1c1 and metadata v31. Its exact game build was unavailable. Later checks identify their own builds where known.

| Question | Findings |
|---|---|
| Whose attitude or family role does a row describe? | [Relationship model](relationship-model.md) |
| How do history and personality affect progression? | [Relationship progression](relationship-progression.md) |
| What proves that a social bond exists? | [Social bonds](social-bonds.md) |

**Confirmed** describes observations within the cited scope. **Inferred**
marks an interpretation. **Unknown** identifies gaps in the evidence.

## Follow a finding

For example, a sworn pair had no outgoing level entries in the [reload study](relationship-progression.md#player-sworn-progression). The [relationship model](../../architecture/relationship-domain.md) explains why levels and roles can vary independently. The [observation spec](../../../openspec/specs/native-social-observations/spec.md) defines what information survives capture. The [snapshot reference](../../engineering/technical-designs/0002-native-social-snapshots.md) traces how it travels.

Use the [bridge protocol](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/relationship-verification.md) to repeat a measurement. Follow [research in a change](../../../openspec/README.md#research-in-a-change) to record a new question or finding.
