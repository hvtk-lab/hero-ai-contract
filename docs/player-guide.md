# Heroes Have Souls · Player guide

**v1.0.0** · Press **Alt+U** in a campaign to look up an officer or read the **Journal**.

Try following two officers in the same city. Check their relationship today, spend a few weeks traveling, then open the Journal. Who paid a visit? Did they part on good terms?

<details>
<summary><strong>Getting started</strong> — How do I open the mod?</summary>

1. Follow the [TKUIKit installation guide](https://steamcommunity.com/sharedfiles/filedetails/?id=3815704903) to set up the loader.
2. Subscribe to [Heroes Have Souls](https://steamcommunity.com/sharedfiles/filedetails/?id=3855394991), enable both mods and restart the game.
3. Load a campaign and press **Alt+U**. Search for an officer you know and select their name.

The mod starts automatically. You can close the window and keep playing while officers meet.

</details>

<details>
<summary><strong>Social visits</strong> — Why do some officers meet more often?</summary>

Officers need someone else in the same province. Sharing a city or serving the same lord improves their chances. Each officer can take part in just one visit per round, so even neighbors may go weeks without meeting.

By default, rounds happen every seven days. If you travel from day 100 to day 117 just after a round, look for entries on days 107 and 114. The next round is due on day 121.

</details>

<details>
<summary><strong>Friendships and rivalries</strong> — Can close friends drift apart?</summary>

Yes. A visit can bring officers closer or end in an argument. For ordinary friendships, the mod counts **100** points as acquaintance, **300** as friend and **600** as close friend. An argument alone doesn't make two officers rivals.

After more than 372 days without contact, monthly checks can start reducing positive scores. Spouses, sworn siblings, parents, children and siblings are exempt. Lovers and rivals keep their special status when ordinary friendship levels change.

</details>

<details>
<summary><strong>Battle bonds</strong> — Does fighting together help?</summary>

Yes. Officers who fight together in a tactical battle can build trust. Victory gives a bigger boost. If you want to observe the change, check a companion's scores before and after fighting alongside them. Auto-resolved battles and battles fought entirely by AI don't count.

</details>

<details>
<summary><strong>Oaths, romance and marriage</strong> — We have 1,000 points. Why no proposal?</summary>

The mod checks possible proposals each month. Relationship points and compatibility are separate requirements. For example, a pair with 1,000 points and 18 compatibility clears the score requirements for an oath but falls short of the 20 needed for marriage.

| Proposal | Minimum points | Minimum compatibility |
| --- | ---: | ---: |
| Confession | 600 | 14 |
| Marriage | 1,000 | 20 |
| Sworn siblings | 1,000 | 16 |

Both officers must be present and eligible. Blood relatives, pairs already married or sworn to each other, and pairs still waiting after an earlier proposal are excluded.

- **Romance** gets checked first. The game must identify the officers as opposite genders. Known ages must be at least 18. By default, the age gap can be up to 15 years when both ages are known. Existing partners also matter. A couple can qualify for marriage without a prior confession.
- **Oaths** require ages of at least 16 when known. An NPC who already has three sworn siblings has reached the default limit.

Meeting every requirement still leaves room for chance. When an officer approaches you, you choose how to answer.

</details>

<details>
<summary><strong>Social window and Journal</strong> — How can I follow one family?</summary>

Press **Alt+U**, open **Journal** and select the family filter. Switch to the faction filter to follow a lord's officers instead. After advancing time, press **Refresh** to see new entries.

Use the language button to switch between English, 简体中文, 繁體中文, 日本語, 한국어 and Tiếng Việt. You can leave the game's language alone. For example, with Vietnamese names, try searching for `Lo Tuc` to find Lỗ Túc.

</details>

<details>
<summary><strong>Gameplay settings</strong> — How do I get more visits or fewer arguments?</summary>

Open **F10 → Heroes Have Souls** in TKManager. Settings carry over to other campaigns.

| Setting | Default | What to change |
| --- | ---: | --- |
| `InteractionsPerHeroPerYear` | 15 | Raise this for more visits on average. Choose 6–30. |
| `SocialIntervalDays` | 7 | Choose 3–30 days between rounds. Shorter intervals spread the yearly target across more rounds. |
| `ConflictLevel` | 2 | Choose 1 for fewer arguments, 2 for normal or 3 for more. |
| `MaxSwornSiblings` | 3 | Allow 1–10 sworn siblings per NPC. |
| `MaxRomanceAgeGap` | 15 | Allow a gap of 5–50 years for romance and marriage. |
| `AnnualDecayRatePercent` | 5 | Choose 0–20% yearly loss after prolonged inactivity. Set 0 to stop decay. |

For a livelier but friendlier campaign, try **20 interactions** and **conflict level 1**. Leave the interval at seven days so you can compare the next few rounds.

</details>

<details>
<summary><strong>Known limitations</strong> — Why does the game show something different?</summary>

- A confession can make two officers lovers in the mod while the game's character screen still shows friendship. The mod writes oaths and marriages to the game's relationship records. It tracks lover status separately.
- Busy officers and officers on the march can still appear in visits.
- After a long time skip, the mod catches up on at most eight rounds using the officers and locations at the end of the trip.
- You may see a rival choice. Marking a crush and challenging a rival to a three-round duel are unavailable in this version.

</details>

<details>
<summary><strong>FAQ</strong> — What if the window won't open or the Journal looks empty?</summary>

**Alt+U does nothing.** Check that TKUIKit and Heroes Have Souls are enabled, restart the game completely, then load a campaign before trying again.

**The Journal looks empty.** Clear the filters, let a full round pass and refresh. If you loaded an earlier save, events from the abandoned future can disappear.

**How do I update or remove the mod?** Close the game before updating or removing it. If you disable the mod in game, restart for the change to take full effect.

**Still stuck?** On the [Workshop page](https://steamcommunity.com/sharedfiles/filedetails/?id=3855394991), include your game language, what you tried, what happened and the relevant lines from `BepInEx/LogOutput.log`. Remove personal information before posting.

</details>
