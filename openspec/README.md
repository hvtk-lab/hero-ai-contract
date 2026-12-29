# Start or resume a Hero AI change

Run OpenSpec from `hero-ai-contract` for the whole suite. The [organization guide](https://github.com/hvtk-lab/.github/blob/main/DOCUMENTATION.md) decides when to use it. The [suite index](../docs/README.md) routes questions to the relevant spec, design, evidence or release.

## Resume first

1. Read `AGENTS.md` here and in each affected checkout. Run `openspec list` for active work and `openspec list --specs` for the baseline.
2. **Active change** — read `openspec/changes/<name>/tasks.md`, starting with Handoff. Check the proposal's file list, linked research if present and relevant deltas. Run `openspec status --change <name>`. Resume the first unfinished task within the request.
3. **Nothing active** — read the relevant accepted spec and latest related archived handoff. Confirm present branches, commits and the owning roadmap. Archived status describes that moment. For a new measurement within an existing plan, work directly in the owner's report.
4. Before editing, check `git status --short -uall` in each checkout. Preserve unrelated work. Use the existing checkouts, installation and player profile.

## One change, one scope list

| Step | Artifact and decision |
|---|---|
| Propose | Run `openspec new change <name>`. In `proposal.md` state outcome, exclusions and exact repository, path, operation and reason for every destination, including resulting main specs. Standard change artifacts and the archive move are implicit. Update scope before extending it. |
| Specify | Write deltas under `specs/<capability>/spec.md` inside the change. Identify design or runtime scope, observable scenarios and exceptions. For a coordinated change with no requirements, set `skip_specs: true` in the change's `.openspec.yaml`. |
| Design | In `design.md` record tradeoffs, dependencies and application order. Link durable explanations. |
| Apply | Run `openspec instructions apply --change <name>`. Group checks by repo in `tasks.md`. Mark only verified work complete. Keep execution here and link the issue and PRs. |
| Pause | End `tasks.md` with a short **Handoff** giving branches or commits, uncommitted work, decisions, checks, blockers and one next action. |
| Close | Compare all working trees against the proposal. Check relative links, diagrams and relevant tests. Run `openspec validate <name> --strict`. Use `openspec archive <name>` to sync and archive once, then run `openspec validate --all --strict` and inspect the resulting main specs. |

Use `openspec instructions <artifact> --change <name>` for the schema at each step. Validation checks structure. Review sibling paths, evidence and implementation separately. Git publication follows the [organization workflow](https://github.com/hvtk-lab/.github/blob/main/WORKFLOW.md). Leave generated `.agents/skills/openspec*` to deliberate `openspec update` runs.

## Research in a change

Start with the [research index](../docs/research/native-social/README.md). A measurement that fits an existing plan can stay in the owning report. For a named change, put a short uncertainty in the proposal or design. When several sources or alternatives need comparison, optionally add `openspec/changes/<name>/research.md` beside the proposal.

1. Name the question and the decision it could change. List the optional file in the proposal, link it there and include review in `tasks.md`.
2. Cite evidence with date, build or revision and scope. Distinguish observation, inference and unknowns. Note what would resolve each consequential uncertainty.
3. Before archive, leave one-time exploration in the change. Put reusable findings in the relevant research page and link to the original record. Build-specific diagnostics stay in the bridge. Update architecture only if the model changes. A changed guarantee requires a spec delta with a scenario.

This note is a project convention. The standard schema does not require it or validate its contents. Check it manually with the other change files. Archiving moves it with the change. Use a stable source citation from permanent pages so they survive that move.

## Before creating a permanent page

Reuse an existing section by default. Add a page only if you can name a recurring reader question, explain why no existing page fits, identify who maintains it and when, and link it from the relevant index. Put this justification in the proposal. A new phase alone does not require a page. When merging pages, preserve distinct evidence and check incoming links before retiring old paths.

## Fresh chat

> Start in hero-ai-contract. Read AGENTS.md and openspec/README.md. Run openspec list. Resume `<change or topic>` from its latest handoff and check the affected working trees. Follow the declared scope and update the handoff.

For an example, compare the [Hero Agency handoff](changes/archive/2026-12-29-introduce-hero-agency/tasks.md) with its [design requirements](specs/hero-agency/spec.md).
