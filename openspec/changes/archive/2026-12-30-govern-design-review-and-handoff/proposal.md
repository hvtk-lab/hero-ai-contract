# Review design changes across documents and sessions

## Why

A new explanation can pass link checks while an older diagram still points both heroes to the same belief. A contributor starting without chat history needs to distinguish accepted decisions from open questions.

## What Changes

- Add an impact review before editing and a semantic review before closing a design change. Use existing proposals, tasks, reviews and handoffs.
- Connect the existing decision tables from the domain overview. Check their coverage in the documentation workflow.
- Exclude new product decisions, changes to accepted specs, releases and runtime code. No new permanent documentation page is needed.

## Capabilities

No product capability changes. This coordinated documentation change uses `skip_specs: true`.

## Impact

| Repository | Operation | Path | Purpose |
|---|---|---|---|
| .github | Edit | `DOCUMENTATION.md` | Own the shared review and consolidation rules. |
| .github | Edit | `PULL_REQUEST_TEMPLATE.md` | Prompt authors for review evidence without changing required sections. |
| hero-ai-contract | Edit | `AGENTS.md` | Direct agents to the review and the decision index. |
| hero-ai-contract | Edit | `openspec/README.md` | Describe planning, review, verification and resumption. |
| hero-ai-contract | Edit | `openspec/config.yaml` | Surface these steps in generated instructions. |
| hero-ai-contract | Edit | `docs/README.md` | Route a fresh session to the index. |
| hero-ai-contract | Edit | `docs/architecture/domain-overview.md` | Link accepted ranges to their owners and identify open topics. |
| hero-ai-contract | Add | `scripts/check-decisions.mjs` | Check decision numbering, ownership and index coverage. |
| hero-ai-contract | Edit | `.github/workflows/docs-lint.yml` | Run the check using the existing Node installation. |
