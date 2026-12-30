# Social Simulation

Relationships are the first application of the [product vision](product-vision.md).
A hero might independently repay a debt, ask the player whether an ally
can be trusted, or approach that ally directly. What happens next gives
each participant a different experience to remember.

## An oath between two officers

One hero may want to swear an oath while the other still distrusts them.
Use each hero's memories and attitudes to explain their choices. Let each
side decide independently, then distinguish mutual agreement from a bond
confirmed by the game. See [Deliberation](deliberation.md) and the
[personal bond design](../architecture/relationships/personal-bonds.md).

An oath can be personally welcome and politically dangerous. A clan elder
may fear divided loyalties. A commander may ask whether the oath extends
to a future war between factions. Either participant could seek advice,
delay the ceremony or decline without losing respect for the other.
If the player later hears about the refusal, the source of the news
determines how much of that private discussion they can learn.

## Challenges and disputes

**Workshop 1.4.1.** The [released rival choice](../../openspec/feature-map.md#workshop-141) lets the player reject a qualifying suitor. The [milestone rules](../../openspec/specs/relationship-milestones/spec.md#requirement-handle-rivals) apply a cooldown and record the decision.

**Proposed experience.** The challenge below is a design example. Check [native eligibility and limits](native-game-integration.md) before offering it.

Heroes may spar to learn, defend a reputation or contest a rival's proposal.
A clan might nominate a representative for a duel, debate or military exercise.
Who agreed to compete, what did they stake and who witnessed the result?
Let the game resolve playable encounters. Verify each route before assuming
NPCs can start and finish it independently.

In a romantic rivalry, victory should weigh heavily in the recipient's
decision. They can still accept the original proposal, decline it or ask for
time. Marking someone expresses interest. It grants no veto. Winning alone
cannot dissolve an existing bond or establish a new one. A public challenge
might earn admiration for skill and resentment at the intrusion.

Tell the player who won, what the recipient decided and which relationship
changes actually took effect. Apply the same distinction when the player
receives a proposal or two NPCs compete without the player.

### Deferred example for [#32](https://github.com/hvtk-lab/hero-ai-contract/issues/32)

Imagine hearing that a proposal has already been accepted. Show who proposed to whom, even when the person the player marked took the initiative. Stepping aside leaves that answer intact without a second roll. Any future close-friend alert should consider the relationship path and stage. A high level alone could describe kinship or an oath.

Choosing a challenge could open a 60-day journey while the world keeps moving. An explicit quick simulation offers a separate route. Never silently substitute it for a playable contest. The person being courted might prefer debate to a duel. The journal could distinguish attendance, who won, each person's reply and what the game confirmed. Timing, alert settings, formats, rewards and native support remain open. See the [agency stress test](../architecture/hero-agency/decisions-and-consequences.md#stress-test--a-rival-challenge).

## How relationships influence decisions

Imagine a commander receiving a request for reinforcements from a rival.
She respects his judgment in battle but doubts he will repay a favor.
She might send scouts first, ask their lord to guarantee support, or
march immediately if the danger outweighs her doubts.

## How shared experiences change relationships

She marches and saves his flank, but arrives later than he expected.
She remembers risking her troops for a rival. He remembers waiting
without knowing whether help would come. Each account can shape their
next encounter, and learning why she was delayed may change his mind.

## How social consequences emerge over time

Months later, he may volunteer to cover her retreat. Repeated cooperation
could turn rivalry into trust and eventually make an oath plausible.
If he refuses instead, she may seek another ally. A third officer who
hears only about the refusal may draw a different lesson. The history
of the campaign depends on who acted, who learned of it, and what each
person understood.
