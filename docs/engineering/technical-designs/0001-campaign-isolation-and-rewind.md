# Campaign persistence and rewind implementation

[Campaign continuity requirements](../../../openspec/specs/campaign-continuity/spec.md) · [Sidecar decision](../adr/0001-local-kotlin-sidecar.md) · [Release scope](../../architecture/feature-map.md)

## Identity and storage

Server 1.3.0 keeps its Room database outside the game save directory. See the [server guide](https://github.com/hvtk-lab/hero-ai-server/blob/main/README.md) for the default and overrides. A player ID alone collided across runs in earlier prototypes.

[World capture](https://github.com/hvtk-lab/game-bridge/blob/v1.4.1/src/Hvtk.Bridge.Plugin/Interop/World/WorldInterop.cs) builds a campaign reference from the player and scenario. Missing player ID, scenario ID or birth year blocks this capture. [The server](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/domain/campaign/CampaignKeyHasher.kt) derives a deterministic SHA-256 key from player ID, scenario ID, player name, birth year and optional branch. Save slots with identical inputs share a partition. The optional wire field alone does not imply a player-facing branch selector.

## Session transaction

1. [Session sync](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/service/SessionService.kt) checks the session generation. The replay and conflict checks run before the campaign cursor comparison. A stale epoch cannot trigger a rewind.
2. Compare the incoming `GameDate.gameDay` with the campaign cursor. A strictly earlier day triggers rewind. A same-day reload alone cannot distinguish two different moments that day.
3. Revert future memories, pair snapshots, outgoing baselines, commands, choices and special relations in the campaign. Reopen earlier commands applied later, choices resolved later and applicable relations ended later. Clamp the social and decay cursors and persist the campaign update in the same transaction.
4. [Active history](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/main/kotlin/io/github/hvtklab/heroai/server/infra/database/dao/MemoryDao.kt) filters by campaign and excludes reverted rows, including full-text searches. The memory cutoff uses `COALESCE(recorded_game_day, game_day)`. See the [delayed observation scenario](../../../openspec/specs/campaign-continuity/spec.md#scenario-delayed-observation).

## Verification

- [Identity tests](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/test/kotlin/io/github/hvtklab/heroai/server/domain/campaign/CampaignKeyHasherTest.kt) cover repeatability, scenarios and custom heroes.
- [Database tests](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/CampaignIsolationAndRewindTest.kt) cover participants, campaign isolation and full-text search.
- [Bridge timeline tests](https://github.com/hvtk-lab/hero-ai-server/blob/v1.3.0/src/test/kotlin/io/github/hvtklab/heroai/server/service/BridgeTimelineTest.kt) cover replay, command reopening and migrations. Also run `RelationshipRewindTest` and `SpecialRelationReconcilerTest`.

Retention of reverted rows is a separate storage decision. The proposed [agency model](../../architecture/hero-agency/decisions-and-consequences.md#restore-the-right-history) extends this reasoning to future beliefs and plans.
