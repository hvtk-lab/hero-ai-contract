## Why

The Workshop walkthrough describes simulation behavior without a current requirements index. A reviewer needs to distinguish a tested server decision from native execution and future design.

## What Changes

Record selected Workshop 1.4.1 runtime guarantees and link the tagged implementations and tests. Preserve the historical walkthrough. No gameplay, settings or balance changes.

## Capabilities

### New Capabilities

- `social-simulation` covers scheduling, initialization, interaction and decay.
- `relationship-milestones` covers major events, player choices and rivalries.
- `battle-consequences` covers shared history and same-side changes.

## Impact

In hero-ai-contract update openspec/feature-map.md for source and test coverage and docs/README.md for navigation. Add openspec/specs/social-simulation/spec.md, openspec/specs/relationship-milestones/spec.md and openspec/specs/battle-consequences/spec.md. The contract maintainers update these guarantees when simulation rules change. The feature map indexes each independent trigger and outcome. The existing observation spec covers evidence representation and cannot answer how events resolve.
