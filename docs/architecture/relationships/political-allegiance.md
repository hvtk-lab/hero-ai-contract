# Whom does an officer support?

[Relationships](README.md) · [Changes of service](political-transitions.md) · [Political design requirements](../../../openspec/specs/faction-allegiance/spec.md)

**Phase 0B.2.6 · Design.** Imagine Guan Yu serving Cao Cao. He wants to repay his host's generosity and then return to Liu Bei. He might volunteer for a dangerous mission today and refuse one tomorrow that threatens Liu Bei's family.

## What does a roster tell us?

**D105 · Membership and allegiance.** Formal membership records whom a hero officially serves and which institutional duties apply. Allegiance is a commitment to support someone or something. It can precede recruitment, survive dismissal or be absent during reluctant service. Apply the same distinction to players and NPCs.

**D106 · Concurrent claims.** Expect one ordinary active formal faction at a time. Preserve supported exceptions, disputes and overlapping claims with their sources and dates. Do not silently replace one claim with another. Private commitments, service to a clan and temporary work for an ally can coexist without conferring another membership or authority.

**D107 · Independent standing.** Distinguish confirmed life outside faction service from missing information. A retired officer can still defend a cause, a wandering scholar can seek a worthy patron and an independent clan head can hire guards or prepare to found a faction. Past commitments and dependents can shape those choices.

**D108 · Position and participation.** Track membership, political position, appointment, rank, title, station, current duty, military participation, availability and practical influence independently. A captive governor might retain office. A deposed ruler may retain supporters. Check each [source of authority](faction-and-service.md#0a3-governance-and-authority) before inferring powers.

## Why might support change?

**D109 · Targets.** A hero can support an individual, faction, dynasty or court, political cause, clan or lineage, community, territory or joint undertaking. Xun Yu might back Cao Cao's efforts to restore order while opposing a policy he believes threatens the Han.

**D110 · Terms of support.** Preserve the strength, scope, conditions, limits, stability, origins and history of each commitment where meaningful. One officer would follow a ruler into exile but refuses to harm civilians. Another would replace the ruler to save the faction. A quantitative assessment can help compare options while preserving those reasons. Formulas remain open.

**D111 · Legitimacy and confidence.** Distinguish formal recognition and public claims from each hero's judgment of a ruler's right to govern, competence, trustworthiness, care for subjects, goals and prospects. Someone can recognize an emperor's legitimacy while preferring another leader to manage a crisis.

**D112 · Native Loyalty.** Keep the game's dated measurement, source and known target separate from Honor, Alignment, personal trust, obligations, allegiance, intention and willingness to accept a particular offer. Respect verified native effects once. Leave the target, limits and effects open where unverified. A visible score gives no access to another mind.

**Observed on build 27142855.** [K19](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-1-household-and-kinship-findings.md#L252) shows Zheng Hun in Cao Cao's faction at both readings. Loyalty rose from 95 to 180 across several changes. The cause remains unknown. [G9–G10](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-3-governance-and-authority-findings.md#L69) distinguish the game descriptions of Honor and Alignment.

**D113 · Experience.** Allow gradual change, turning points, recovery and lasting damage. A defeat can deepen solidarity in one officer and destroy another's confidence. Consider protection, pay, treatment of civilians and colleagues, broken promises, recognition and trusted advice as the hero experiences or learns of them. Resentment can coexist with devotion.

## Can a loyal governor refuse?

**D114 · Divided clans.** Branches may cultivate patrons in rival courts to protect estates and dependents across generations. Identify who proposed the strategy, who can speak for the [clan](clans.md) and which members agree. An officer may negotiate, conceal or reject a relative's request across a border.

**D115 · Public and private positions.** Distinguish a declaration, private belief, promise, intention, conduct and each observer's conclusion. Allow sincere praise, criticism, deception, uncertainty and changes of mind. A private undertaking reaches others only through information available to them.

**D116 · Conflicting duties.** Apply [D45](commitments-and-obligations.md) to political choices. Institutions can rank duties and impose sanctions. Heroes weigh orders, obligations, convictions, ambition, family safety and perceived risks differently. No universal priority settles the conflict.

**D117 · Obedience.** A loyal officer can resist a harmful order. A hostile one can comply to avoid suspicion. With discretion, allow clarification, advice, negotiation, delay, partial compliance, concealment, refusal, reassignment requests, resignation or sabotage. Preserve the motive, attempt, costs and result separately. [Check the opportunity to intervene](../../vision/authority-and-delegation.md) before execution.

```mermaid
flowchart TD
    A[Kin request grain across the border] --> C[Governor weighs competing duties]
    B[Ruler orders the grain sent north] --> D{Already dispatched?}
    D -->|Yes| E[Keep dispatch and consider a later protest]
    D -->|No| F{Can the governor intervene?}
    F -->|Yes| C
    F -->|No| G[Observe native outcome]
    C --> H[Comply, negotiate or resist]
    H --> I[Check what actually happened]
```

A delay alone leaves the motive open. See the [grain order scenario](../../../openspec/specs/faction-allegiance/spec.md#scenario-an-order-to-send-grain).
