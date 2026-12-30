# Who can decide for a city?

[Relationships](README.md) · [Orders](orders-and-accountability.md) · [Design requirements](../../../openspec/specs/jurisdiction-and-command/spec.md)

**Phase 0B.2.7 · Design.** Suppose Cao Cao puts Xun Yu in charge of a district, permits transfers of grain and reserves appointments. Xun Yu can supply Luoyang and recommend its next governor. Who can actually appoint that person?

## An office and its reach

**D125 · Authority for an action.** Begin with ordinary powers of office. For this date, identify the actor and capacity, principal, action, target, territory, resources, grants, conditions and restrictions. Here Cao Cao reserves the appointment. Leave unsupported permissions open and [check again before dispatch](../activities/participation-and-lifecycle.md#check-authority-at-the-time-of-the-decision).

**D126 · Standing and powers.** Rank may affect eligibility and a title may carry benefits or specific powers. An office carries responsibilities. An appointment gives someone a term in it. Distinguish jurisdiction, decision rights, influence, ability to do the work and operational command. A decorated visitor's seniority alone gives him no local subordinates.

**D127 · Continuing offices.** An institution may create, reorganize or abolish a post. Track its jurisdiction, records, resources, petitions and unfinished work across vacancies, acting arrangements and successive appointments. Removing Guo Jia ends his tenure. Establish separately whether the governorship continues.

**D128 · Territory.** Date geographic containment, political ownership, administrative assignment, jurisdiction, economic responsibility, occupation and practical control separately. A city may pass to direct rule without its officers moving. A captured county may still await a new administration. Containment alone grants no specific permission.

**D129 · Concurrent roles.** Cao Cao can act as ruler, clan head or expedition commander where compatible. Preserve the dates, responsibilities and resources of each capacity. Check restrictions and record any actual refusal, replacement or suspension. Control of the treasury alone gives no right to spend clan funds.

**D130 · Practical power.** A governor may authorize collection while a clan controls the road, a retired scholar persuades the collectors and a distant officer still recognizes the previous governor. Separate formal power, practical control, influence and perceived authority.

**Evidence.** [G2 and the governance handoff](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-3-governance-and-authority-findings.md#L35) on build 27142855 describe how a district label can be hidden. A dash alone establishes neither a vacancy nor loss of jurisdiction.

## Which superior for which work?

**D131 · Reporting lines.** Preserve ordinary supervision alongside temporary and responsibility-specific relationships. In this illustration Guo Jia answers to Xun Yu for administration, Cao Ren for expedition movements and Cao Cao for a separate commission. Each can direct only the matters covered by their authority.

```mermaid
flowchart TD
    A[Cao Cao] -->|Delegates district spending| B[Xun Yu]
    B -->|Permitted repair budget| C[Guo Jia]
    A -->|Separate diplomatic commission| C
    A -->|Commissions expedition| D[Cao Ren]
    D -->|Directs assigned contingent| C
    C --> E[Check the proposed action against its mandate]
```

**D132 · Sources.** Office powers, standing policy, direct orders, delegations, special commissions, collective decisions, agreements and emergency provisions may overlap. Keep each basis, its conditions and any unsupported claims identifiable.

**D133 · Delegated discretion.** Preserve grantor, recipient, objective, permitted work, territory, staff, resources, spending limits, reserved matters, reporting duties, term and conditions for suspension or revocation. A grant may cover one purchase, a campaign, a year, an appointment or an indefinite period until revoked.

**D134 · Further delegation.** Trace each grant to its source. If permitted, Xun Yu can allocate 10,000 of a 30,000 district budget to Guo Jia for repairs. He cannot confer powers he lacks. Record attempted overreach and its consequences. Reassess dependent grants when the budget changes. Cao Cao's independent diplomatic commission keeps its own terms.

**D135 · Standing policies.** Distinguish strategic preferences from binding limits. A spring farming priority and a required minimum garrison may have different reach, duration, exceptions and enforcement. Keep the rule separate from what an officer understood, challenged or violated.

**D136 · Automation.** Ask who may decide in the campaign, who handles the choice under the player's settings and which native route can execute it. Enabling Hero AI administration leaves reserved appointments with the ruler. Disabling it leaves Xun Yu's appointment intact. Preserve manual controls and [one dispatcher per decision](../foundations/authority-and-reconciliation.md#one-release-several-consequences), account for work in flight and retain native control where takeover is unsafe.

**D137 · Councils.** Track convening, invitations, attendance, access to information, proposals, advice, support, dissent, votes, vetoes, approval and issuance as applicable. A ruler may retain the final say or empower a council under a defined procedure. Private influence and attendance alone confer no vote or mandate.
