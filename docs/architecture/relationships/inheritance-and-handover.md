# What passes to a successor?

[Who succeeds?](institutional-succession.md) · [Service and resources](service-and-resources.md) · [Design requirements](../../../openspec/specs/institutional-succession/spec.md)

**Phase 0B.2.8 · Design.** Cao Cao dies with an army on the march. His successor finds a treasury, a treaty and an unpaid bill. Which decisions are still his to make?

## Which work can continue?

**D160 · Continuing powers.** Check the source, term, limits and dependencies of each power. A continuing government can retain its offices and standing policies. Check each incumbent's appointment, personal commissions, temporary delegations and independent commands on their terms. Reserved matters need a currently authorized decision maker. Withhold automated action if the required authority remains uncertain.

**D161 · Unfinished work.** Keep original instructions, current validity, progress and the successor's response separate for each order, mission or project. A successor might continue the campaign, change objectives, recall the army, replace its commander, delay spending or negotiate. Preserve the deployment and grain consumed. If a purchasing commission expires at death, check a fresh mandate and [native eligibility](command-and-handover.md#when-the-revocation-arrives-late) before another automated purchase.

## Who owes what?

**D162 · Diplomatic agreements.** Identify each party, capacity, duration and condition. A treaty may bind continuing factions. A personal truce may depend on two rulers. Review marriage ties and the political alliance independently. Check tribute, coalition objectives and secret terms. Distinguish validity, knowledge, willingness, performance, enforcement and responsibility for repudiation or an unwitting breach.

**D163 · Surviving duties.** Apply [D48](commitments-and-obligations.md) to each duty and claim. A faction can still owe for grain and a clan for wages. An office duty can pass with the office. Review a private loan against the estate and dependent care against relationships, agreements and customs. A private promise stays with its maker absent applicable transfer terms. A successor who volunteers to honor it makes a new undertaking. Record any resulting trust or gratitude with the people involved.

**D164 · Property.** Distinguish entitlement, ownership, possession, management, income, actual transfer and liability. Include personal effects, household assets, clan estates, public stores, private troops, equipment, loans and shared, disputed, entrusted or encumbered property. A daughter can inherit land while the steward continues managing it. A son taking political office gains no automatic claim on that land.

**D165 · People in service.** Identify whether each retainer, officer or contingent serves a person, clan, household, faction, office or military organization. Follow established terms and confirmed native transfers. Record continuation, expiry, renewal or dispute separately from willingness and allegiance. An officer may negotiate protection for dependents, retire or support a rival. Personal devotion has its own history.

[Example from K19](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-1-household-and-kinship-findings.md#L289) on build 27142855 leaves Zheng Hun's original clan standing and leadership unresolved after his profile label disappeared. A roster entry for service cannot settle either question.

## What can the successor learn?

**D166 · Institutional memory.** Documents, accounts, precedents, testimony, customs and working practices can outlast their creators. Track who maintains them, who can gain access and what each person actually learns. Preserve loss, concealment, alterations, destruction, misunderstanding and rediscovery. Officials could keep paying tribute for years before the new ruler reads the terms.

```mermaid
flowchart LR
    A[Treaty binds the faction] --> B[Clerk files a copy]
    A --> C[Envoy remembers negotiations]
    B --> D[Archive sealed at succession]
    C --> E[Envoy recounts one clause]
    D --> F[Successor later reads the text]
    E --> G[Successor forms an initial belief]
    G --> H[Reassess the agreement]
    F --> H
```

The treaty can remain in force throughout. The successor can learn one clause through testimony and misunderstand another even after reading it. See [D172](division-and-restoration.md#what-does-a-rewind-restore) for a private record that changes a political judgment.
