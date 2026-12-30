# Current ability and development potential

[Capabilities](README.md) · [Experience and learning](../hero-development/README.md#learning-from-experience) · [Design scenarios](../../../openspec/specs/hero-capabilities/spec.md#requirement-origin-of-ability)

**Phase 0B.3.1 · Design.** A newly recruited officer trains while recovering from a wound. Politics rises. What could a tutor responsibly claim?

```mermaid
flowchart TD
    P["Practice on day 10"] --> M["Personal experience"]
    P -.->|Possible learning| T["Trained Politics unknown"]
    T -.-> E["Effective Politics 58 then 72"]
    R["Recovery by day 15"] -.->|Possible influence| E
    A["Agriculture level 2 on day 10"] --> C["Compare like readings"]
    B["Agriculture level 3 on day 20"] --> C
    C --> G["Net proficiency gain in the interval"]
```

## Whose ability and when?

**D173 · Campaign individual.** Attach each reading to the [campaign person and continuation](../foundations/identity-and-continuity.md), even for a generated officer. Link a historical definition only on identity evidence. Two campaigns using Xun Yu can develop independently.

**D174 · Starting point.** Keep versioned catalogue values, scenario overrides, known initialization rules and the first observed campaign state distinct. A blank override leaves initialization open. A first reading months later may already include training.

**D175 · Attribute coverage.** Preserve Leadership, Strength, Intelligence, Politics, Charisma and Determination separately. For each, distinguish missing, unreadable, explicit zero and a reader's fallback. An observed Leadership alone gives no estimate of Politics. Retain unfamiliar dimensions without guessing their meaning from position.

**D176 · Comparable observations.** Preserve source, meaning, units, precision, effective period if known and observation time. Compare like measures of the same subject. If a scale changes, retain both versions until their correspondence is supported. A stale value can explain a past choice.

## What can improve?

**D177 · Trained ability.** Keep lasting trained values and identified gains or losses apart from starting and effective values. A direct gain can be known without a total. A net change between two trained readings establishes neither the path nor its cause.

**D178 · Talent.** Track aptitude per attribute as dated evidence about possible growth. It can inform an expectation given practice and time. Establish rates, ceilings, changes and inheritance independently. A parent's talent or a clan's record of scholarship supplies no child's value.

**D179 · Progress.** Separate earned experience, accumulated points, visible progress, level and any known threshold. A bar can suggest progress without yielding exact points. A shorter bar after promotion need not mean lost experience. Preserve a known cap separately from lack of recent gains.

**D180 · Discipline.** Identify each proficiency and its progress independently of the underlying attributes, strategy names, access to a task and the displayed duty rating. Require evidence for a particular unlock or transfer of learning. Skill at Agriculture alone cannot establish skill at Commerce.

**D181 · Specialization.** Distinguish weapon experience by weapon class, learned techniques, available choices, selected mastery and progression in each spirit or soul discipline. Preserve points and realm separately. Switching the selected debate technique leaves combat progression unresolved.

## What can the officer use today?

**D182 · Effective ability.** Use a dated effective reading for its observed context. Record applicable age, condition, injury, equipment and restrictions separately when known. Owning an item, equipping it and receiving its benefit are distinct. Avoid solving backward for trained ability from a rounded result.

**D183 · Practice and credit.** Experience of work can change a hero's expectations even after failure. Count a confirmed native gain once. Require evidence linking it to a duty before crediting that duty or a tutor. A supervisor can still believe the training succeeded. See [outcomes and attribution](../activities/outcomes-and-attribution.md).

**D184 · Restoring evidence.** Reconstruct the selected history at the cutoff with earlier observations, any supported intervals and the viewer's knowledge. Exclude later comparisons and dependent plans. Recheck changing fields against restored native state when needed. A successful session rewind alone verifies no individual skill or equipment field.

In the illustration above, at day 15 the officer can remember practicing. Effective Politics changed, but the tutor cannot establish a trained increase. At day 20 comparable Agriculture readings show a net gain of one level in that discipline. Returning to day 15 removes that comparison even if the player remembers seeing it.

## Recognizing a problem

An experienced administrator may connect shrinking reserves with a late harvest. A well-connected novice may hear the warning sooner. Expertise can influence [recognition](../hero-agency/recognition-and-time.md) given available clues. It supplies no missing report. A superior may still judge the administrator by an earlier failure.

**Recorded example.** In [Guandu, build 27142855](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-2-hero-capabilities-findings.md), Xun Yu's Politics 99 and talent 17 answer different questions. The profile, Agriculture proficiency, named strategy and duty rating do not measure experience from today's work. The audit also identifies incomplete capture for generated heroes. The day 10–20 example is illustrative.
