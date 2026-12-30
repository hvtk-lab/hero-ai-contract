## Why

Guan Yu can serve Cao Cao, feel indebted to him and still intend to return to Liu Bei. Calling the roster “allegiance” lets a reader mistake official service for devotion. A ruler judging an officer's departure needs to know which promises the ruler actually heard.

## What Changes

- Record approved D105–D124, extending D17–D19, D25–D27, D41–D48 and D93–D104. Clarify terminology without reversing any decisions.
- Separate formal standing, commitments, native Loyalty, conduct and judgments. Follow an accusation across a rewind.

## Capabilities

### New Capabilities

- `faction-allegiance` — Design guarantees for political service, dissent, transitions and each observer's account.

### Modified Capabilities

None.

## Impact

All paths belong to `hero-ai-contract`. The existing faction survey covers native questions across four investigations. It cannot answer how a hero weighs commitments or how observers judge a departure. Suite architecture maintainers own both new topics and the ADR, linked from the relationship index. Update them when those decisions change. Contract maintainers update the new spec when political guarantees change. The suite index and feature map link it.

| Operation | Path | Purpose |
|---|---|---|
| Add | `docs/architecture/relationships/political-allegiance.md` | Whom does an officer support and when might they dissent? |
| Add | `docs/architecture/relationships/political-transitions.md` | How does a hero change sides and who considers it betrayal? |
| Edit | `docs/architecture/relationships/faction-and-service.md` | Clarify membership, recruitment and subversion diagrams. |
| Edit | `docs/architecture/relationships/commitments-and-obligations.md` | Limit Xu Ju's observed status to faction and Loyalty. |
| Edit | `docs/architecture/relationships/README.md` | Index both topics and distinguish public service from commitment. |
| Edit | `docs/architecture/domain-overview.md` | Advance the index and connect allegiance to judgment. |
| Edit | `docs/vision/native-game-integration.md` | Identify what a scripted faction change confirms. |
| Edit | `docs/vision/player-experience.md` | Clarify a change of employer while retaining personal history. |
| Add | `docs/engineering/adr/0008-faction-allegiance.md` | Why keep political service and conviction independent? |
| Add | `openspec/specs/faction-allegiance/spec.md` | Cover political conflicts beyond existing agency and family guarantees. |
| Edit | `docs/README.md` | Link design, requirements and rationale. |
| Edit | `openspec/feature-map.md` | Identify design coverage. |

Keep the delegation and governance visions, existing specs and Bridge reports intact. They establish intent, agency and bounded observations. No retirements, investigations, runtime changes or release claims. Defer authority, succession, scoring and native execution.
