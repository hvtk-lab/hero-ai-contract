# Heroes Have Souls — Product Vision

Every hero, including the player, experiences the Three Kingdoms from
one person's perspective. A campaign unfolds through the choices of many
people, including those outside the player's sight. What one person
remembers as an act of loyalty, another may remember as a betrayal.

A full campaign can follow a free traveler, an officer serving a lord or
a ruler. A merchant who prospers through trade and keeps a promise across
enemy lines has a story worth playing even if they never hold office.
NPCs should be able to pursue lives of their own outside faction service.

Our long-term aim is to replace automated decisions across the campaign
map for every faction, including work the player delegates. The same
people who remember a broken promise should decide whom to appoint,
where to send supplies and whether to risk an army to relieve an ally.
The base game keeps control of tactics inside battles.

For each action available to the player, ask what an NPC would need to
know, why they might act and whose authority or consent they would need.
The player keeps the native strategic overview. Their position determines
which decisions they can make for others.
Knowing where every army stands cannot tell a ruler who will answer a
call for help.

## What our values mean in a campaign

Apply the [five shared values](https://github.com/hvtk-lab/.github/blob/main/CONSTITUTION.md#2-core-values) to one incident. A player asks why a trusted officer never came to their aid. Could the officer refuse? Was the order delivered? Did anyone actually leave? Who would know? A private explanation discovered later may tell the player more than an immediate popup. Check which facts the game supplies and which motives the simulation adds.

**Let experience shape the hero.** Two officers with similar abilities may grow into different leaders because one received trust in a crisis and the other remembers an unanswered plea. Remove the player from the incident. Can the people involved still notice the problem, disagree and choose a response they will remember? Follow [autonomous decisions](autonomous-decision-making.md) into [hero development](../architecture/hero-development/README.md).

## History sets the opening conditions

Prioritize the history of this save. Biographies and historical ties can
shape initial expectations. An alliance that never formed in recorded
history can become the foundation of a campaign. A famous oath may never
be sworn. A more historically directed mode is a possible later experiment.

## Three ways to pursue a goal

| Choice | Example |
|---|---|
| Act independently | An officer sends a gift to someone who helped them. |
| Deliberate with the player | An adviser challenges the player's campaign plan and proposes a different route. |
| Deliberate with other NPCs | Two commanders compare reports, disagree over timing, and draft a joint recommendation. |

These choices can combine in any order. An NPC can reconsider, wait, or
abandon a goal. Conversations between NPCs can lead to action without a
player prompt when the participants have the authority to decide.

## One decision, several participants

Imagine Zhuge Liang considering a northern campaign. He consults two
commanders. One reports a shortage of supplies. The other expects an
enemy withdrawal. He revises the plan and recommends a delay to Liu Bei,
played here by the player. Liu Bei asks him to prepare a smaller force.
Zhuge Liang can now carry out the preparations within his mandate.

If Liu Bei is also an NPC, he weighs the proposal himself. If the supply
report never reaches Zhuge Liang, his recommendation may be different.
Both the flow of information and the distribution of authority matter.

## How the pieces fit

- [Player experience](player-experience.md) follows choices on the road,
  in service and in command.
- [Hero identity](hero-identity.md) and [social context](social-context.md)
  explain why personal values, family obligations and public duties can clash.
- [Information and beliefs](information-and-beliefs.md) follows a fact
  from witness to report to the conclusions different listeners draw.
- [Autonomous decision making](autonomous-decision-making.md) connects
  observation, personal judgment, action, and learning.
- [Deliberation](deliberation.md) describes how people exchange information,
  challenge proposals, and decide together.
- [Social simulation](social-simulation.md) is our first application.
  Relationships shape whose advice a hero trusts, and the consequences
  of acting on that advice can change the relationship.
- [Authority and delegation](authority-and-delegation.md) and
  [faction governance](faction-and-governance.md) connect personal choices
  to the way a growing territory is governed.
- [Strategic automation](strategic-automation.md) follows a plan from
  council to campaign. [Native game integration](native-game-integration.md)
  sets the boundaries for taking over decisions safely.
- [AI-assisted simulation](ai-assisted-simulation.md) explores how optional
  language models could help heroes interpret events and express themselves.

## Boundaries

The game determines which changes have taken effect. The server owns
simulated intentions, experiences, proposals and strategic plans. The bridge observes
the game and executes supported actions through verified native paths.
Preserve saves, test invariants deterministically, and keep decisions
explainable and replayable. Gameplay must work offline without an API
key or a local language model.
