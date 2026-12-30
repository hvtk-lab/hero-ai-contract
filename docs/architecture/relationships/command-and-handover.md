# Who governs while the governor is away?

[Jurisdiction](jurisdiction-and-delegation.md) · [Orders](orders-and-accountability.md) · [Design requirements](../../../openspec/specs/jurisdiction-and-command/spec.md)

**Phase 0B.2.7 · Design.** Suppose Guo Jia leads a contingent under Cao Ren. An acting administrator pays ordinary expenses in Luoyang. Xun Yu wants to recall Guo Jia. What can each decide?

## Who can move the troops or spend the grain?

**D144 · Military command.** Track campaign authorization, overall command, deputies, contingent and unit leaders, logistics, attachment, reinforcement, detachment, replacement, recall, disbandment and return as supported. Cao Ren may direct the assigned contingent within his mandate. Check recall, release and civil supervision separately. A military title alone identifies no current force.

**D145 · Rights over forces.** Apply [D99–D101](service-and-resources.md#obligations-and-control) to garrisons, faction armies, private troops, mercenaries, allied or borrowed contingents, assembled armies and surrendered or captured forces. Identify owner, sponsor, recruiter, payer, supplier, commander, unit leader, beneficiary, return terms and individual allegiances where known. A clan might lend its own troops for local defense, paying their wages while the city supplies grain. Directing them grants no automatic right to take them abroad or retain them permanently.

**D146 · Commitments and settlement.** Separate ownership, custody, available quantity and spending rights from requests, protected reserves, approvals, planning commitments, actual transfers, consumption, loss, refunds and responsibility for settlement. Apply this to money, grain, equipment, transport, troops and officer time. Reassess competing claims and release obsolete reservations.

In this [grain example](../../../openspec/specs/jurisdiction-and-command/spec.md#scenario-competing-claims-on-grain), all allocations are distinct. The game has yet to deduct the expedition's grain at the first reading.

| Reading | City stock | Civilian reserve | Garrison allocation | Reserved for expedition | Uncommitted |
|---|---:|---:|---:|---:|---:|
| Before dispatch | 10,000 | 3,000 | 2,000 | 4,000 | 1,000 |
| After confirmed deduction | 6,000 | 3,000 | 2,000 | 0 | 1,000 |

A new request for 3,000 needs reconsideration at either point. The AI reservation protects the plan. Reconcile it with native settlement to count the deduction once.

## Who can resume civil work?

**D147 · Absence and handover.** Distinguish continuing authority, limited availability, an acting appointment, partial delegation, suspension, replacement, vacancy and unauthorized control. Routine payments may be permitted while senior appointments remain reserved. Check the terms for ending a substitute's powers. Review pending orders, approvals, dependent grants, assignments, commitments, records, cancellations, replacements and who received notice. Verify each resumed duty separately.

**Observed on build 27142855.** In [M2–M4](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-6-military-service-and-transitions-findings.md#L55), Dong Zhao commanded the expedition himself. Sampled profiles retained Governor. The first observed task after return was a dash. These readings leave his powers during deployment, any substitute and the eventual resumption of work unknown. [Research](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-4-internal-affairs-findings.md#L196) also changed his task while he retained office. The Guo Jia example above is illustrative.

## When the revocation arrives late

**D148 · Authority history.** Date offices, appointments, jurisdictions, grants, policies, restrictions, commands, acting terms, orders, notices, resource commitments, actions, investigations and judgments independently of each hero's knowledge and plans. Restore them and pending work at the [selected cutoff and continuation](../foundations/identity-and-continuity.md#restoring-an-earlier-campaign). Recheck authority, availability, native eligibility and prior outcomes before dispatch.

```mermaid
flowchart TD
    A[Day 1 · Grant received] --> B[Day 5 · Revocation takes effect]
    A --> C[Day 6 · Guo Jia still believes he has authority]
    B --> D[Notice delayed]
    D --> E[Day 10 · Notice received]
    C --> F[Day 7 · Order issued in good faith]
    F --> G[Day 8 · Transfer independently confirmed]
    G --> H[Day 12 · Investigation]
    E --> H
    H --> I[Day 15 · Cleared of wrongdoing]
```

This illustration assumes a confirmed transfer. If the game rejects the attempt, retain that result. Guo Jia can try an available action on the strength of his belief. Before automated dispatch, check the actual route under [D136](jurisdiction-and-delegation.md#which-superior-for-which-work). His belief alone cannot restore the revoked grant. [Restore day 6](../../../openspec/specs/jurisdiction-and-command/spec.md#scenario-a-delayed-revocation) and the grant has ended, the message is still delayed and Guo Jia believes his power continues. The order and all later consequences lie ahead.
