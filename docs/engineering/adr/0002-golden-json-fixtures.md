# ADR-0002: Golden JSON Fixtures for Kotlin–C# Wire Sync

- Status: **Accepted**

## Context

`hero-ai-server` and the dashboard in `game-companion` consume `hero-ai-contract` (Kotlin Multiplatform) directly, while `game-bridge` runs inside BepInEx 6 on `.NET` (C#). We need to prevent wire schema drift between Kotlin and C# without pulling in a heavy multi-language codegen toolchain for a small set of bridge messages.

## Decision

Keep `hero-ai-contract` as the single source of truth and export **golden JSON fixture files** for every bridge wire message (session sync, event batches, polled commands). `game-bridge` maintains a minimal set of thin C# mirror DTOs verified against those exported golden fixtures in automated `dotnet test` checks.

## Outcomes

### Positive Outcomes
- Zero extra codegen tooling in the build pipeline.
- Tests detect incompatible payloads covered by the selected fixtures. See [contract checks](../../../AGENTS.md#4-build-and-verification) and [bridge verification](https://github.com/hvtk-lab/game-bridge/blob/main/AGENTS.md#3-build-and-verification).

### Negative Outcomes
- C# mirror DTO edits still require manual updates when `hero-ai-contract` adds new fields.
