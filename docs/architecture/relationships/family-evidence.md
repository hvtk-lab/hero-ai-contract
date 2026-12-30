# What can a family record establish?

[Relationship map](README.md) · [The disputed heir](kinship-and-lineage.md) · [Resolution diagram](../relationship-domain.md#three-states-and-one-transition)

**Phase 0B.2.4 · Design.** In 200 a servant reports the heir's Liu ancestry. A recovered register supports the account. Another contradicts it. The player, the heir and the clan council may have access to different records.

## Can the register be trusted?

**D79 · Family archives.** Preserve who produced, held and could read each account, its reliability and when it was discovered, altered, lost or recovered. A forged register may lead to genuine recognition. Exposing the forgery prompts review while preserving earlier actions and beliefs.

**D80 · Genealogical integrity.** Reconcile identities before linking relatives. Flag impossible chronology, self-parentage, cycles and conflicting claims. Keep unresolved links outside established biological paths and preserve the original reports. If three entries make a person their own ancestor, arrival order cannot decide which is false. Distinguish the fact's effective date, discovery, resolution and each viewer's learning date. Apply the [restored cutoff](../foundations/README.md) to all four.

## May this action proceed?

**D81 · Action-specific rules.** Identify the actor, affected parties, proposed action, authority and date. Explain native restrictions, simulation policy, institutional requirements, social expectations, personal choices and existing commitments separately. Willingness alone grants no authority.

**D82 · Relevant kinship.** Check ancestry and distance, adoptive and step ties, in-laws, oaths and applicable clan rules separately. Preserve surnames and dated gentry records. A surname, gentry entry, household or faction alone cannot establish biological kinship. Shared gentry plus surname remains a proposed test. Exact thresholds and native support need verification.

```mermaid
flowchart TD
    P[New proposal] --> Q{Applicable evidence and rules}
    Q -->|Requirements met| E[Eligible · Recheck before execution]
    Q -->|Restriction established| I[Ineligible · Explain the restriction]
    Q -->|Credible conflict| U[Uncertain · Defer consequential autonomous action]
    Q -->|Required capability inaccessible| A[Unavailable · Preserve evidence and recheck]
    X[Existing marriage disputed] --> R[Retain episode and investigate]
```

**D83 · Uncertainty.** Missing parental information alone proves neither permission nor a restriction. Continue evaluating verified rules. A specific credible conflict can require deferral. A failed read leaves earlier evidence intact. Never use a new proposal check to revoke a marriage or repair a save. See [observation completeness](../relationship-domain.md#observation-completeness).

**D84 · Native and simulated authority.** The contract names the facts. The game decides native eligibility and results. The Bridge reports directed evidence and rechecks supported actions. The server derives paths and maintains authorized simulation facts, such as a private promise. Keep origins distinct, reconcile identities before linking a later native person and show only the viewer's knowledge. Population generation, independent creation of children and native writes need separate authority.

**Observed** in [K16–K18, Guandu, build 27142855](https://github.com/hvtk-lab/game-bridge/blob/1e8b5e7ca24ba006631493b6eec420ed2ed30441/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-1-household-and-kinship-findings.md#L210), Xu Shu appeared on the retainer roster with a friendship label. Xun Yu's oath survived household dismissal. Neither roster determines descent. See [household evidence](personal-and-household.md) and [native observation guarantees](../../../openspec/specs/native-social-observations/spec.md).
