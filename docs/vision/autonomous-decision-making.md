# Autonomous Decision Making

Part of the [product vision](product-vision.md). A hero decides from
their own perspective. Two officers in the same faction can reasonably
reach different conclusions about the same situation.

## When the hero takes initiative

A farmer's warning reaches Xun Yu before the council meets. His duty to the district, a recruitment promise and concern about alarming the ruler all pull at him. His first action might be a private question to a storekeeper. He can change the course of events without a player prompt.

**Overflow → Weigh → Act** describes one way a decision begins. A concern grows until it deserves attention. The hero considers conflicting motives and available choices. Speaking, acting, revising a plan and deliberate restraint can all be reasonable. Requests, opportunities, deadlines and routine responsibilities can prompt a decision independently.

Over time, move from scheduled social pairings toward opportunities for each hero to reconsider. An inner pressure can grow, a messenger can arrive, or a routine review can reveal an expiring promise. A trusted contact may get word to Xun Yu early. His experience may help him recognize the shortage while relief is still possible. Another officer may receive the same figures and see no emergency.

Weigh three questions together. What matters to me? Whose trust or safety is at stake? What will my office, reputation, resources and duties allow? See [hero agency](../architecture/hero-agency/README.md) for how these choices can coexist with weekly processing during the transition.

## What the hero knows

Begin with the hero's [information and beliefs](information-and-beliefs.md).
A commander may distrust a report that the player knows to be true.
It should be possible to explain why acting on that report looked risky
at the time, even after the campaign reveals what really happened.

## How the hero chooses

1. Weigh [personal values and memories](hero-identity.md) against
   [obligations to other people](social-context.md). Consider whose
   safety, trust or standing each choice puts at risk.
2. Identify actions the hero can perform given their office, rank, resources,
   and native rules. A hero who cannot issue an order may still propose it.
3. Weigh acting now, consulting the player, consulting another NPC, or
   waiting. Reassess when a reply or new observation changes the situation.
4. Observe the outcome and update the hero's memory. A failed request may
   change future choices even when the game state stays the same.

The weight of personal ambition, family safety, a sworn promise and the
faction's survival can differ between heroes and change during a lifetime.
An officer might obey an order at great personal cost, then refuse a
similar order after seeing how the ruler treated the survivors.
See [authority and delegation](authority-and-delegation.md).

Utility scoring is one candidate for comparing alternatives. A decision
trace should let a developer reconstruct which facts the hero knew, which
options were available, and why one was chosen. The scoring algorithm is
open.

## A choice belongs to its time

An officer in 190 cannot anticipate a betrayal solely because it appears
in a biography covering 198. The same officer may grow suspicious after
intercepting a letter in this campaign. The difference should be visible
in the decision trace and discoverable in play if the officer shares it.
