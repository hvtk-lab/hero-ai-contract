# What survives when a campaign rewinds?

[Domain overview](../domain-overview.md) · [Decision record](../../engineering/adr/0004-campaign-history.md) · [Feature map](../../../openspec/feature-map.md)

**Phase 0B.1 design.** A campaign has a history. Each hero also has a history of learning, interpreting and sometimes forgetting what happened. A restore must make sense from both perspectives. The numbered decisions below describe the design. The feature map identifies shipped behavior.

## One appointment, three histories

Suppose Xun Yu becomes Governor on day 10 because of a shortage. Guo Jia hears about the appointment on day 15, suspects favoritism on day 16 and refuses an assignment on day 20. He learns the reason on day 40. This example is illustrative.

```mermaid
flowchart LR
    A["Day 10 · Appointment"] --> S["Xun Yu holds office"]
    A --> R["Day 15 · Report reaches Guo Jia"]
    R --> B["Day 16 · Suspects favoritism"]
    B --> F["Day 20 · Refuses duty"]
    E["Day 40 · Evidence of shortage"] --> J["Reconsiders"]
    B --> J
```

| Restore to | World history | Guo Jia's perspective |
|---|---|---|
| Day 12 | Xun Yu holds office. | He has yet to hear the news. |
| Day 15 after delivery | The appointment still stands. | He knows the result. His later suspicion is absent. |
| Day 25 | The refusal happened. | He can still act on a mistaken belief. |
| Day 41 | The refusal still happened. | He may change his mind and regret the refusal. |

A correction changes what Guo Jia believes going forward. Restoring day 12 removes even his receipt of the report from active history.

## Where to find each decision

| Design question | Decisions |
|---|---|
| [Who persists across terms, succession and saves?](identity-and-continuity.md) | D16–D21, D25–D28 |
| [What can two observations establish?](world-history-and-evidence.md) | D11–D14, D22–D24, D31 |
| [How can a hero stay wrong for years?](knowledge-and-perspective.md) | D1–D10, D15, D35 |
| [Who may decide, and who owns the result?](authority-and-reconciliation.md) | D29–D30, D32–D34 |

Use the [campaign history](../../../openspec/specs/campaign-history/spec.md) and [hero agency](../../../openspec/specs/hero-agency/spec.md) scenarios to review a design. Examples marked **Observed** cite the [Phase 0A roadmap](https://github.com/hvtk-lab/game-bridge/blob/1e8b5e7ca24ba006631493b6eec420ed2ed30441/docs/native/investigations/phase-0a-relationship-and-kinship/README.md) reports for build 27142855. The design leaves storage, wire formats, numerical models and scheduling open.
