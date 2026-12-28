# Personal bonds and household service

[Relationship map](README.md) · [Faction service and authority](faction-and-service.md)

**Discussion for Phase 0A.1.** Consider Cao Cao as the player. He and Xun Yu swear brotherhood. Later, Cao Cao asks Xun Yu to join his family. What should each hero see in the other's profile?

## The invitation changes one affiliation

**Game text.** The installed interaction catalogue identifies *Invite to Family* as option `1000504`. Its description refers to becoming a household retainer (家将). The conversation catalogue includes separate acceptance branches for a sworn sibling (`10006005`), spouse (`10015305`) and relative (`10015805`). These are evidence that the invitation can address people with existing bonds. The exact changes after acceptance still need a runtime observation.

**Proposed interpretation.** Assume household service is confirmed and no other change is observed.

```mermaid
flowchart TB
    C["Cao Cao"] <-->|"Sworn brothers"| X["Xun Yu"]
    C -->|"Head"| H["Cao Cao's household"]
    X -->|"Retainer"| H
    C -->|"Member"| CG["Cao gentry"]
    X -->|"Member"| XG["Xun gentry"]
    C -->|"Ruler"| F["Political faction"]
    X -->|"Officer"| F
```

| Moment | Shared personal bond | Household evidence | What to show or check |
|---|---|---|---|
| Before the oath | No sworn bond confirmed | No service confirmed | Show the available attitudes separately |
| Oath confirmed | Sworn siblings | Unchanged | Keep each direction's observed stage and level |
| Invitation sent | Sworn siblings | Pending | Record who invited whom |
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

## What the viewer's labels mean

| Dimension | Examples | Interpretation |
|---|---|---|
| Direct kin | Father, mother, child, brother, sister, shared parent | Preserve both perspectives. A child label by itself leaves the parent's specific role unresolved. |
| Extended kin | Grandparent, descendant, aunt or uncle, niece or nephew, first cousin | Derive from supported family links, including deceased intermediaries. |
| Marriage-related kin | Step-parent, step-child, parent-in-law, child-in-law | Keep the marriage history. Decide separately how divorce and death affect each derived link. |
| Historical gentry | One or several memberships, same or different surnames | Preserve the original memberships. Shared gentry plus surname is a proposed eligibility test. |
| Personal commitment | Sworn sibling, beloved, lover, spouse | Retain the evidence for each role, conflicts and end reasons. A proposal is a separate event. |
| Household service | Head, retainer, fellow retainer, former retainer | Derive from service in a particular household at the relevant time. Borrowing, mercenary service and succession remain open. |
| Intent and rivalry | Crush, courtship, competing suitors | A crush belongs to its owner. A Love Rival case involves a player, target and suitor. |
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

Phase 0A.1 also needs to distinguish generated and custom heroes from scenario records, test what native Family labels actually identify, and compare reload with an earlier-save restore. Open questions include the inverse sequence of retainer then oath, whether a retainer can remain in a different faction, and which facts survive dismissal, death, succession and reload. These questions define the discussion before writing the investigation plan.
