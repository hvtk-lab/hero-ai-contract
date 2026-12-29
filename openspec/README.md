# How to resume HVTK Lab work

Run OpenSpec from `hero-ai-contract`. This is the shared planning location for the suite. Other checkouts keep their own code, evidence and Git history. Start with `openspec list`. For an active change, open `openspec/changes/<name>/tasks.md` and its Handoff first. Read the proposal's file list before editing. If nothing is active, inspect the latest relevant archived handoff and the owning project's roadmap. Do not resurrect completed work.

**First example.** [Hero Agency design requirements](specs/hero-agency/spec.md) · [Pilot handoff](changes/archive/2026-12-29-introduce-hero-agency/tasks.md). The handoff records the next step at the time of archive. Check `game-bridge/docs/native/investigations/phase-0a-relationship-and-kinship/README.md` for current progress.

## Who owns what?

| Question | Authoritative location | Update when |
|---|---|---|
| Why should players care? | [Vision](../docs/vision/README.md) | Product intent or principles change |
| How do concepts relate? | [Architecture](../docs/architecture/domain-overview.md) | A responsibility, boundary or relationship changes |
| What must hold? | `openspec/specs/<capability>/spec.md` | A reviewed change is synchronized. A design requirement alone does not claim runtime delivery. |
| What works today? | [Feature map](../docs/architecture/feature-map.md), code and tests | Behavior ships or a documented claim is corrected |
| What did we observe? | `game-bridge/docs/native/investigations/` | A native question, result or limitation changes |
| What will change next? | One named change under `openspec/changes/` | Scope, progress or a decision changes |

## One change, one scope list

1. **Explain.** For a new shared capability, behavior or design decision, run `openspec new change <name>`. Use `openspec status --change <name>` and `openspec instructions <artifact> --change <name>`. In `proposal.md` list the outcome, exclusions and each destination as repository, path, operation and reason. Standard change artifacts and their archive move are implicit. Name the resulting main specs. A typo or new measurement within an existing plan can stay in its owning document.
2. **Specify.** Write the smallest testable delta under `specs/` within the change. Include scenarios for meaningful exceptions. Put tradeoffs and sequencing in `design.md` when needed. Link evidence instead of copying it into requirements. Avoid parallel shadow roadmaps.
3. **Apply.** Read `tasks.md` and check both Git status and existing untracked files in each affected checkout. Record starting work. Update the scope list before extending it. Respect the user's authorized scope. Mark only verified tasks complete.
4. **Resume.** End each session with a short Handoff in the same task file. Give branches or commits, completed and remaining work, decisions, blockers, checks and one concrete next action. Distinguish uncommitted edits from completed commits. Keep unrelated work intact.
5. **Verify and archive.** Compare `git status --short -uall` and diffs in each repo with the scope list. Check links, diagrams and relevant tests. Run `openspec validate <name> --strict`. After completion, sync and archive once, check `openspec validate --all --strict`, and confirm the resulting main spec. Archiving is local bookkeeping. Commits, pushes and merges follow the [organization workflow](https://github.com/hvtk-lab/.github/blob/main/WORKFLOW.md).

These checks are a project convention. OpenSpec validation checks artifact structure. It cannot enforce sibling-repo file boundaries or prove implementation. Keep tool-generated `.agents/skills/openspec*` separate from authored guidance. Use `openspec update` for deliberate integration upgrades.

## New chat prompt

> Start in hero-ai-contract. Read AGENTS.md and openspec/README.md. Run openspec list. Resume the named change from its Handoff, or report the latest relevant handoff if archived. Check the affected working trees before changing anything.
