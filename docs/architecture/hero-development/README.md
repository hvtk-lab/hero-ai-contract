# How heroes develop

[Domain map](../domain-overview.md) · [Learning](#learning-from-experience) · [Career](#career-and-relationships) · [Aspirations](#aspirations-and-choices)

**Proposed behavior.** Two officers with the same Politics rating can have different histories. One has governed through a famine. The other has never held office. Their skills, expectations and reputations can develop at different rates.

```mermaid
flowchart LR
    E["Campaign event"] -.->|When a gain is confirmed| N["Native progression"]
    E -->|Known to this hero| M["Personal experience"]
    M --> B["Revised beliefs"]
    M --> R["Social and career history"]
    B --> A["Priorities and aspirations"]
    R --> A
    I["Identity and values"] --> A
    A --> P["Possible next decision"]
    N -->|If known| P
```

| Dimension | Example of development | Evidence boundary |
|---|---|---|
| Capability | A researcher gains proficiency through practice | A native gain needs a native reading. |
| Career | A Governor acquires experience handling shortages | Preserve responsibility and circumstances even without promotion. |
| Social | Repeated collaboration earns a colleague's trust | Keep each direction separate from oath, kinship and loyalty. |
| Psychological | Recognition may strengthen confidence or ambition | Treat change as an interpretation shaped by personality, history and alternatives. |
| Knowledge | An adviser revises an opinion of a rival after seeing good work | Preserve source, recency and uncertainty for that adviser. |

Use the game's portrayal and the [hero identity vision](../../vision/hero-identity.md) as a starting point. Biography supplies context without foreknowledge of the campaign. Heroes with no biography can build reputations through witnessed conduct. An isolated setback may be memorable without permanently changing personality.

## Learning from experience

[Attribution](../activities/outcomes-and-attribution.md) explains who did the work and who received credit. The same assignment can teach different lessons to the ruler who reads the report and the officer who carried it out.

```mermaid
flowchart TD
    E["One campaign event"] -->|Participation| P["Direct experience"]
    E -->|Witnessed| W["Observation"]
    E -->|Reported later| R["Claim with a source"]
    P --> K["Hero's account"]
    W --> K
    R --> K
    K --> M["Memory of the episode"]
    K --> B["Belief about a person or situation"]
    C["Later evidence"] -->|Confirm or revise| B
    M --> D["Future judgment"]
    B --> D
```

### What survives the event?

- **Practice.** Record that Xun Yu managed a difficult posting. Use [comparable readings](../capabilities/attributes-and-development.md#what-can-the-officer-use-today) to distinguish gains from recovery.
- **Learning about others.** Cao Cao may become more confident in Xun Yu after repeated comparable results. If policy, resources or weather changed too, he has weaker grounds for attributing the difference to Xun Yu.
- **Learning about oneself.** A poorly supported assignment may teach an officer to request supplies or help next time. The officer need not conclude that they lack talent.
- **Remembering recognition.** An officer can remember who publicly praised their work even when the native game grants no personal relationship change.

What a hero learns depends on [when the information arrived](../hero-agency/recognition-and-time.md). A correction can revise an opinion without erasing the original mistake. [Restoring an earlier save](../hero-agency/decisions-and-consequences.md#restore-the-right-history) may remove the entire experience.

## Career and relationships

**Illustrative campaign.** In a [recorded Guandu case](../relationships/personal-and-household.md), Xun Yu entered Cao Cao's household with the oath, and the oath survived household dismissal. The career below is a possible continuation. None of these promotions is guaranteed.

```mermaid
flowchart TB
    O["Oath and household entry"] --> D["Administrative duty"]
    D --> S["Successful service"]
    S -.->|If separately appointed| G["Governor appointment"]
    G --> V["Possible Viceroy appointment"]
    G --> X["Xun Yu experiences recognition"]
    G --> C["Cao Cao observes his choice"]
    G --> R["Colleagues reassess their prospects"]
    G --> U["Subordinates meet a new Governor"]
```

| Episode | Durable evidence | Possible development |
|---|---|---|
| Joining service | Faction, household, recruiter and dates where known | A sponsor may become a trusted adviser. |
| Repeated duty | Task, resources, collaborators and results | Working partners may develop mutual respect or a one-sided rivalry. |
| Promotion | New jurisdiction and prior holder | Xun Yu may feel recognized. Cao Cao can later evaluate whether the appointment worked. |
| Governing through hardship | Decisions, limitations, requests and outcomes | Subordinates may learn whether their Governor protects them. |
| Removal or transfer | End of office and any continuing personal ties | A voluntary transfer, punishment and loss of the city invite different interpretations. |
| Recommending another officer | Sponsor, approval and destination | Repeated support may develop into mentorship. |

**Same event, different people.** If Guo Jia sought the same office and hears the announcement, he might [question the process while respecting Xun Yu's record](../relationships/personal-attitudes.md) or pursue another post. A colleague who never sought the office need not feel passed over. A distant officer may learn nothing until a later report.

Record rank, official title, office, Merit, quarterly performance, Influence, Renown, Alignment and political loyalty independently. A superior's formal authority can end on removal while gratitude, distrust, friendship or a personal promise continues. Overlapping service establishes former colleagues. A shared crisis may become a [turning point](../relationships/personal-bonds.md#friendship-and-rivalry) for only one of them. Check [what survived the separation](../relationships/personal-bonds.md#what-survives-a-rupture) before treating renewed contact as a new friendship.

## Aspirations and choices

An aspiration is a direction a hero values over time. An intention is a particular step the hero is considering. A [promise](../relationships/commitments-and-obligations.md) can bind its maker even when the beneficiary expects nothing. Distinguish all three from a native assignment.

### Cao Cao's choice

An [urgent harvest](../capabilities/officer-selection.md#which-plans-can-work) can favor an experienced officer. A stable district may give a junior officer the chance to learn under supervision. Cao Cao must also consider whether assigning Xun Yu would leave a recruitment promise unfulfilled. Who could take over that duty, and how current are the reports on each candidate?

### Xun Yu's choice

A posting might satisfy his ambition to govern while putting his household at risk. He could [ask for support](../../vision/deliberation.md) or decline. Recognition might reinforce his ambition. Repeated rejection might make him seek an explanation or choose another path.

Development explains how those experiences change what matters over time. [Hero agency](../hero-agency/README.md) explains when a concern, promise or new opportunity prompts a choice.
