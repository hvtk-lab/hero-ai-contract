## Why

Cao Cao's personal family and the historical Cao clan have separate rosters in K9. In K19 Zheng Hun appears on the player's roster while his original leadership becomes uncertain. How can families share rules without losing their separate histories?

## What Changes

- Record D85–D104. Apply one clan model to established and newly organized families. Distinguish a household's domestic arrangements, recognition and retainer service.
- Extend D18, D60, D66–D68, D75–D78 and D84 without reversing their continuity, agency or evidence guarantees.
- Treat the earlier local `game-bridge` evidence commit `e39a6f1` as input. Leave unobserved native consequences unresolved until implementation.

## Capabilities

### New Capabilities

- `clan-organization` — Design guarantees for institutional identity, service, authority, resources, changes of standing and each viewer's history.

### Modified Capabilities

None.

## Impact

All destinations below belong to `hero-ai-contract`. Clan recognition already has an owner. The evidence page covers observations and cannot define service rules. Suite architecture maintainers update the new topics when the corresponding decisions change. The relationship index links each topic and the ADR. The suite index and feature map link the new spec.

| Operation | Path | Purpose |
|---|---|---|
| Edit | `docs/architecture/relationships/clans.md` | Extend clan governance to household organization and intergenerational influence. |
| Add | `docs/architecture/relationships/retainer-service.md` | Who serves whom and how can an engagement begin? |
| Add | `docs/architecture/relationships/service-and-resources.md` | Who controls an asset or a borrowed officer and what survives departure? |
| Edit | `docs/architecture/relationships/personal-and-household.md` | Reconcile K9 and K19 with the oath diagram and labels. |
| Edit | `docs/architecture/relationships/faction-and-service.md` | Link coupled transitions to the service rules. |
| Edit | `docs/architecture/foundations/identity-and-continuity.md` | Clarify D18's unit of continuity. |
| Edit | `docs/architecture/relationships/README.md` | Index decisions and update the coexistence diagram. |
| Edit | `docs/architecture/domain-overview.md` | Update the accepted range, domain map and next question. |
| Edit | `docs/README.md` | Route readers to the design and rationale. |
| Add | `docs/engineering/adr/0007-clan-organization.md` | Why share rules across different families? Revisit if institutional boundaries change. |
| Add | `openspec/specs/clan-organization/spec.md` | Contract maintainers own scenarios for new service guarantees beyond family evidence. Update when guarantees change. |
| Edit | `openspec/feature-map.md` | Mark design coverage separately from delivery. |

Keep the governance vision, personal judgments, family requirements and native reconciliation intact. They already cover intent, recognition and source authority. No retirements, new measurements, wire, implementation, release or companion changes. Defer faction rules, command and succession to 0B.2.6–0B.2.8.
