# Information and beliefs

## Information access by domain

Keep the [player's strategic overview and native controls](player-experience.md). Decide how information travels for each kind of activity. The same city can have a widely known ruler, a garrison count available to a few officers and a commander with a private plan. This hybrid approach needs no extra fog of war on the player's map.

**Shared information does not imply shared understanding.** Two advisers receive the same report of 5,000 defenders. One sees a chance to attack. The other suspects a trap. Both can misjudge the risk and [learn the wrong lesson](autonomous-decision-making.md#heroes-can-learn-the-wrong-lesson) afterward. Keep the report, each interpretation and later corrections separate under [D1–D10](../architecture/foundations/knowledge-and-perspective.md).

**Native visibility does not automatically grant in-world knowledge or authority.** The player may see that count before either adviser receives it. The player's character may have grounds to recommend an attack while someone else holds command. Check [the actor's mandate and jurisdiction](../architecture/relationships/jurisdiction-and-delegation.md) and [control of the troops at dispatch](../architecture/relationships/command-and-handover.md) under D125–D148. Even an authorized commander may lack available troops or time to act.

| Information | How a hero might learn it |
|---|---|
| Broad strategic news | Abstract routine news of city ownership or major fronts when the audience and timing are clear. |
| Operational details | For troop counts, garrison commanders or movements, establish who can inspect a roster, observe the force or receive a report. Preserve the date and uncertainty of an estimate. |
| Private matters | Motives, secret orders and personal memories stay with their holders. Others can hear a disclosure or infer a motive from conduct and still be wrong. |

These examples guide design. Verify what the game exposes for each activity before deciding who receives which details and how quickly.

## Follow one report

| Perspective | Example |
|---|---|
| World event | A relief column turns back after a bridge collapses. |
| Observation | A scout sees the column retreat before reaching the river. |
| Report | The scout tells the garrison that help is turning back. |
| Belief | The commander suspects her rival abandoned her deliberately. |
| Rumor | A merchant repeats that the rival has changed sides. |
| Correction | A survivor describes the collapse and names witnesses. |

An honest witness can be wrong. Someone can knowingly pass on a false
claim. Several reports may trace back to one witness. A correction can
reach the commander long after the rumor reaches court.

## Who learns what?

- **Private experience.** A fear, memory or intention stays with its owner.
  Witnesses can interpret outward behavior and draw the wrong conclusion.
- **Personal ties.** Family, friends and confidants can share information
  selectively. Kinship alone cannot reveal a private conversation.
- **Official channels.** Reports travel through people with access and
  responsibility. A commander may delay a report or omit a costly mistake.
- **Public news.** A later simulation could let distance, travel and
  disruption affect when a distant hero learns about an event.

Ask who observed a claim, who relayed it, when it was learned and why the
recipient would trust it. A report can be credible and already out of date.
New evidence can revise a belief while leaving the memory of acting on it
intact. Returning to an earlier save should remove knowledge acquired later.

## What the player sees

Label a rumor as a rumor. A journal can truthfully record that a messenger
made an accusation while the accusation itself remains unverified. Give
players ways to compare sources and seek witnesses. Keep private reasons
and omniscient debugging information out of the character's account.
