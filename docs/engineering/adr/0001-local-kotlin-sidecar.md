# ADR-0001: Decoupled Local Kotlin Sidecar (`Ktor` + `Room 3`)

- Status: **Accepted**

## Context

*Heroes' Vow: Three Kingdoms* runs on Unity IL2CPP + BepInEx 6 and has a heavy memory footprint on typical 16 GB RAM player machines. Embedding `SocialEngine`, AI memory storage, and rich UI inside the C# BepInEx DLL causes slow iteration (requires full game exit to reload), `TKUIKit` UI constraints, and unreliable `Save*.dat` persistence. We also want to own the mod's core business logic in clean, strongly-typed Kotlin—a stack (Android/KMP) the maintainers already know well—while sharing models with the dashboard in `game-companion` and keeping RAM overhead minimal.

## Decision

Move social simulation and persistence out of the Unity process into a local `127.0.0.1` HTTP sidecar (`hero-ai-server`) built with **Kotlin + Ktor + Room 3 (`androidx.room3`, `@Fts5`, `BundledSQLiteDriver` WAL)**. See the [server guide](https://github.com/hvtk-lab/hero-ai-server/blob/main/README.md) for heap settings. `game-bridge` remains a thin non-blocking C# forwarder and command executor.

## Outcomes

### Positive Outcomes
- Isolate simulation changes from Unity plugin builds.
- Shared Kotlin gameplay DTOs between `hero-ai-contract`, `hero-ai-server`, and the dashboard in `game-companion`.
- Keep server storage separate from game saves. Bridge writes still require native verification.

### Negative Outcomes
- A separate JVM adds memory and process overhead.
- The server must be running for simulation. The [packaged host](../../architecture/system-overview.md) manages startup and shutdown.
