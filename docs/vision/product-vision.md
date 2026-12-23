# Heroes Have Souls — Product Vision

Every hero, including the player, experiences the Three Kingdoms from
one person's perspective. A campaign unfolds through the choices of many
people, including those outside the player's sight. What one person
remembers as an act of loyalty, another may remember as a betrayal.

Our long-term aim is to make the range of actions available to the player
progressively available to NPCs. For each player action, ask what an NPC
would need to know, why they might want to act, and whose authority or
consent they would need.

Ask the reverse question too. If an NPC in this office would have to wait
for a report, earn someone's trust or seek permission, what gives the
player access to that information or power? The player decides what their
hero values. Other people decide how to respond.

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

- [Player experience](player-experience.md) explores freedom of choice
  under the same social and informational limits that shape NPC decisions.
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
- [AI-assisted simulation](ai-assisted-simulation.md) explores how optional
  language models could help heroes interpret events and express themselves.

Recruitment, faction politics, military planning, diplomacy, and
administration are possible future applications. These examples describe
direction. They do not promise support for any particular game action.

## Boundaries

The game determines which changes have taken effect. The server owns
simulated intentions, experiences, and proposals. The bridge observes
the game and executes supported actions through verified native paths.
Preserve saves, test invariants deterministically, and keep decisions
explainable and replayable. Gameplay must work offline without an API
key or a local language model.
