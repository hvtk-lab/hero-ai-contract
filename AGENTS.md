# Agent Instructions — `hero-ai-contract`

*Repository-specific instructions for `hvtk-lab/hero-ai-contract` only.*

## 1. Governance & Context
1. **Org Constitution & Workflow**: `hvtk-lab/.github` ([`CONSTITUTION.md`](../.github/CONSTITUTION.md), [`WORKFLOW.md`](../.github/WORKFLOW.md))
2. **Hero AI Suite Doc Map**: [`docs/README.md`](docs/README.md)

### Spec-driven changes

For shared behavior or design work start with the [OpenSpec guide](openspec/README.md) and `openspec list` in this repo. Follow the change's file list and Handoff across affected repositories. Preserve existing work. Use the current checkouts and player profile.

## 2. Boundary Invariants (`hero-ai-contract`)
- **Pure Kotlin Multiplatform + `kotlinx.serialization` only**: zero framework leakage (no Ktor, Room, Compose, Android, Unity, or `java.*` calls in common code).
- **Single Source of Truth for Hero AI wire payloads**: `hero-ai-server` and `hero-ai-dashboard` consume these Kotlin modules directly.
- **Contract-First Wire DTOs**: all HTTP request/response wire payloads exchanged between Bridge, Server, and Dashboard MUST live in `hero-ai-contract` (never define ad-hoc `@Serializable` wire DTOs inside `hero-ai-server`).
- **Request Naming Convention**: all Bridge-to-Server requests follow `<Source><Verb><Object>Request` (e.g., `BridgeSyncSessionRequest`, `BridgeSendEventsRequest`, `BridgeAckCommandsRequest`, `BridgeSetCrushRequest`).
- **Response naming**: top-level Bridge RPC responses use `Server<Object>Response` (e.g. `ServerCommandBatchResponse`).
- **Golden JSON Fixtures for C#**: every wire DTO change must update and verify exported golden JSON fixtures so `game-bridge` (C#) catches schema drift in unit tests.
- Never commit copyrighted game binaries, assets, or raw game JSON files.

## 3. Contract design

- The contract defines shared domain vocabulary. Bridge Interop translates native storage, codes and localized labels. Keep game bindings and numeric mappings out of public models.
- Use `Bridge` and `Server` for message origin, `Native` for data observed in the game. Use `Event` for facts, `Command` for actions, `Snapshot` for point-in-time state, `Ref` for entity references and `Dto` for query projections. Domain values need no transport suffix.
- Organize by responsibility. Keep one primary public type per file, named after the type. Check existing models before adding one. Keep identity in `hero`, shared social vocabulary in `social/model` and native observations in `social/observation`.
- Use typed IDs for identity. Choose maps for keyed lookup, sets for membership and lists for sequences. Avoid repeating a map key inside its value. Display names never identify a hero.
- Encode known categories as stable string enums. Never serialize ordinals. Preserve unrecognized native codes explicitly. Derive paths from known stages. Keep existing wire compatibility and document migrations.
- Keep `ContractJson.explicitNulls = false`. For optional observations, absent and null both mean unavailable. An empty collection confirms an empty source. Preserve explicit zero. Test each distinction and legacy decoding.

## 4. Build & Verification Commands
```powershell
.\gradlew.bat apiCheck jvmTest compileKotlinWasmJs
.\gradlew.bat apiDump
.\gradlew.bat jvmTest -PupdateFixtures=true
```
