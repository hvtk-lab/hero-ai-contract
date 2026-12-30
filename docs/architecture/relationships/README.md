# How relationships coexist in a campaign

[Domain map](../domain-overview.md) · [Activities](../activities/README.md) · [Career and relationships](../hero-development/README.md#career-and-relationships)

**Phase 0B.2 · Relationships and institutions.** A hero can be someone's sworn brother, household retainer and regional superior on the same day. If he loses his office, which of those descriptions should disappear?

Check the term of office first. The oath and household service each need their own evidence. Use [relationship resolution](../relationship-domain.md) when native readings, personal accounts and pending actions disagree.

## Personal relationships

The [design requirements](../../../openspec/specs/personal-relationships/spec.md) cover the first three topics. See [ADR-0005](../../engineering/adr/0005-personal-relationships.md) for the rationale and the [feature map](../../../openspec/feature-map.md) for runtime coverage.

| Phase | Decisions | Question |
|---|---|---|
| [0B.2.1 · Personal attitudes](personal-attitudes.md) | D36–D40 | Why seek someone's advice while withholding a secret? |
| [0B.2.2 · Commitments and obligations](commitments-and-obligations.md) | D41–D48 | Did the promised help fail, or was the promise broken? |
| [0B.2.3 · Personal bonds](personal-bonds.md) | D49–D59 | Can close friends be rivals, and what survives a rupture? |

## Kinship, marriage and lineage

The [family design requirements](../../../openspec/specs/family-relationships/spec.md) follow an adopted heir whose ancestry becomes public years later. [ADR-0006](../../engineering/adr/0006-family-relationships.md) explains why descent, recognition and permission have separate answers.

| Phase | Decisions | Question |
|---|---|---|
| [0B.2.4 · Kinship and lineage](kinship-and-lineage.md) | D60–D65 | What did the heir know in 192? |
| [0B.2.4 · Clans](clans.md) | D66–D68, D75–D78 | Who can speak for a divided clan? |
| [0B.2.4 · Marriage and children](marriage-and-children.md) | D69–D74 | Which duties survive remarriage? |
| [0B.2.4 · Family evidence](family-evidence.md) | D79–D84 | When does conflicting evidence block an action? |

## Clan organization, households and retainer service

The [design requirements](../../../openspec/specs/clan-organization/spec.md) follow an officer across changes of service. [ADR-0007](../../engineering/adr/0007-clan-organization.md) explains how separate families share one institutional model.

| Phase | Decisions | Question |
|---|---|---|
| [0B.2.5 · Clan organization](clans.md#how-a-family-organizes-its-households) | D85–D92 | How can patronage outlast a governor? |
| [0B.2.5 · Retainer service](retainer-service.md) | D93–D97 | Whose consent and authority establish service? |
| [0B.2.5 · Resources and service history](service-and-resources.md) | D98–D104 | Which obligations and beliefs survive a dismissal? |

## Faction membership and allegiance

The [political design requirements](../../../openspec/specs/faction-allegiance/spec.md) follow a disputed departure. [ADR-0008](../../engineering/adr/0008-faction-allegiance.md) explains why service and devotion can diverge.

| Phase | Decisions | Question |
|---|---|---|
| [0B.2.6 · Political allegiance](political-allegiance.md) | D105–D117 | Can a loyal governor resist an order? |
| [0B.2.6 · Political transitions](political-transitions.md) | D118–D124 | Who knew that a departure was permitted? |

## Jurisdiction, authority and command

The [design requirements](../../../openspec/specs/jurisdiction-and-command/spec.md) follow a governor's powers during an expedition. [ADR-0009](../../engineering/adr/0009-jurisdiction-and-command.md) explains why each decision needs its own authority check.

| Phase | Decisions | Question |
|---|---|---|
| [0B.2.7 · Jurisdiction and delegation](jurisdiction-and-delegation.md) | D125–D137 | Who can move grain or appoint a governor? |
| [0B.2.7 · Orders and accountability](orders-and-accountability.md) | D138–D143 | What reached the officer and who bears responsibility? |
| [0B.2.7 · Command and handover](command-and-handover.md) | D144–D148 | Who governs during a campaign and what survives a recall? |

## Institutional continuity, succession and dissolution

The [design requirements](../../../openspec/specs/institutional-succession/spec.md) follow rival heirs and a disputed debt. [ADR-0010](../../engineering/adr/0010-institutional-succession.md) explains why each transfer needs its own basis.

| Phase | Decisions | Question |
|---|---|---|
| [0B.2.8 · Institutional succession](institutional-succession.md) | D149–D159 | Who governs when two heirs claim the realm? |
| [0B.2.8 · Inheritance and handover](inheritance-and-handover.md) | D160–D166 | Which powers, duties and records reach a successor? |
| [0B.2.8 · Division and restoration](division-and-restoration.md) | D167–D172 | What survives partition, dissolution or a rewind? |

## Evidence and open questions

Verify native succession procedures and transfers when implementing the relevant feature.

| Read next | Question |
|---|---|
| [Personal bonds and households](personal-and-household.md) | What establishes Xun Yu’s service or Zheng Hun’s standing after an oath? |
| [Faction service and authority](faction-and-service.md) | Who grants titles, assigns work and orders missions? What survives a transfer? |

## One campaign, several kinds of facts

```mermaid
flowchart TB
    A["Hero A"] <-->|"Shared bond with two perspectives"| B["Hero B"]
    A -->|"A's attitude toward B"| B
    B -->|"B's attitude toward A"| A
    A -->|"Heads"| H["Organized family"]
    H -->|"Administers"| P["Household"]
    B -->|"Serves"| H
    B -->|"Listed in"| G["Historical gentry"]
    B -->|"Recognized member of"| L["Another clan"]
    A -->|"Rules"| F["Faction"]
    B -->|"Formally serves"| F
    B -->|"Privately supports"| X["Political cause"]
    B -->|"Holds office in"| D["District"]
    F -->|"Commissions"| M["Mission"]
    M -->|"Assigned to"| B
    M -->|"Acts on"| T["Target or project"]
```

The same officer might recruit a captive, conduct a secret talk or negotiate a treaty. The mission connects people temporarily. Its outcome may change a different relationship, such as the captive's faction membership or a treaty between factions.

| Question | Facts to retain | What a viewer can derive |
|---|---|---|
| How are they related? | Typed parent and sibling links, dates and sources | Father versus child, grandparents, cousins and other kin |
| What have they established together? | Agreements, applicable conditions, recognition and native confirmation | Current or former bonds and unresolved claims |
| Who owes what? | Promises, duties, conditions, performance and each account | A disputed debt or a duty that survives dismissal |
| How does A regard B? | A's experiences, reports, contextual judgments and perceived ties | A may trust B in battle and compete for the same office |
| Where do they belong? | Gentry records, clan recognition, household ties and faction membership separately | Clanmate, fellow retainer or faction colleague |
| Who has authority here? | Office, dated jurisdiction, action, mandate, restrictions and command | Local authority, administrative peers or temporary command |
| Who acts for whom? | Sponsor, agent, target, mandate, attempts and outcome | Envoy, recruiter, prospective recruit, rescuer or research contributor |
| What binds organizations? | Agreement parties, terms, effective dates and evidence | Active alliance, expired truce or disputed breach |
| What happened together? | Participation, location, date and historical context | Former colleagues, shared battles or repeated encounters |

Derive colleague relationships from shared service when queried. A faction of 300 officers has 44,850 possible pairs. Shared membership alone gives no reason to persist that many personal bonds.

## Which facts can change independently?

A title can outlast a duty. A mission can change a target's native Loyalty without changing service. A diplomatic alliance may affect travel without making two officers friends. See [faction service](faction-and-service.md) for governance, internal affairs, diplomacy and command.

## From evidence to a decision

[Resolve the relevant evidence](../relationship-domain.md#three-states-and-one-transition) at the selected date. Check [what the hero knows](../foundations/knowledge-and-perspective.md) before explaining a choice and [who can act](../activities/participation-and-lifecycle.md) before execution. On [rewind](../foundations/README.md), evaluate each history at the restored cutoff.

## Evidence and scope

**Recorded** means observed in the cited investigation within its stated scope. **Game text** establishes a named interaction or advertised rule. It leaves native storage, side effects and persistence open. **Proposed** describes the design or an illustrative scenario. **Open** marks a question for investigation.

| Phase | Decision it should support | Deferred work |
|---|---|---|
| 0A · recorded | Separate reciprocal descriptions, directional observations and unresolved progression | Automatic repair from partial evidence |
| 0A.1 · household | Distinguish genealogy, historical gentry, household service and concurrent personal bonds | Native NPC household succession |
| [0A.2 · capabilities](../capabilities/README.md) | Distinguish potential, effective skill, strategy ownership and activation | Detailed growth formulas |
| 0A.3 · governance | Separate rank, title, jurisdiction, appointment, rewards and loyalty | Political influence and title rivalry |
| 0A.4 · internal affairs | Identify who orders, performs and benefits from domestic work, recruitment and research | Efficiency and recruitment formulas |
| 0A.5 · external affairs | Distinguish diplomacy and the three schemes, including who knows the sponsor | Negotiation AI, rumors and retaliation |
| 0A.6 · military and transitions | Map command, captivity, availability, service changes and rewind | Autonomous strategy and battlefield behavior |
| 0B · design | Apply the [foundations](../foundations/README.md) to personal relationships, kinship, clans, service, allegiance, command and succession | Database and wire migration decisions |
| 0C and 0D | Verify observation resolution, persistence, viewer-specific lookup and wire compatibility | Automatic cleanup |
| Kinship and repair | Validate eligibility first, then test existing saves against independent evidence | Unverified native writes |

See [system responsibilities](../system-overview.md), [native social research](../../research/native-social/README.md) and [governance vision](../../vision/faction-and-governance.md).
