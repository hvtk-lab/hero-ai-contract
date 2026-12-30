# When does a change of sides become betrayal?

[Relationships](README.md) · [Political allegiance](political-allegiance.md) · [Service history](service-and-resources.md)

**Phase 0B.2.6 · Design.** An officer leaves, a rival accuses him of desertion and the ruler stays silent. Who knew the ruler had already given permission?

## Entering service

**D118 · Political negotiation.** Extend [D93–D96](retainer-service.md) to the hiring faction, authorized sponsor, recruiter, recommender, candidate, current employer and interested patrons or relatives. Preserve offers, conditions, counteroffers, refusals, delays, competing outcomes and any accepted commitments. Track promised offices, pay, land, protections or concessions separately from delivery. Confirm actual service independently of acceptance. Check reporting lines, household admission and personal bonds separately.

**D119 · Freedom and pressure.** Distinguish custody, release, consent, circumstances, service and later commitment. A captive might surrender on terms, fear reprisals, protect dependents, see an opportunity, plan escape or feel left with no alternative. Years of protection can earn genuine devotion while the original coercion remains part of the record.

**Observed on build 27142855.** [I5](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-4-internal-affairs-findings.md#L131) shows Zou Shi serving Cao Cao after recruitment by Man Chong, with empty Connections and zero displayed Gratitude. [M5](commitments-and-obligations.md#who-believes-what-is-owed) shows Xu Ju's Gratitude toward Yuan Shao rising across release while faction and Loyalty stayed unchanged. Neither reading establishes a private promise.

**D120 · Concealed commitments.** Preserve actual employer, public identity, secret principal, mandate, information disclosed, intended beneficiary and motive where known. A double agent can appear to defect with authorization. A witness may suspect treason without knowing the mission. Separate suspicion, discovery and confirmed membership. Detection mechanics remain open.

## Leaving and returning

**D121 · Routes out of service.** Preserve dates, circumstances, route, cause and destination as supported. Several descriptions can apply at different times. A confirmed departure can have an unknown cause. A later return starts another [service episode](service-and-resources.md#departure-and-return).

| Possible transition | What to establish |
|---|---|
| Resignation, dismissal, retirement or exile | Who initiated the change, whether it was recognized and what restrictions remain |
| Desertion or defection | Whether responsibilities were abandoned without authority or the hero changed political sides |
| Surrender or transfer | Terms of submission or recognized movement between employers |
| Rebellion or independence | Organized challenge to authority or creation of separate political control |
| Dissolution or death | Which institution ceased operating or whose living participation ended |

Years of retirement followed by recruitment elsewhere do not establish an earlier defection. In [E7](https://github.com/hvtk-lab/game-bridge/blob/e6f251d90a830f401c19c7609f422cb70dfa3300/docs/native/investigations/phase-0a-relationship-and-kinship/phase-0a-5-external-affairs-findings.md#L138), Zhen Mi disappeared from Ye's roster during a mission. The city list alone cannot establish a faction departure or its cause.

**D122 · Collective transitions.** Record the collective event and each confirmed consequence, including native group transfers. A governor's rebellion might transfer a city and two officers. One might welcome the change and the other learn of it later. Leave a third officer's status unresolved without evidence. Assess private forces, retainers, assets and personal obligations separately. Check [successor institutions](division-and-restoration.md) separately.

## What did Guo Jia know?

**D123 · Contested betrayal.** Compare conduct with applicable duties and permissions. Separate accusations, judgments, punishment, pardon and rehabilitation from each observer's interpretation. A departure may earn admiration in one court and distrust in another. Later guarantees, exclusion from office, retaliation, reconciliation and restored standing depend on who learned what and how they responded.

**D124 · Political history.** Date world changes, observations, Loyalty readings, agreements, declarations, secret commitments, orders and responses separately from each hero's knowledge, memories, judgments and plans. Forgetting a source can leave a conviction intact. Restore the selected [continuation and cutoff](../foundations/identity-and-continuity.md#restoring-an-earlier-campaign), including pending work. Recheck authority and availability before acting.

```mermaid
flowchart TD
    A[200 · Xun Yu enters service] --> B[202 · Private agreement permits departure]
    B --> C[203 · Xun Yu leaves]
    C --> D[Guo Jia hears only of the exit]
    D --> E[204 · He believes it was betrayal]
    E --> F[205 · He opposes reappointment]
    B --> G[207 · The terms reach Guo Jia]
    F --> H[He can reconsider]
    G --> H
```

In this illustration, correction in 207 leaves the opposition in 205 intact. [Restoring 204](../../../openspec/specs/faction-allegiance/spec.md#scenario-permission-kept-private) keeps the agreement, departure and mistaken belief. The opposition and disclosure are still in the future.
