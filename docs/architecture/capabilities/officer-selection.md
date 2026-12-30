# Who should take the posting?

[Capabilities](README.md) · [Staffing decisions](../../engineering/adr/0012-officer-selection.md) · [Design scenarios](../../../openspec/specs/hero-capabilities/spec.md#requirement-evaluator-knowledge)

**Phase 0B.3.3 · Design.** Cao Cao needs someone to organize sowing in Luoyang. Xun Yu can arrive in time, but the court depends on his advice. A local novice has a tutor's endorsement. What would make either appointment reasonable?

```mermaid
flowchart TD
    Q["Objective, place and deadline"] --> P["Compare staffing plans"]
    K["Evidence this evaluator has"] --> P
    P -->|Key uncertainty| I["Seek evidence or wait"]
    I -->|New information| P
    P -->|Reasons and conditions| R["Recommendation"]
    R --> V["Check current authority and feasibility"]
    V -->|Mentor recalled| P
    V -->|Supported action| A["Offer or order"]
    A --> O["Verify response and actual outcome separately"]
    O -->|If learned| K
```

## What can this evaluator defend?

**D197 · Purpose.** Identify the evaluator and principal, task, place, start window, duration, constraints, stakes and minimum acceptable outcome. Ask what failure would cost. A deadline for sowing and a goal of developing a successor imply different comparisons.

**D198 · Known candidates.** Consider people the evaluator can identify or plausibly seek. Distinguish someone overlooked, someone known but poorly documented and someone ruled out. An incomplete search establishes no global best candidate. Keep the player's map and hidden profile data outside NPC reasoning unless learned.

**D199 · Evidence.** Preserve what the evaluator observed, heard, inferred or still remembers, with dates, relevance and confidence where available. Two letters quoting one report can persuade a ruler without independently confirming it. A tutor's praise can suggest talent without disclosing its exact value.

**D200 · Judgment and advocacy.** Separate ability, self-assessment, an adviser's private judgment, the case they present and the ruler's interpretation. Local knowledge, trust and a record of keeping promises may matter to a sensitive post. A patron may exaggerate. Neither praise nor suspicion changes the underlying skill.

## Which plans can work?

**D201 · Constraints.** Separate known disqualifications from uncertain prerequisites and personal preferences. A missing score leaves performance uncertain. A confirmed restriction blocks the affected route. A mistaken belief can lead to a recommendation that fails a later eligibility check. Check [authority for this action](../relationships/jurisdiction-and-delegation.md) separately.

**D202 · Time to contribute.** Include release from existing work, handover, travel, recovery, preparation and time on task where relevant. The strongest officer at the capital may arrive too late. Preserve uncertainty in arrival and the consequences of delay.

**D203 · Present contribution.** Prefer comparable evidence for the actual job and location. Use [ratings and previews](effectiveness-and-modifiers.md) within their limits. Experience in a similar city may inform a qualitative judgment. Explain why a comparison is weak when the conditions differ.

**D204 · Development opportunity.** Weigh aptitude alongside time for practice, instruction, resources, likely continuity and the risk of early mistakes. Count the teacher's time and the learner's willingness. Allow a supervised trial with a review date where feasible. A promising start guarantees neither improvement nor promotion.

**D205 · Replacement.** Compare each proposal with keeping the current arrangement and the best credible alternative for work left behind. Follow consequential vacancies until covered or explicitly left at risk. Recheck unique access and substitute providers at both ends. A replacement with a similar title may lack a crucial grant.

**D206 · Shared capacity.** Compare complete plans over overlapping time windows. Count the same officer, equipment, escort or budget once. One deputy cannot simultaneously devote all their time to mentoring and to court work. A team may cover complementary needs where coordination and authority permit. Do not add personal ratings to invent a team score.

| Illustrative choice | Why Cao Cao might favor it | What could reverse it? |
|---|---|---|
| Send Xun Yu before sowing | Only he can deliver in time. A deputy can cover urgent court work. | The deputy is recalled and a critical petition needs Xun Yu. |
| Keep Xun Yu at court for a later three-season posting and offer the novice a trial | A local mentor can supervise the first season. The court keeps its adviser. | The mentor leaves before the trial or reserves fall below the margin for mistakes. |
| Keep the incumbent and seek another report | The next deadline permits a visit and the only letters repeat one story. | Waiting would close the last travel window. |

## What follows a choice?

**D207 · Priorities.** Explain the decisive trade-off, the strongest alternative and what might change the recommendation. Preserve unresolved ties or alternatives that excel on different grounds. Allow discretion or deferral. Under equivalent evidence and controlled uncertainty, processing order alone cannot select the winner.

**D208 · Cost of inquiry.** Seek a demonstration, reference or interview when it can change the choice in time. Weigh delay, exposure and the cost of a trial. Permit an explicitly risky recommendation under uncertainty. A trial is itself work requiring support and authorization.

**D209 · Independent response.** A candidate may value a teacher, fear failure, seek recognition or prefer an existing duty. Distinguish expected willingness from the actual response. Preserve the scope for objection, negotiation or refusal allowed by the route. A confirmed native appointment stands even if no consultation was observed.

**D210 · Acting on advice.** Keep a recommendation, approval, offer or order, response, appointment and actual service independently dated where evidenced. At dispatch recheck mandate, commitments, support, availability, native eligibility and prior execution. If a condition fails, retain the original advice and reconsider affected plans. A failed check gives no evidence of personal rejection.

**D211 · Review.** Name the review point or material change that warrants reconsideration. Include the disruption of replacement. Compare expectations with [attributable results](../activities/outcomes-and-attribution.md) when learned. Preserve the original reasons and allow credit, trust, learning and perceived competence to diverge. An unchanged review alone supplies no reason to repeat an order.

**D212 · Fallible memory.** Date evidence, belief, use, forgetting and correction independently. Restore them for the chosen [history](../foundations/identity-and-continuity.md). An explanation may reveal only what its audience can know. Keep a private motive outside a public recommendation even if the simulation can explain it.

In an illustrative campaign a flood ruins a crop in 202. A messenger blames the novice and Guo Jia believes him. By 204 Guo Jia has forgotten the messenger. He opposes the novice in 205. A report in 206 can change his mind without erasing his opposition. At the end of 205 the flood belongs to the world history, the mistaken judgment still guides Guo Jia and the correction lies ahead. See the [rewind scenario](../../../openspec/specs/hero-capabilities/spec.md#scenario-a-lasting-error-about-a-harvest).
