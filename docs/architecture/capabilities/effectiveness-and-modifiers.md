# Effectiveness and modifiers

[Capabilities](README.md) · [Outcomes and attribution](../activities/outcomes-and-attribution.md) · [Design scenarios](../../../openspec/specs/hero-capabilities/spec.md#requirement-provenance-and-access)

**Phase 0B.3.2 · Design.** Xun Yu can be a Regular, hold the title Secretary General, bear the King's Advisor epithet and have access to Agriculture Focus III. If he leaves, what does Cao Cao lose?

```mermaid
flowchart LR
    G["Verified grant via epithet"] --> S["One provider"]
    D["Independent acquisition"] --> O["Other provider"]
    S --> A["Check present access"]
    O --> A
    A -->|Authorized use confirmed| E["Active effect"]
    P["Applicable passive source"] --> E
    E --> B["Who benefits here and now?"]
    L["Provider leaves"] --> A
    L -->|Recheck existing effect| B
```

## How does a benefit reach someone?

**D185 · Definition and variant.** Identify each strategy, epithet and effect within its version and source. Keep display names, translations and observed levels distinct from identity. Talent Selection and Talent Selection+ may serve similar ends at different costs. A translated label alone cannot establish mod origin.

**D186 · Grant.** Preserve the path from a direct acquisition, qualifying epithet, title, equipment or other source to the particular entitlement it confers. A description can reference a strategy without granting it. A confirmed strategy can have an unknown source.

**D187 · Access.** Separate the holder, the party with access, the person authorized to choose, the executor, the payer and the beneficiary. Test current service, status, jurisdiction and eligibility for the proposed use. A strategy available to a faction need not be at its provider's personal disposal. See [authority](../relationships/jurisdiction-and-delegation.md).

**D188 · Activation.** Track available, proposed, selected, triggered and active states where applicable. A passive effect may apply without an order. An instant activation can start work whose outcome arrives later. A selection alone establishes neither.

**D189 · Cost and reuse.** Distinguish quoted start and upkeep costs, reserved resources, actual debits, refunds and cooldowns. Identify whose resources or use limits apply. Check readiness again after interruption. A delayed recruitment result does not by itself authorize retry.

**D190 · Reach.** Record the target, affected property, conditions, geographic or organizational scope and effective period of each benefit. Separate a personal advantage from a city, unit or faction effect. A city benefit can outlast a visitor. A salary reduction need not affect separate title income.

**D191 · Overlap and expiry.** Retain each supporting path through suspension, replacement, departure or expiry. Reassess remaining access, active effects and any resulting score independently. Check whether effects stack, replace, suppress or coexist only where evidence supports that rule. Losing the last grant can close future use while a timed effect runs on.

## Read the native answer at the right stage

**D192 · Measurement context.** Record the task and variant, actor, target, date, location, relevant conditions, units and source when known. Compare like ratings. Label a forecast for changed conditions as an estimate. Preserve incompatible evidence without ranking it numerically.

| Evidence | What can it answer? |
|---|---|
| Attribute or proficiency | What strengths could be relevant? |
| Displayed duty rating | How does this officer rate for the task here? |
| Assignment preview | What does the game predict for this particular action? |
| Active effect | Which benefit applies, to whom and for how long? |
| Resolved result | What happened and what did it cost? |

**D193 · Count once.** Prefer a relevant native rating over an invented reconstruction. Explain included modifiers without adding them again. If inclusion is unknown, expose the uncertainty. Only combine an independently supported adjustment when its exclusion, units and application rule are established.

**D194 · Unavailable ratings.** A dash in the observed Research cell supplies no score. Preserve proficiency, selected technology, eligibility and any measured contribution independently. Distinguish a literal zero, an unreadable value and a task that does not apply.

**D195 · Contests.** Keep combat, duel and debate measures separate. Distinguish aggregate prowess from attack, defense, speed, cards, maximum and remaining action points, recovery and actual outcome. Equal readings do not prove a shared pool. A favorable comparison alone awards no victory.

**D196 · Fresh evidence.** Reuse compatible definitions. Observe changing grants, equipment and effects on change and refresh costly task readings when needed. Recheck affected evidence after travel, reassignment, expiration or restore. Preserve prior readings for history. Keep build-specific mappings and formula tracing in Bridge.

## What the Guandu readings support

The [report for build 27142855, sections 5 and 11](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-2-hero-capabilities-findings.md) lists six other candidate holders of Agriculture Focus III in Cao Cao's faction. That is reason to check the active strategy after a move. It identifies no particular replacement.

Xun Yu showed Agriculture **170** while moving and **198** in Luoyang on Economy duty. Two agriculture effects were visible in the later context. Time, place and duty also differed. The difference of 28 cannot isolate one modifier, establish lasting improvement or measure grain produced. The earlier reference is not a matched start-of-run reading. See the [comparison scenario](../../../openspec/specs/hero-capabilities/spec.md#scenario-agriculture-in-two-places).
