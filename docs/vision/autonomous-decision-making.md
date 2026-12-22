# Autonomous Decision Making

Part of the [product vision](product-vision.md). A hero decides from
their own perspective. Two officers in the same faction can reasonably
reach different conclusions about the same situation.

## What the hero knows

The server may observe a fact that the hero has no way to know. A general
can see the strength of a nearby force, hear a report from an ally, or
remember a battle. Those sources differ in reliability and can go stale.
When adding an observation, explain who can learn it, how, and when.

## How the hero chooses

1. Consider goals, ambitions, personality, relationships, and remembered
   outcomes alongside current knowledge of the faction and the wider world.
2. Identify actions the hero can perform given their office, rank, resources,
   and native rules. A hero who cannot issue an order may still propose it.
3. Weigh acting now, consulting the player, consulting another NPC, or
   waiting. Reassess when a reply or new observation changes the situation.
4. Observe the outcome and update the hero's memory. A failed request may
   change future choices even when the game state stays the same.

Utility scoring is one candidate for comparing alternatives. A decision
trace should let a developer reconstruct which facts the hero knew, which
options were available, and why one was chosen. The scoring algorithm is
open.

## Biography as a starting point

Use the game's character writing first and external history second.
Prepare, review, and version any extracted profiles offline. Biography
can bias initial tendencies. Experiences in the current save can outweigh
them. A hero in 190 cannot know about a betrayal recorded in 198.
