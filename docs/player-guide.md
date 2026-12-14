# Heroes Have Souls · Player guide

**v1.1.0** · Press **Alt+U** in a campaign to look up an officer or read the **Journal**.

Try following two officers in the same city. Check their relationship today, spend a few weeks traveling, then open the Journal. Who paid a visit? Did they part on good terms?

Open a question for the rules and a quick experiment. Expand **Technical details** inside it for the code and a way to check the result. See the [Feature Map](architecture/feature-map.md) for the full system.

<details>
<summary><strong>01 · How do I know my campaign is connected?</strong></summary>

1. Follow the [TKUIKit installation guide](https://steamcommunity.com/sharedfiles/filedetails/?id=3815704903) to set up the loader.
2. Subscribe to [Heroes Have Souls](https://steamcommunity.com/sharedfiles/filedetails/?id=3855394991), enable both mods and restart the game.
3. Load a campaign and press **Alt+U**. Search for an officer you know and select their name.

The mod starts automatically. You can close the window and keep playing while officers meet.

**Try it yourself.** Load a save and look up a familiar officer. Open the Journal and refresh it to check that you can also reach campaign history.

<details>
<summary>Technical details</summary>

- **API** `GET /ready`, then `POST /api/v1/session/sync`. Inspect `GET /api/v1/status` separately.
- **Processing** Sidecar.Host starts or reuses the local server. `BridgeConnection.Pump` syncs the campaign through `SessionService.syncSession`.
- **Verify** Check the application identity and protocol first. After loading, confirm that the active campaign matches the save. Readiness alone only confirms that the service can respond.
- **Source** [BridgeConnection](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeConnection.cs) | [SessionService](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt) | [Feature Map](architecture/feature-map.md#one-trip-through-the-system)

</details>

</details>

<details>
<summary><strong>02 · I spent 17 days on the road. Who met while I was away?</strong></summary>

Officers need someone else in the same province. Sharing a city or serving the same lord improves their chances. Each officer can take part in just one visit per round, so even neighbors may go weeks without meeting.

By default, rounds happen every seven days. If you travel from day 100 to day 117 just after a round, rounds fall on days 107 and 114. Both use the roster at your destination, so a visit can reflect where an officer ended up. The next round is due on day 121.

**Try it yourself.** Start just after a round. Travel for 17 days, refresh the unfiltered Journal and compare the dates. A particular officer may miss both rounds.

<details>
<summary>Technical details</summary>

- **API** `POST /api/v1/events/batch` with `day_tick`.
- **Processing** `SnapshotCapturer` sends the roster. `EventIngestionService.handleDayTick` delegates to `SocialDayTickCoordinator`, which uses `SocialSchedule` to catch up on at most eight rounds.
- **Verify** With day 100 as the last round and a single jump to 117, entries for 107 and 114 were both recorded at 117. In a test campaign, rewinding to 110 should remove both from the active timeline, including the entry dated 107.
- **Source** [SnapshotCapturer](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Capture/SnapshotCapturer.cs) | [EventIngestionService](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt) | [DailySocialProcessor](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/interaction/DailySocialProcessor.kt) | [Feature Map](architecture/feature-map.md#one-trip-through-the-system)

</details>

</details>

<details>
<summary><strong>03 · Can close friends drift apart?</strong></summary>

Yes. A visit can bring officers closer or end in an argument. For ordinary friendships, the mod counts **100** points as acquaintance, **300** as friend and **600** as close friend. An argument alone doesn't make two officers rivals.

After more than 372 days without contact, monthly checks can start reducing positive scores. Spouses, sworn siblings, parents, children and siblings are exempt. Lovers and rivals keep their special status when ordinary friendship levels change.

**Try it yourself.** Follow an ordinary friendship just above 600 points. Check the Journal for later visits before attributing a drop to time apart.

<details>
<summary>Technical details</summary>

- **API** `POST /api/v1/events/batch` with `day_tick`.
- **Processing** `MonthlyDecayProcessor` checks inactivity when the month changes. `FriendshipStageUpdater` reclassifies ordinary friendships.
- **Verify** Compare 600 and 599 points. The stages are close friend and friend. Repeat with a sworn pair and confirm that the special bond survives.
- **Source** [MonthlyDecayProcessor](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/decay/MonthlyDecayProcessor.kt) | [FriendshipStageUpdater](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/friendship/FriendshipStageUpdater.kt) | [Feature Map](architecture/feature-map.md#rules-that-affect-what-the-player-sees)

</details>

</details>

<details>
<summary><strong>04 · Will fighting beside an officer bring us closer?</strong></summary>

Yes. Officers who fight together—whether in a tactical battle or an auto-resolved / AI-only battle on the world map—build trust on both the winning and losing sides. Victory gives a bigger boost.

**Try it yourself.** Note a companion's scores before a battle (or watch an AI battle finish on the map), then compare the scores and Journal after the result.

<details>
<summary>Technical details</summary>

- **API** `POST /api/v1/events/batch` with `battle_ended`.
- **Processing** `BattleEventCapturer` captures participants from `BattleInterop` for both sides. `EventIngestionService.handleBattleEnded` passes participants to `BattleBondProcessor`. Each pair is counted once.
- **Verify** With three distinct participants, check three pairs. Compare victory and defeat with the same roster.
- **Source** [BattleEventCapturer](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Capture/BattleEventCapturer.cs) | [EventIngestionService](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt) | [BattleBondProcessor](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/battle/BattleBondProcessor.kt) | [Feature Map](architecture/feature-map.md#rules-that-affect-what-the-player-sees)

</details>

</details>

<details>
<summary><strong>05 · Why are we still close friends at 1,000 points?</strong></summary>

The mod checks possible proposals each month. Effective relationship points and compatibility are separate requirements. For example, a pair with 1,000 points and 18 compatibility clears the score requirements for an oath but falls short of the 20 needed for marriage.

| Proposal | Minimum effective points | Minimum compatibility |
| --- | ---: | ---: |
| Confession | 600 | 14 |
| Marriage | 1,000 | 20 |
| Sworn siblings | 1,000 | 16 |

Both officers must be present and eligible. Blood relatives, pairs already married or sworn to each other, and pairs still waiting after an earlier proposal are excluded.

- **Romance** gets checked first. The game must identify the officers as opposite genders. Known ages must be at least 18. By default, the age gap can be up to 15 years when both ages are known. Existing partners also matter. A couple can qualify for marriage without a prior confession.
- **Oaths** require ages of at least 16 when known. An NPC who already has three sworn siblings has reached the default limit.

Meeting every requirement still leaves room for chance. When an officer approaches you, you choose how to answer.

**Try it yourself.** Compare two close friends at 600 points and 1,000 points. The first pair falls below the oath threshold. For the second, check existing bonds and the sibling limit before the next month.

<details>
<summary>Technical details</summary>

- **API** `POST /api/v1/events/batch` with `day_tick`. A response uses `player_decision` on the same endpoint.
- **Processing** `MonthlyMajorEventsProcessor` evaluates romance before `tryEvaluateSwornBrotherhood`. A player prompt waits for `SocialSession.SubmitChoice`, then `PlayerDecisionProcessor` handles the answer.
- **Verify** Isolate the oath checks with an otherwise eligible pair. Compare compatibility 15 and 16 at 1,000 effective points. Check eligibility separately from whether a prompt appears.
- **Source** [MonthlyMajorEventsProcessor](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MonthlyMajorEventsProcessor.kt) | [SocialSession](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Lifecycle/SocialSession.cs) | [PlayerDecisionProcessor](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/PlayerDecisionProcessor.kt) | [Feature Map](architecture/feature-map.md#monthly-eligibility)

</details>

</details>

<details>
<summary><strong>06 · Where do my scores and family history come from?</strong></summary>

Lookup shows live scores with your character. The Journal records past events, so its latest entry may predate the scores you see.

Press **Alt+U**, open **Journal** and select the family filter. Switch to the faction filter to follow a lord's officers instead. After advancing time, press **Refresh** to see new entries.

Use the language button to switch between English, 简体中文, 繁體中文, 日本語, 한국어 and Tiếng Việt. You can leave the game's language alone. For example, with Vietnamese names, try searching for `Lo Tuc` to find Lỗ Túc.

**Try it yourself.** Pause and compare all four scores with the character screen. Find a visit in the Journal, then try the family and faction filters for one participant.

<details>
<summary>Technical details</summary>

- **API** `GET /api/v1/social/journal` for all officers or one officer. `POST /api/v1/social/journal` for a group of participant IDs.
- **Processing** `SocialSession.ReadMetrics` calls `BondInterop.ReadMetrics` in game. `SocialSession.ReadJournal` calls `BridgeConnection.ReadJournal` with the campaign and session epoch.
- **Verify** Compare scores at the same instant. Confirm the group request contains the intended IDs and that clearing the filter restores the full list.
- **Source** [SocialSession](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Lifecycle/SocialSession.cs) | [BridgeConnection](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeConnection.cs) | [BridgeHttpClient](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeHttpClient.cs) | [Feature Map](architecture/feature-map.md#http-and-game-boundaries)

</details>

</details>

<details>
<summary><strong>07 · How can I get more visits or fewer arguments?</strong></summary>

Open **F10 → Heroes Have Souls** in TKManager. Changes apply to upcoming rounds and carry over to other campaigns.

| Setting | Default | What to change |
| --- | ---: | --- |
| `InteractionsPerHeroPerYear` | 15 | Raise this for more visits on average. Choose 6–30. |
| `SocialIntervalDays` | 7 | Choose 3–30 days between rounds. Shorter intervals spread the yearly target across more rounds. |
| `ConflictLevel` | 2 | Choose 1 for fewer arguments, 2 for normal or 3 for more. |
| `MaxSwornSiblings` | 3 | Allow 1–10 sworn siblings per NPC. |
| `MaxRomanceAgeGap` | 15 | Allow a gap of 5–50 years for romance and marriage. |
| `AnnualDecayRatePercent` | 5 | Choose 0–20% yearly loss after prolonged inactivity. Set 0 to stop decay. |

**Try it yourself.** Try 20 yearly interactions and conflict level 1. Keep the seven-day interval and compare several rounds. Restore your previous settings afterward.

<details>
<summary>Technical details</summary>

- **API** `PUT /api/v1/social/settings` sends changes. Use `GET /api/v1/social/settings` to inspect them.
- **Processing** `SimulationSettingsBinder` persists preferences in BepInEx. `BridgeConnection.SyncSettings` sends them before simulation batches and on reconnect. `SocialSettingsStore` keeps them in memory.
- **Verify** Set a three-day interval in a test campaign. From a fresh round, advance six days and check for two scheduled rounds. After restarting and reconnecting, read the settings again.
- **Source** [SimulationSettingsBinder](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Lifecycle/SimulationSettingsBinder.cs) | [BridgeConnection](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeConnection.cs) | [SocialSettings](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/settings/SocialSettings.kt) | [Feature Map](architecture/feature-map.md#http-and-game-boundaries)

</details>

</details>

<details>
<summary><strong>08 · Why does the character screen disagree with the Journal?</strong></summary>

- A confession can make two officers lovers in the mod while the game's character screen still shows friendship. The mod writes oaths and marriages to the game's relationship records. It tracks lover status separately.
- Busy officers and officers on the march can still appear in visits.
- After a long time skip, the mod catches up on at most eight rounds using the officers and locations at the end of the trip.
- You may see a rival choice. Marking a crush and challenging a rival to a three-round duel are unavailable in this version.

**Try it yourself.** After accepting an oath, check the relationship in the game. Compare that with a confession, where the Journal may be your only record of the change.

<details>
<summary>Technical details</summary>

- **API** `GET /api/v1/commands` retrieves pending work. `POST /api/v1/commands/ack` confirms applied commands.
- **Processing** `BridgeConnection.Pump` updates `WorldSession`. The plugin handles score adjustments, bond changes and notifications. Player choices wait for a response.
- **Verify** Check that `ApplyMetrics` targets a player and an NPC. Only `SWORN_SIBLING` and `SPOUSE` reach the native bond writer in `ApplyRelation`. On an acknowledgement retry, check that scores change only once.
- **Source** [BridgeConnection](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeConnection.cs) | [WorldSession](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/WorldSession.cs) | [CommandExecutor](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Commands/CommandExecutor.cs) | [CommandQueueService](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/CommandQueueService.kt) | [Feature Map](architecture/feature-map.md#http-and-game-boundaries)

</details>

</details>

<details>
<summary><strong>09 · What if Alt+U does nothing or the Journal is empty?</strong></summary>

**Alt+U does nothing.** Check that TKUIKit and Heroes Have Souls are enabled, restart the game completely, then load a campaign before trying again.

**The Journal looks empty.** Clear the filters, let a full round pass and refresh. If you loaded an earlier save, events from the abandoned future can disappear.

**How do I update or remove the mod?** Close the game before updating or removing it. If you disable the mod in game, restart for the change to take full effect.

**Still stuck?** On the [Workshop page](https://steamcommunity.com/sharedfiles/filedetails/?id=3855394991), include your game language, what you tried, what happened and the relevant lines from `BepInEx/LogOutput.log`. Remove personal information before posting.

**Try it yourself.** Check lookup and Journal separately. If names appear but refresh fails, mention that distinction in your report.

<details>
<summary>Technical details</summary>

- **API** Compare `GET /ready`, `GET /api/v1/status` and `GET /api/v1/social/journal` for the synced session.
- **Processing** `SocialSession.CanPresent` checks whether the window can appear. The Journal also needs an active session and a successful server request.
- **Verify** Distinguish a successful empty result from a failed request. After loading an earlier save, confirm the session belongs to that campaign before comparing dates.
- **Source** [SocialSession](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Lifecycle/SocialSession.cs) | [BridgeConnection](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeConnection.cs) | [SessionService](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt) | [Feature Map](architecture/feature-map.md#verification-paths)

</details>

</details>
