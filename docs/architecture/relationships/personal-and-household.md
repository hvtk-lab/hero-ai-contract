# Personal bonds and household service

[Relationship map](README.md) · [Faction service and authority](faction-and-service.md)

**Phase 0A.1 · Evidence.** When Cao Cao and Xun Yu swear brotherhood, does Xun Yu also enter household service? Check the roster independently. See [personal bonds](personal-bonds.md) for what an oath means and [obligations](commitments-and-obligations.md) for what can survive dismissal.

## Check household service when the oath is made

**Game text.** The installed interaction catalogue identifies *Invite to Family* as option `1000504`. Its description refers to becoming a household retainer (家将). The conversation catalogue includes separate acceptance branches for a sworn sibling (`10006005`), spouse (`10015305`) and relative (`10015805`). These are evidence that the invitation can address people with existing bonds. The outcome depends on the route and participants.

**Recorded Guandu case.** In 0A.1 K17, Xun Yu appeared on Cao Cao's roster immediately after the oath. K18 later showed him absent while the oath and faction service remained. K16 showed a different path for Xu Shu, who appeared in both household and faction after accepting an invitation. Check each affiliation independently.

The diagram illustrates coexistence. The optional invitation applies when service has not already begun.

```mermaid
flowchart TB
    C["Cao Cao"] <-->|"Sworn brothers"| X["Xun Yu"]
    C -->|"Head"| H["Cao Cao’s organized family"]
    X -->|"Retainer"| H
    C -->|"Member"| CG["Cao gentry"]
    X -->|"Member"| XG["Xun gentry"]
    C -->|"Ruler"| F["Political faction"]
    X -->|"Officer"| F
```

| Moment | Shared personal bond | Household evidence | What to show or check |
|---|---|---|---|
| Before the oath | No sworn bond confirmed | No service confirmed | Show the available attitudes separately |
| Oath confirmed | Sworn siblings | Recheck roster immediately | Keep each direction's observed stage and level |
| If separately invited | Sworn siblings | Pending | Record who invited whom |
| Service confirmed | Sworn siblings unless independently ended | Xun Yu serves Cao Cao's household | Show both personal and household labels |
| Xun Yu gains an office | Same evidence | Same evidence | Add office and jurisdiction |
| Household service ends | Recheck bond separately | Former retainer | Reobserve metrics, faction service and office |

From **Cao Cao's view**, Xun Yu is a sworn brother and retainer. From **Xun Yu's view**, Cao Cao is a sworn brother and household head. The household head and the political ruler happen to be the same person here. Those offices can be evaluated separately.

### If Xun Yu also serves as Viceroy

Suppose Cao Cao grants Xun Yu a title and appoints him Viceroy. Later Xun Yu loses the district and receives a research assignment. His former authority over the district's governors, his current work, his title and his standing in Cao Cao's household now answer four different questions. Verify each change separately. This example assumes a combination of roles whose native compatibility remains open.

| Event | Evidence to refresh | Avoid inferring |
|---|---|---|
| Household salary goes unpaid | Retainer status and personal metrics | A drop in political loyalty from the household event alone |
| City officers go unpaid | Officer loyalty and the affected city | A change in the ruler's personal favor toward every officer |
| Xun Yu is sent away on a mission | Station, current location and availability | Dismissal from the household or loss of title |
| A household head dies | Succession, service and historical kinship | Automatic transfer of personal commitments to the successor |

## When a clan head appears on the roster

**Recorded** in [K19, build 27142855](https://github.com/hvtk-lab/game-bridge/blob/e39a6f1f4a77d89624e727a944e4a75e668261d6/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-1-household-and-kinship-findings.md#L252), the Zheng clan of Xingyang identified Zheng Hun as head. He refused Cao Cao's direct invitation. The later Sworn menu still showed Best Friend (4) and the Zheng clan. Reassign then listed him at Xuchang and his profile showed a sworn connection. The route and order of changes remain unknown.

```mermaid
flowchart LR
    A[Original Family Details] --> B[Zheng Hun was head]
    R[Later Reassign roster] --> S[Service confirmed]
    P[Later profile] --> O[Sworn connection confirmed]
    P --> L[Zheng label absent]
    B --> Q[Current head and membership unresolved]
    L --> Q
```

The later profile also changed from Magistrate to Regular and loyalty from 95 to 180. It cannot explain the cause or establish removal, succession or annexation. Apply [D95–D96](retainer-service.md#from-an-approach-to-established-service) and [D101–D103](service-and-resources.md). For implementation, compare the original family and appointment records independently.

## What the viewer's labels mean

| Dimension | Examples | Interpretation |
|---|---|---|
| Direct kin | Father, mother, child, brother, sister, shared parent | Preserve both perspectives. A child label by itself leaves the parent's specific role unresolved. |
| Extended kin | Grandparent, descendant, aunt or uncle, niece or nephew, first cousin | Derive from supported family links, including deceased intermediaries. |
| Marriage-related kin | Step-parent, step-child, parent-in-law, child-in-law | Preserve the [historical path](marriage-and-children.md#marriage-episodes) and check continuing recognition after divorce or death. |
| Historical gentry | One or several memberships, same or different surnames | Preserve original entries. See [eligibility and evidence](family-evidence.md#may-this-action-proceed) for the proposed surname test. |
| Personal commitment | Sworn sibling, beloved, lover, spouse | Retain the evidence for each role, conflicts and end reasons. A proposal is a separate event. |
| Household service | Head, retainer, fellow retainer, former retainer | Derive from service in a particular household at the relevant time. See [temporary service](service-and-resources.md#obligations-and-control). Apply [D165](inheritance-and-handover.md#who-owes-what) at succession. Native compatibility remains open. |
| Intent and rivalry | Crush, courtship, competing suitors | A crush belongs to its owner. The [player rival choice](../../../openspec/specs/relationship-milestones/spec.md#requirement-handle-rivals) is one case of [rivalry](personal-bonds.md#friendship-and-rivalry). |
| Experience | Historical affinity, shared battles, co-residence, travel and former service | These may explain an interaction. They do not prove friendship. |

## Why a single label cannot represent the evidence

**Recorded in Phase 0A, Steam build 27142855.** Liu Shi's NPC → player observation toward Yuan Shao provides a counterexample to reconstructing stage from a role and level. Run IDs refer to the bridge investigation at revision `1c59545`, file `docs/native/investigations/phase-0a-relationship-findings.md`.

| Checkpoint and repair state | Independent spouse evidence | Display level | Stage | Favor |
|---|---|---|---|---:|
| June, N4, repair inactive | Spouse list present | 5 | 7 · Brother | 503 |
| June, N3, repair active | Spouse list present | 5 | 7 · Brother | 833 |
| August, N5, repair inactive | Spouse role on wire | 5 | 11 · Couple | 837 |

N3 and N4 compare the same checkpoint. Clearing sworn keys changed effective favor while the stage stayed at 7. N5 is a later checkpoint. It does not establish how the stage changed. The observed role and level together still permit two different paths.

| NPC → active player display tier | Stages on the investigated resolver's stage branch |
|---|---|
| 4 | Best Friend, opposite-sex Best Friend, Girlfriend, Lover |
| 5 | Brother, Couple, Same Blood |
| 6 | Good Brother, Soulmate, Same Blood Better |
| 7 | Best Brother, Love Until Death, Same Blood Best |

The hostile branch can take precedence. The table does not describe NPC-only outgoing entries or advancement thresholds. Preserve favor, respect, gratitude, approval, representative score and observed level separately. Keep a simulated reverse stance distinguishable from a native observation.

## Decisions that should stay independent

- **Lookup** can display simultaneous labels. Missing reverse evidence should remain visible as a gap.
- **Eligibility** should explain the specific restriction. An existing sworn bond can block a duplicate oath or Crush. Household service by itself supplies no blood evidence.
- **Repair** should preserve existing marriages. Conflicting roles, a stale stage or a high tier alone cannot justify creating or revoking a bond. Effective metrics can change when native storage changes.
- **Simulation** should account for salary, housing and family standing only after checking which effects the game already applies.

Family labels alone cannot identify typed kinship. Generated and custom heroes may lack scenario records. Open native questions include the inverse sequence of retainer then oath, whether a retainer can remain in a different faction, and which facts survive dismissal, death, succession and reload. See [career and social development](../hero-development/README.md#career-and-relationships) for possible consequences.
