# Native game integration

The [strategic vision](strategic-automation.md) sets the destination.
Observation comes first so we can tell which decisions to take over,
which mechanics to reuse and whether the game accepted the result.

## One decision at a time

Consider an officer transfer. Identify who requested it, who selected the
officer, when resources were committed and what survives a reload. Observe
what happens when the player intervenes or a historical event moves the
same officer. If the source of a move is unclear, leave its motive unknown.

Compare a proposed alternative with the native choice before issuing orders.
When taking over a decision, ensure only one planner can dispatch it. Avoid
having the mod send an officer back every time the game moves them away.
During a handover, account for work already in flight and check the result
before retrying. If control cannot be isolated safely, leave that action
under native control until the integration is understood.

## When the game models only part of a hero's life

Check each decision and its effects separately. For example, a family
may own land while the finances of an individual officer remain unknown.
Observe who makes a purchase, who pays, who holds the plot and what
survives a reload. An unreadable balance tells us nothing about whether
the game tracks it. See [family holdings and personal funds](../research/references/README.md#family-holdings-and-personal-funds).

Let the game own the changes it already applies. The server can model
why a hero wants an estate and compare possible purchases with observed
choices before taking over a decision. Add a separate simulation only for
a verified gap. Keep hypothetical savings separate from spendable game
funds. Reconcile the outcome before crediting income or charging a cost.

Recheck these boundaries when the game changes. If a new build starts
handling a previously simulated effect, pause the overlapping behavior.
Compare existing saves, settle pending actions and verify the native
result after reload before retiring the duplicate logic. Preserve the
hero's history without replaying old payments or relationship changes.

## Boundaries

| Area | Direction |
|---|---|
| Campaign map | Replace automated decisions for supported activities across all factions. Reuse game rules and verified execution paths. |
| Manual play | Preserve native controls and respect the player's [delegation choices](authority-and-delegation.md). |
| Battles | Choose objectives, forces and supplies before engagement. Leave tactical AI, combat mechanics and battle resolution to the game. |
| Difficulty | Let native presets and custom settings determine resource advantages. Use the same decision logic at every difficulty, adapting to actual resources. Never add a second economic bonus. |
| Information | Retain native strategic visibility for the player. Model private motives and limits on [NPC intelligence](information-and-beliefs.md). |

## When history and the save diverge

Treat the game's portrayal and reviewed historical sources as starting
material. Let the campaign determine whom a hero trusts or betrays.
Respect the player's native Major Event choices. If a scripted event
changes a ruler, faction membership or city owner, observe the confirmed outcome
and revisit affected plans. Avoid forcing a historical result a second
time or quietly undoing the event to restore a simulated plan.

## Learning from other projects

Study [the game guide and related projects](../research/references/README.md)
for ideas about individual careers, adviser interactions and campaign planning.
Credit the creators and link the work in the research that uses it. Record
what was learned, what needs testing in this game and any permissions
required before reusing code or assets. Keep build-specific findings near
the integration that depends on them.
