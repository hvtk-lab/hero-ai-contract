# Start or resume a Hero AI change

The `hero-ai` store lives in `hero-ai-contract`. Run planning commands from the contract, bridge, server or companion checkout. The [organization guide](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md) decides when to use it. The [suite index](../docs/README.md) routes questions to the relevant spec, design, evidence or release.

## Connect the shared store

Use OpenSpec 2.5.0 or a compatible version. Once per machine, run the following from the workspace containing the repositories. Registration reads [the store identity](../.openspec-store/store.yaml) and records the checkout path locally.

```powershell
openspec store register ./hero-ai-contract
openspec store doctor hero-ai
```

From `game-bridge`, `hero-ai-server` or `game-companion`, run `openspec context` and confirm the root is your `hero-ai-contract` checkout. Run `openspec list --specs` to see the shared baseline. Each consumer has just `store: hero-ai` in `openspec/config.yaml`. Keep specs, changes, the feature map and project rules in the contract.

Before creating, applying or archiving a change, check the branch and working tree in the registered contract checkout. All three consumers write to the same checkout. The store does not switch branches or synchronize Git. Commit planning artifacts there and implementation in the affected repositories. For explicit routing outside the four checkouts, use `openspec list --store hero-ai`.

If a command resolves elsewhere, check `openspec context`, `openspec store list` and the consumer config. Local `specs/` or `changes/` under `openspec/` take precedence. Preserve any unexpected work before resolving conflicts. To move the registration, run `openspec store unregister hero-ai` and register the new checkout. Avoid `store remove` because it deletes the checkout. See [OpenSpec Stores](https://openspec.dev/docs/stores).

## Resume first

1. Read `AGENTS.md` in the contract and in each affected checkout. Confirm the root with `openspec context`. Run `openspec list` for active work and `openspec list --specs` for the baseline.
2. **Active change** — read `openspec/changes/<name>/tasks.md`, starting with Handoff. Check the proposal's file list, linked research if present and relevant deltas. Run `openspec status --change <name>`. Resume the first unfinished task within the request.
3. **Nothing active** — read the relevant accepted spec and latest related archived handoff. Confirm present branches and commits. For suite work, check the [roadmap and release milestone](../docs/roadmap.md#when-to-switch-from-planning-to-delivery) before opening another design batch. Archived status describes that moment. For a new measurement within an existing plan, work directly in the owner's report.
4. Before editing, check `git status --short -uall` in each checkout. Preserve unrelated work. Use the existing checkouts, installation and player profile.

## Review a design change

Use the [organization review](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md#review-the-difference). Keep the evidence in the existing change and PR.

1. **Map the impact.** Read the relevant domain pages, accepted specs and latest handoff. Search for earlier names, examples, diagrams and incoming links. In the proposal, identify each question's owner and the pages to update, consolidate or retire. Note important sources that should stay unchanged and why.
2. **Separate decisions from questions.** Bring unresolved trade-offs to the human with options and consequences. Keep proposals open until decided. When a decision changes, preserve its history and link its replacement. Keep observed evidence, design guarantees and release behavior distinguishable.
3. **Reconcile before archive.** Update the owner first and link from other audiences. Trace one boundary case across the affected vision, architecture, diagrams and scenarios. For example, a private promise can guide the speaker while the native bond remains unconfirmed. Check [the decision](../docs/architecture/relationships/personal-bonds.md#what-did-they-agree-to), [resolution diagram](../docs/architecture/relationship-domain.md#three-states-and-one-transition) and [scenario](specs/personal-relationships/spec.md#scenario-a-private-promise-without-a-native-role). Record the answer and any remaining conflict. Keep affected tasks open until their conflicts are resolved.
4. **Leave a usable handoff.** Report the case and outcome separately from link, diagram, spec and implementation checks. Identify what changed, what was consolidated or retired, any gaps, and the next open question. Include the relevant branch, commit or PR so another session can verify the baseline.

### Maintain Phase 0B decisions

Start at the [decision index](../docs/architecture/domain-overview.md#phase-0b-decision-index). Follow its topic tables to the decision text. Check active work for reserved numbers before proposing the next ID. Preserve existing IDs, including superseded decisions. Keep tentative choices outside the accepted ranges.

After approval, give each decision one definition in the form `**D60 · Title.**` using the next free number. Use plain IDs for references. Update the topic table and the domain index together and advance the next question. Each index row starts with a relative link to the topic README or decision page, then an ID or comma-separated ranges such as `D1–D10, D15, D35`. Run `node scripts/check-decisions.mjs` from the contract root. It checks numbering and ownership. A reviewer still needs to compare the meaning with the decision the human approved.

## One change, one scope list

| Step | Artifact and decision |
|---|---|
| Propose | Run `openspec new change <name>`. In `proposal.md` state outcome, exclusions and exact repository, path, operation and reason for every destination, including resulting main specs. For changes touching code, wire, fixtures or schemas, link the milestone's 0C Technical Seam (`docs/engineering/seams/milestone-*.md`) in `proposal.md` or `design.md` (verified by `node scripts/check-seams.mjs`). Standard change artifacts and the archive move are implicit. Update scope before extending it. |
| Specify | Write deltas under `specs/<capability>/spec.md` inside the change. Identify design or runtime scope, observable scenarios and exceptions. For a coordinated change with no requirements, set `skip_specs: true` in the change's `.openspec.yaml`. |
| Design | In `design.md` record tradeoffs, dependencies and application order. Link durable explanations. |
| Apply | Run `openspec instructions apply --change <name>`. Group checks by repo in `tasks.md` and link the issue and PRs. Mark only verified work complete. For consequential runtime tasks, cite the test or observation that demonstrates the expected outcome and relevant failure behavior. Reuse existing scenarios and test names. Leave native checks open until verified in game. |
| Pause | End `tasks.md` with a short **Handoff** giving branches or commits, uncommitted work, decisions, checks, blockers and one next action. |
| Close | Compare all working trees against the proposal. Check relative links, diagrams and relevant tests. Run `openspec validate <name> --strict`. Use `openspec archive <name>` to sync and archive once, then run `openspec validate --all --strict` and inspect the resulting main specs. |

Use `openspec instructions <artifact> --change <name>` for the schema at each step. Validation checks structure. Review sibling paths, evidence and implementation separately. Git publication follows the [organization workflow](https://github.com/hvtk-lab/.github/blob/main/WORKFLOW.md). Leave generated `.agents/skills/openspec*` to deliberate `openspec update` runs.

## Research in a change

Start with the [research index](../docs/research/native-social/README.md). A measurement that fits an existing plan can stay in the owning report. For a named change, put a short uncertainty in the proposal or design. When several sources or alternatives need comparison, optionally add `openspec/changes/<name>/research.md` beside the proposal.

1. Name the question and the decision it could change. List the optional file in the proposal, link it there and include review in `tasks.md`.
2. Cite evidence with date, build or revision and scope. Distinguish observation, inference and unknowns. Note what would resolve each consequential uncertainty.
3. Before archive, leave one-time exploration in the change. Put reusable findings in the relevant research page and link to the original record. Build-specific diagnostics stay in the bridge. Update architecture only if the model changes. A changed guarantee requires a spec delta with a scenario.

This note is a project convention. The standard schema does not require it or validate its contents. Check it manually with the other change files. Archiving moves it with the change. Use a stable source citation from permanent pages so they survive that move.

See the [organization page criteria and checks](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md#before-creating-a-permanent-page) when promoting a finding to a maintained report.

## Fresh chat

> Read the contract and affected repositories' AGENTS.md files. Follow “Resume first” in the contract's openspec/README.md for `<change or topic>`. For Phase 0B, use the decision index in docs/architecture/domain-overview.md. Summarize the accepted constraints, open questions and first decision to discuss before editing.

For an example, compare the [Hero Agency handoff](changes/archive/2026-12-29-introduce-hero-agency/tasks.md) with its [design requirements](specs/hero-agency/spec.md).
