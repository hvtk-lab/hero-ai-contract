# Autonomous Decision Making

Part of the [product vision](product-vision.md). A hero decides from
their own perspective. Two officers in the same faction can reasonably
reach different conclusions about the same situation.

## Bounded rationality

A hero chooses among the options they can recognize and consider in time. Two officers can read the same report and see different possibilities. An experienced scout might infer an ambush from abandoned supplies and suggest a detour. A hurried commander might see a retreat and order pursuit. Neither learns the enemy's position from a skill rating alone.

When explaining a choice, distinguish what reached the hero, what they understood, which alternatives occurred to them and why they acted or waited. Even a hero who sees the best route may reject its cost, lack the means to take it or execute it poorly. Luck and timing can defeat a sound plan. See [personal perspective (D1–D10)](../architecture/foundations/knowledge-and-perspective.md) and [judgment, constraints and independent response (D197–D210)](../architecture/capabilities/officer-selection.md).

## Learning from campaign experience

**Level 3 is a design goal.** Heroes adapt through their own campaign experience using explicit rules and personal records. The simulation works offline on modest hardware without machine learning, reinforcement learning, model training, inference services or a GPU requirement. Two campaigns can lead the same officer to make different choices.

Consider a commander asking an officer to relieve a siege.

1. **What does the officer know?** The bridge has collapsed. Until the news reaches her, she may still believe the route is open. A poor scout can miss a safer alternative.
2. **What does she want to do?** She may recognize the value of relief and still stay to defend a village. Where her orders allow it, she can object, ask for help or propose a different route.
3. **Can she act?** Even if she agrees, check authority, access, time, supplies and available skills before departure. An impassable route explains a failed departure without implying refusal.
4. **How well does she perform?** With a viable crossing, her judgment, experience, troops and conditions shape the outcome. A capable officer can still fail. Preserve what the game actually confirms.
5. **What changes next time?** A commander who sees only a missed deadline may lose trust. A later report about the bridge can change that judgment. The officer may ask for scouts next time. A witness who never receives the report retains the earlier account.

Keep the [world and each person's evidence](../architecture/foundations/knowledge-and-perspective.md) separate. Distinguish perceived ability, willingness, [actual constraints and performance](../architecture/capabilities/officer-selection.md). Explain a changed choice through what that hero learned and when. Reload preserves that history. Rewinding before the report removes its influence until the hero learns it again.

### Heroes can learn the wrong lesson

After the failed relief, the commander may blame the officer and pass her over next time. She may blame poor scouting and send scouts ahead. A third officer might conclude that relief missions need more troops. Each can remember the missed deadline accurately and still misjudge its cause. A lucky victory can likewise reinforce a poor tactic.

Keep the observed result, each person's explanation and any change in actual ability distinct. A later report can prompt someone to reconsider without making everyone agree or rewriting the reasons for an earlier order. See [review and fallible memory (D211–D212)](../architecture/capabilities/officer-selection.md) and [learning from experience](../architecture/hero-development/README.md#learning-from-experience).

## When the hero takes initiative

A farmer's warning reaches Xun Yu before the council meets. His duty to the district, a recruitment promise and concern about alarming the ruler all pull at him. His first action might be a private question to a storekeeper. He can change the course of events without a player prompt.

If the warning arrives early, Xun Yu can quietly check the stores before requesting aid. If it arrives after the route closes, he may have to ask families to ration grain. A second officer might receive the same figures and see no emergency. The player should be able to discover why the two disagreed through their reports and conduct.

## What makes a choice believable?

A concern may build for weeks before a hero speaks. A request can also demand an immediate answer. Either way, a hero can act, [consult someone](deliberation.md) or wait. A commander who distrusts a report the player knows to be true may reasonably refuse to march.

An officer might accept a dangerous order out of loyalty and refuse a similar one after seeing how the ruler treated the survivors. Their [personal values](hero-identity.md), [ties](social-context.md), [beliefs](information-and-beliefs.md) and [authority](authority-and-delegation.md) all matter.

See [hero agency](../architecture/hero-agency/README.md) for the proposed decision cycle and [pressures and judgment](../architecture/hero-agency/pressures-and-judgment.md) for how a growing concern can lead to action or restraint.

## A choice belongs to its time

An officer in 190 cannot anticipate a betrayal solely because it appears
in a biography covering 198. The same officer may grow suspicious after
intercepting a letter in this campaign. The difference should be visible
in the decision trace and discoverable in play if the officer shares it.
