# Heroes Have Souls · Feature map

Use the tag that matches the player's package. This page covers selected releases. For any other build, read its `release/inputs.json` before following source links.

## Capability coverage

Each row marks either a design guarantee or a code path in Workshop 1.4.1 with corresponding server tests. Tagged evidence supports the named behavior only. It cannot certify every scenario in the linked spec or the outcome of a live game command.

| Feature | Specification | Status | Evidence |
|---|---|---|---|
| Autonomous decisions | [hero-agency](specs/hero-agency/spec.md) | Design | No delivery claim |
| Session restore and rewind | [campaign-continuity](specs/campaign-continuity/spec.md) | Tagged | [Source](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt) · [Tests](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/BridgeTimelineTest.kt) |
| Directed observations | [native-social-observations](specs/native-social-observations/spec.md) | Tagged | [Source](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeOutgoingReconciler.kt) · [Tests](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/NativeOutgoingReconcilerTest.kt) |
| Special roles | [native-social-observations](specs/native-social-observations/spec.md) | Tagged | [Source](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SpecialRelationReconciler.kt) · [Tests](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/SpecialRelationReconcilerTest.kt) |

## Workshop 1.4.1

The [package lock](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/release/inputs.json) pairs [bridge 1.4.1](https://github.com/hvtk-lab/game-bridge/tree/v1.4.1) with [server 1.3.0](https://github.com/hvtk-lab/hero-ai-server/tree/v1.3.0) and [contract 2.2.0](https://github.com/hvtk-lab/hero-ai-contract/tree/v2.2.0). These are tagged code paths. Native outcomes still require observation.

| Question | Evidence at this baseline |
|---|---|
| Why might F10 show the mod while the panel stays closed? | [Hook registration](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/World/GameVersionInterop.cs) depends on [verified game inputs](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/Runtime/GameVersionCheck.cs). Check the warning before attributing a cause. |
| Where do directed observations go? | [Capture](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/World/HeroInterop.cs) → [role history](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SpecialRelationReconciler.kt) and [outgoing baselines](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/NativeOutgoingReconciler.kt). See [snapshot mapping](../docs/engineering/technical-designs/0002-native-social-snapshots.md). |
| What survives an earlier save? | [Session transaction](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt) and [timeline tests](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/BridgeTimelineTest.kt). See [campaign continuity](specs/campaign-continuity/spec.md). |
| Is the proposed challenge playable? | The [rival decision handler](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/rivalry/LoveRivalDecisionHandler.kt) includes a rejection option. The [timed challenge](../docs/vision/social-simulation.md#challenges-and-disputes) is an idea for later. |
| How do battles affect memories? | [Battle processing](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/battle/BattleBondProcessor.kt) produces one memory across participating sides and calculates bond changes among comrades on the same side. |

## Historical walkthrough · Workshop 1.1.0

All sections below concern [1.1.0 inputs](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/release/inputs.json). Formulas, source paths and defaults may differ in later packages.

| Release | Responsibility |
| --- | --- |
| [Game Bridge a36d955](https://github.com/hvtk-lab/game-bridge/tree/v1.1.0) | Capture on the game thread, send events in the background, apply supported changes in game, display choices and manage the local process |
| [Server 0a7fbb2](https://github.com/hvtk-lab/hero-ai-server/tree/v1.1.0) | Decide outcomes, store the timeline in Room and queue commands |
| [Contract 92b52e3](https://github.com/hvtk-lab/hero-ai-contract/tree/v1.0.0) | Shared Kotlin types and [wire examples](../fixtures/v1). Readiness and simulation settings also require comparing the two implementations directly. |

### Find a feature

| Player action or question | Start here | Follow through |
| --- | --- | --- |
| Enable the mod or restart the game | [Host supervisor](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sidecar/SidecarSupervisor.cs) | [Readiness probe](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sidecar/SidecarReadiness.cs) → [Server startup](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/HeroAiApplication.kt) |
| Load an earlier save | [BridgeConnection.Pump](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeConnection.cs) | [SessionService.syncSession](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt) → timeline rollback |
| Travel or train for several days | [SnapshotCapturer](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Capture/SnapshotCapturer.cs) | [EventIngestionService.handleDayTick](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/EventIngestionService.kt) → [SocialDayTickCoordinator](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/SocialDayTickCoordinator.kt) → [weekly rounds](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/interaction/DailySocialProcessor.kt) |
| Why did two officers argue? | [Pair selection and conflict rolls](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/interaction/DailySocialProcessor.kt) | [Compatibility](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/compatibility/CompatibilityCalculator.kt) → [friendship stages](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/friendship/FriendshipStageUpdater.kt) |
| Fight together | [Battle hooks](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Interop/GameVersionInterop.cs) & [BattleEventCapturer](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Capture/BattleEventCapturer.cs) | [BattleBondProcessor](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/battle/BattleBondProcessor.kt) → handleBattleEnded |
| Why did a bond weaken? | [Monthly decay](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/decay/MonthlyDecayProcessor.kt) | Metric drops → friendship stage check |
| Why no oath, confession or wedding? | [Monthly candidates](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MonthlyMajorEventsProcessor.kt) | [Eligibility gates](#monthly-eligibility) → NPC outcome or player prompt |
| Answer a proposal or rival choice | [SocialSession.SubmitChoice](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Lifecycle/SocialSession.cs) | [Decision rules](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/PlayerDecisionProcessor.kt) → handlePlayerDecision |
| Look up an officer or filter the Journal | [Social UI](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Social.UI/Plugin.cs) | [Native scores](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Interop/BondInterop.cs) and [Server history](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SocialOverviewService.kt) |
| Adjust simulation in F10 | [SimulationSettingsBinder](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Lifecycle/SimulationSettingsBinder.cs) | [BridgeConnection.SyncSettings](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeConnection.cs) → [SocialSettingsStore](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/settings/SocialSettings.kt) |

### One trip through the system

1. Host starts the bundled Server or reuses a compatible process. It manages only its own child, with up to three crash retries after 2, 5 and 15 seconds. Room opens before HTTP listens on loopback. Bridge checks application, ready status and protocol 1 independently of release version.
2. Session sync selects a [campaign key](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/campaign/CampaignKeyHasher.kt) from player ID, scenario ID, player name, birth year and optional branch. The session epoch identifies a connection generation. Batch sequence protects against retrying an accepted event batch.
3. Bridge sends a roster snapshot. Server ingests the batch transactionally. The day handler seeds [historical relationships](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/seeding/HistoricalRelationSeeder.kt) when needed and reconciles [native player bonds](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/social/seeding/NativePlayerBonds.kt). A pending player metric adjustment defers reconciliation for that pair to avoid double counting.
4. The scheduler runs due rounds using one settings snapshot. With a cursor at day 100 and a jump to 117, the Journal shows days 107 and 114. The next round is due on 121. At most the latest eight rounds run, using the destination roster. Earlier excess rounds are skipped.
5. Server saves the final pair state and queues commands at day 117. [Journal rows](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/entity/MemoryEntity.kt) retain the simulated day and, for backdated entries, the observation day. [Rewinding](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/MemoryDao.kt) to 110 removes both entries from the active timeline. Commands created after the cutoff are reverted. Earlier commands applied after the cutoff can reopen.
6. When the month advances, decay and major events run once after catch-up. Bridge polls commands, applies supported effects and acknowledges them. A pending choice waits for the optional UI and returns as a player decision.

### Rules that affect what the player sees

**Meetings.** A province needs at least two officers with province IDs. Same city and faction increase selection weight. Each officer participates at most once per round. The pair quota rounds eligible count × yearly target × interval / 720 and clamps it between one and half the eligible count. At defaults, 300 eligible officers yield 44 target pairs per round. The yearly target is an average. Marching or busy officers can still appear ([HVTK-35](https://linear.app/neronguyen/issue/HVTK-35)).

**Battles.** Each unordered pair among captured participants on a side receives a result-dependent change (victory gives stronger gains; both winning and losing sides are tracked). Capture covers tactical battles and world-map battles resolved automatically or fought entirely by AI. Repeated observations of the same battle, date and side count once.

**Friendship and decay.** Ordinary stages start at 100 for acquaintance, 300 for friend and 600 for close friend. A higher score alone cannot create an oath. Monthly decay requires a positive last interaction day and more than 372 days of inactivity. Each positive metric loses at least one point when decay applies. Spouses, sworn siblings, parents, children and siblings are exempt. Lovers and rivals are outside ordinary friendship reclassification.

#### Monthly eligibility

The initial pool requires at least 600 total points, an eligible stage and an expired cooldown. Both officers must be present. Blood relatives and existing native sworn or spouse pairs are excluded. Romance is evaluated before an oath. These gates are necessary, not promises of an event.

| Path | Minimum effective points | Minimum compatibility | Further checks |
| --- | ---: | ---: | --- |
| Confession | 600 | 14 | Known opposite genders, age at least 18 when known, age gap when both known, partner checks |
| Marriage | 1,000 | 20 | Romance checks apply. A qualifying pair can reach this branch directly. Existing lovers take this branch and still need both thresholds. |
| Sworn siblings | 1,000 | 16 | Minimum age 16 when known, NPC sibling cap and existing ties |

The existing rival prompt uses simulation state. Manual crush marking and three-round rival duels are outside v1.0.0.

### HTTP and game boundaries

Paths below are relative to `http://127.0.0.1:18420` by default. Compare [Ktor registration](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/api/config/ServerModule.kt), [C# HTTP calls](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Sync/BridgeHttpClient.cs) and [wire discriminators](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Core/Wire/Wire.cs).

| HTTP | Owner and purpose |
| --- | --- |
| GET /ready | [Identity](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/api/route/ReadinessRoutes.kt) before campaign sync |
| GET /api/v1/status | [Status](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/api/route/StatusRoutes.kt) including the active campaign when available |
| POST /api/v1/session/sync | [Session](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/api/route/SessionRoutes.kt) establishes campaign and epoch |
| POST /api/v1/events/batch | [Events](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/api/route/EventRoutes.kt) accepts `day_tick`, `battle_ended`, `player_decision` |
| GET /api/v1/commands | [Queue](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/api/route/CommandRoutes.kt) returns unacknowledged work |
| POST /api/v1/commands/ack | [Acknowledgement](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/CommandQueueService.kt) records applied commands |
| GET /api/v1/social/overview | [Overview](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/main/kotlin/io/github/hvtklab/heroai/server/api/route/SocialRoutes.kt) reads active campaign state |
| GET /api/v1/social/journal | Campaign and epoch with optional single hero |
| POST /api/v1/social/journal | Participant list for group filters such as faction or family |
| GET /api/v1/social/settings | Read the current process-wide simulation settings |
| PUT /api/v1/social/settings | Normalize and replace the in-memory settings |

**Native writes.** In [CommandExecutor](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/src/Hvtk.Bridge.Plugin/Commands/CommandExecutor.cs), `adjust_relation_metrics` requires a player–NPC pair. Only `SWORN_SIBLING` and `SPOUSE` invoke the native bond writer for `set_relation`. Other stages, including `LOVER`, can exist in the simulation without a corresponding native write. `show_notification` displays a message. `prompt_player_choice` waits for a response.

**Settings.** Bridge persists preferences in BepInEx configuration across campaigns. Defaults are 15 interactions/year, 7 days/round, 3 sworn siblings per NPC, a 15-year romance gap, 5% annual decay and normal conflicts. Zero disables decay. F10 levels 1/2/3 map to LOW/NORMAL/HIGH. Bridge sends updates before simulation batches and on reconnect. A settings 404 leaves the older server on its defaults.

### Verification paths

| Risk | Existing automated coverage |
| --- | --- |
| Startup and lost connections | [Supervisor](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/tests/Hvtk.Bridge.Tests/Sidecar/SidecarSupervisorTests.cs), [connection retries and settings](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/tests/Hvtk.Bridge.Tests/Sync/ConnectionTests.cs) |
| Scheduling and rewind | [Event to command](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/EventToCommandFlowTest.kt), [timeline and migration](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/BridgeTimelineTest.kt) |
| Rules and decisions | [Decay](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/decay/MonthlyDecayProcessorTest.kt), [battle](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/battle/BattleBondProcessorTest.kt), [major events](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/test/kotlin/io/github/hvtklab/heroai/server/domain/social/feature/milestone/MonthlyMajorEventsProcessorTest.kt), [decision flow](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/MajorEventsAndDecisionFlowTest.kt) |
| HTTP and payload drift | [Server routes](https://github.com/hvtk-lab/hero-ai-server/blob/v1.1.0/src/test/kotlin/io/github/hvtklab/heroai/server/api/route/ServerRoutesTest.kt), [Bridge wire](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/tests/Hvtk.Bridge.Tests/Wire/WireTests.cs) |
| Architecture boundaries | [Bridge Roslyn rules](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/tests/Hvtk.Bridge.Tests/Architecture/BridgeArchitectureTests.cs), [Project dependencies](https://github.com/hvtk-lab/game-bridge/blob/v1.1.0/tests/Hvtk.Bridge.Tests/Architecture/ProjectDependencyTests.cs) |

Manual release check: open a known campaign, compare Alt+U scores with native details at the same instant, filter the Journal by faction and family, then change the interval in F10 and check the next scheduled rounds. Automated tests cannot establish actual TKManager rendering or native game writes.
