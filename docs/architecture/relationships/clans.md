# Who belongs to a clan and who can speak for it?

[Relationship map](README.md) · [The disputed heir](kinship-and-lineage.md) · [Clans as political actors](../../vision/faction-and-governance.md#clans-as-political-actors)

**Phases 0B.2.4–0B.2.5 · Design.** In 205 the heir acknowledges his Liu ancestry and intends to keep his Zhang ties. One Liu branch welcomes him. Another disputes his claim. Can either settle the matter for the whole clan?

## Recognition and authority

**D66 · Clan identity.** A clan can persist across generations, households, factions and changes in leadership. Its branches, resources, traditions and collective interests can develop at different rates. Even a dormant or divided clan can retain an identity. Members can serve opposing rulers.

**D67 · Membership.** Record the basis, dates, standing, rights and duties of each affiliation. Birth, adoption, marriage, admission or restoration can matter under local rules. Allow concurrent memberships where permitted. Distinguish claims, branch acceptance, formal and public recognition, and personal identification. Suspension can limit rights. Withdrawal or expulsion can end an episode. Readmission begins another. Check descendants, property and succession separately.

**D68 · Governance.** Trace authority for this subject at this date. A head, council, delegate or informal group may decide by different procedures. Legitimacy, influence, practical control and compliance can diverge. Preserve leadership changes, dissent, who learned the decision and who carried it out. Records can outlast leaders without informing every successor.

```mermaid
flowchart TD
    A[One branch welcomes the heir] --> Q{Mandate for the whole clan?}
    B[Another branch objects] --> Q
    Q -->|Unknown| C[Preserve competing branch positions]
    Q -->|Established| D[Check procedure and actual decision]
    D --> E[Who learned the decision?]
    E --> F[Who complied or resisted?]
```

## What reaches the next generation?

**D75 · Family customs.** Distinguish professed values, actual practice, teaching and each person's response. Elders may reward scholarship while a pupil pursues command. Traditions evolve through upbringing, examples, communication and consequences.

**D76 · Collective reputation.** Preserve who believes what, where, when and why. Scholars may admire a prestigious but impoverished clan that a ruler distrusts. Each hero can revise those expectations through experience. Wealth, power, personal reputation and individual ability need separate evidence.

**D77 · Relations between clans.** Trace agreements, incidents and patterns of cooperation or hostility to the parties involved. Clans can trade, compete for office and maintain marriage ties simultaneously. A private quarrel alone establishes no collective feud.

**D78 · Feuds and reconciliation.** Preserve incidents, accounts, demands, restitution, mediation and breaches. A branch may settle while others continue a feud. In 220 the heir's children can hear different versions or none. Neither guilt nor hatred passes automatically to descendants. See [family obligations](marriage-and-children.md#children-and-care).

## How a family organizes its households

**D85 · One clan model.** Use the same institutional rules for a newly organized family and an established clan, whether led by a player or an NPC. A household describes a domestic group, a residence or an administrative unit as the context requires. A clan can sustain several households. A founder can begin alone. Follow each institution through growth, division, combination or dissolution on its own evidence. See [ADR-0007](../../engineering/adr/0007-clan-organization.md).

**Observed** in [K9](https://github.com/hvtk-lab/game-bridge/blob/e39a6f1f4a77d89624e727a944e4a75e668261d6/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-1-household-and-kinship-findings.md#L116), Cao Cao's personal family and the Cao clan of Pei under Cao Song had distinct rosters. Preserve both identities. Their names alone cannot establish a branch relationship.

**D86 · Admission and standing.** Apply D67 to founding, birth, adoption, marriage, guardianship, upbringing, sustained support or explicit admission. Record which custom or decision established standing, who recognized it and when. A child raised elsewhere might never enter the father's household.

**D87 · Belonging and service.** A dependent can belong without serving. An outside adviser can serve without admission to the clan. One arrangement can establish both. A native retainer roster supports service within its scope. Check recognition, participation rights and descent independently.

**D88 · Concurrent affiliations.** A married daughter can retain duties in her childhood household while managing another. Preserve dates, terms and rights for each permitted affiliation. A primary residence need not decide who provides support. Respect applicable exclusivity, suspension and transfer rules. Preserve conflicting claims without granting unsupported rights.

**D89 · Domestic life.** Distinguish ordinary residence, current presence, material dependency, guardianship, hospitality and protection. A visiting scholar can receive shelter and later support before any admission. Years on campaign need not end belonging.

## How influence reaches another generation

**D90 · Household management.** Apply D68 to heads, councils, spouses, elders, stewards and temporary substitutes. Trace shared or delegated authority for each subject. One spouse might run an estate during the head's absence while an elder oversees education. Check who controls the resources and who complies.

**D91 · Roles and standing.** Give concurrent duties and privileges their own dates. A tutor can advise the head and supervise accounts. Losing the accounts leaves teaching to be checked separately. Seniority, prestige, compensation, trust and authority can diverge.

**D92 · Learning and patronage.** Apply D75–D78 within and across households. One family uses rents from its land to teach the classics to relatives and promising students. A former pupil becomes a governor and recommends the founder's grandson for office. Decades later the governor’s protégés can still introduce candidates to patrons, even after the family loses the estate. Scholarly traditions, access to land, relationships at court and a reputation for service can reinforce one another or decline. Each transfer, introduction, appointment and lesson needs its own history. Internal rivals may favor different candidates. A pupil can reject a patron or pursue command. A recommendation can open a path to the same office across generations. Each appointment still needs a decision by someone with authority.

```mermaid
flowchart LR
    E[Estate income] -->|Steward funds| T[Tutor]
    T -->|Teaches| P[Pupil]
    G[Governor] -->|Introduces pupil| A[Patron]
    A -->|Recommends| C[Candidacy]
    P -->|Chooses to apply| C
    C --> D{Appointing authority}
    D -->|Approves| O[Office]
    D -->|Declines| R[No appointment]
```

A clan may [offer grain for a post](../../vision/faction-and-governance.md#from-ambition-to-policy). Check [who can commit the grain](service-and-resources.md) and [who serves whom](retainer-service.md) before treating any bargain as fulfilled.
