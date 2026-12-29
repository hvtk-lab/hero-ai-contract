## Why

Make shared documentation rules observable in review and keep release evidence outside architecture.

## What Changes

Apply the shared research template and add read-only checks for architecture, research, links and the feature index.

## Capabilities

No behavioral change. No generated skills, archived history or gameplay edits.

## Impact

In .github, edit DOCUMENTATION.md for policy. Add templates/research.md for reports, .github/workflows/docs-lint.yml for reuse and scripts/docs-lint/{check.mjs,package.json,pnpm-lock.yaml} for the checker and dependencies. Organization maintainers update these references with policy changes.

In hero-ai-contract add .github/workflows/docs-lint.yml to run checks. Edit openspec/{README.md,config.yaml} to delegate policy. Apply the template to docs/research/native-social/{relationship-model,relationship-progression,social-bonds}.md. Move docs/architecture/feature-map.md to openspec/feature-map.md for release traceability. Repair routes in docs/README.md, docs/vision/README.md, docs/architecture/{domain-overview,relationship-domain,system-overview,hero-agency/README}.md and docs/engineering/technical-designs/{0001-campaign-isolation-and-rewind,0002-native-social-snapshots}.md.
