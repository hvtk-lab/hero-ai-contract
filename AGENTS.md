# Agent Instructions — `hero-ai-contract`

*Repository-specific instructions for `hvtk-lab/hero-ai-contract` only.*

## 1. Start here

[Local overview](README.md) · [Constitution](https://github.com/hvtk-lab/.github/blob/main/CONSTITUTION.md) · [Workflow](https://github.com/hvtk-lab/.github/blob/main/WORKFLOW.md) · [Documentation ownership](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md)

For shared Hero AI work, read the [OpenSpec guide](openspec/README.md) and run `openspec context` and `openspec list` here. This checkout hosts the `hero-ai` store. Confirm its branch before writing changes from a consumer. See the [suite index](docs/README.md) for architecture and requirements. Follow the relevant Handoff and declared paths. Check the current checkout for unrelated work. Use the existing installation and player profile.

### Design work

Before proposing or editing a design, follow the [design review](openspec/README.md#review-a-design-change). For Phase 0B, start with the [decision index](docs/architecture/domain-overview.md#phase-0b-decision-index) and the relevant handoff. Separate accepted decisions from open questions. Get the human's decision before settling a new trade-off or reversing an accepted choice.

Before closing, trace a case across the affected sources, reconcile contradictions and report the result alongside the automated checks. Leave the next open question in the handoff.

## 2. Boundary Invariants (`hero-ai-contract`)
- **Pure Kotlin Multiplatform + `kotlinx.serialization` only**: zero framework leakage (no Ktor, Room, Compose, Android, Unity, or `java.*` calls in common code).
- **Single Source of Truth for Hero AI wire payloads**: `hero-ai-server` and the dashboard in `game-companion` consume these Kotlin modules directly.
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
- Encode known categories as stable string enums. Never serialize ordinals. Preserve unrecognized native codes explicitly. Derive paths from known stages. Because Contract, Server, Bridge, and Companion ship together per milestone, prefer clean dedicated DTOs over legacy dual-path compatibility layers; update API baselines and golden fixtures in the same change and document intentional wire breaks in the milestone seam.
- Keep `ContractJson.explicitNulls = false`. For optional observations and query fields, absent and null both mean unavailable. An empty collection confirms an empty source. Preserve explicit zero. Test each distinction in unit tests and golden fixtures.

## 4. Build and verification

Use JDK 21. Run the first command for local checks. Regenerate API and fixture baselines only for an intentional change, inspect the diff and rerun checks.

```powershell
.\gradlew.bat apiCheck jvmTest compileKotlinWasmJs
.\gradlew.bat apiDump
.\gradlew.bat jvmTest -PupdateFixtures=true
```

For CI parity run `./scripts/verify.sh clean` in Bash with Git, unzip and diff. It compiles consumers against an isolated Maven repository and compares fixtures with the archive from HEAD. See [verification](scripts/verify.sh) and [the suite index](docs/README.md).
