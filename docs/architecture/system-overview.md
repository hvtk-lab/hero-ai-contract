# Hero AI system overview

[Release evidence](../../openspec/feature-map.md) · [Proposed domain model](domain-overview.md) · [Requirements and implementation](../README.md#requirements-and-implementation)

## Runtime boundaries

The Windows package runs the game bridge and a local server. The companion dashboard is a separate client. Dotted connections show build dependencies and the optional developer route.

```mermaid
flowchart LR
    N["Native game"] <--> B["game-bridge · Social UI, interop and host"]
    B -->|Session, events, polling and replies| S["hero-ai-server · loopback HTTP"]
    S -->|Responses and queued commands| B
    S <--> M["Campaign database"]
    D["game-companion · dashboard"] -->|Social overview| S
    T["Desktop Command Playground"] -.->|Dev builds only| B
    C["hero-ai-contract"] -.->|Fixtures| B
    C -.->|Kotlin models| S
    C -.->|Kotlin models| D
```

| Component | Responsibility | Check first |
|---|---|---|
| [game-bridge](https://github.com/hvtk-lab/game-bridge) | The Social UI entry point starts the host and bridge. The bridge translates game data, performs native operations on the game thread and sends HTTP work to the background. | Capture, compatibility warning, pending command or in-game rendering |
| [hero-ai-server](https://github.com/hvtk-lab/hero-ai-server) | Runs the social simulation, persists campaign history in Room and queues supported actions. | Session, decision, history or retry |
| [hero-ai-contract](../../README.md) | Defines shared vocabulary, serializable models and fixture examples. | Wire change or compatibility question |
| [game-companion](https://github.com/hvtk-lab/game-companion) | Hosts the static player guide and separate Compose clients. The desktop developer tool can contact a development bridge directly. | Player material, overview or developer probe |

The dashboard polls `GET /api/v1/social/overview`. The game can run without the dashboard. A successful HTTP exchange alone cannot establish that a relationship changed in game.

## Design horizon

Hero-centered decisions, strategic suggestions and richer planning belong to the [vision](../vision/README.md). A separate mind engine, live WebSocket updates, optional Rust computation and language assistance are possibilities. The runtime diagram makes no dependency on them.
