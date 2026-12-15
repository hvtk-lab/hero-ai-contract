# Agent Instructions — `hero-ai-contract`

*Repository-specific instructions for `hvtk-lab/hero-ai-contract` only.*

## 1. Governance & Context
1. **Org Constitution & Workflow**: `hvtk-lab/.github` ([`CONSTITUTION.md`](https://github.com/hvtk-lab/.github/blob/main/CONSTITUTION.md), [`WORKFLOW.md`](https://github.com/hvtk-lab/.github/blob/main/WORKFLOW.md))
2. **Hero AI Suite Doc Map**: [`docs/README.md`](docs/README.md)

## 2. Boundary Invariants (`hero-ai-contract`)
- **Pure Kotlin Multiplatform + `kotlinx.serialization` only**: zero framework leakage (no Ktor, Room, Compose, Android, Unity, or `java.*` calls in common code).
- **Single Source of Truth for Hero AI wire payloads**: `hero-ai-server` and `hero-ai-dashboard` consume these Kotlin modules directly.
- **Contract-First Wire DTOs**: all HTTP request/response wire payloads exchanged between Bridge, Server, and Dashboard MUST live in `hero-ai-contract` (never define ad-hoc `@Serializable` wire DTOs inside `hero-ai-server`).
- **Request Naming Convention**: all Bridge-to-Server requests follow `<Source><Verb><Object>Request` (e.g., `BridgeSyncSessionRequest`, `BridgeSendEventsRequest`, `BridgeAckCommandsRequest`, `BridgeSetCrushRequest`).
- **Response & DTO Naming Convention**: top-level Bridge RPC responses use `Server<Object>Response` (`ServerSyncSessionResponse`, `ServerEventAckResponse`, `ServerCommandBatchResponse`); read/query and nested models use `<Object>Dto`.
- **Golden JSON Fixtures for C#**: every wire DTO change must update and verify exported golden JSON fixtures so `game-bridge` (C#) catches schema drift in unit tests.
- Never commit copyrighted game binaries, assets, or raw game JSON files.

## 3. Build & Verification Commands
```powershell
.\gradlew.bat apiCheck jvmTest compileKotlinWasmJs
.\gradlew.bat apiDump
.\gradlew.bat jvmTest -PupdateFixtures=true
```
