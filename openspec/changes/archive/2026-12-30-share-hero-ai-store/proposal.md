## Why

Allow a contributor working in any of the three components to find, create and resume shared work in the existing contract checkout.

## What Changes

Register the contract as `hero-ai`. Use one shared checkout and configuration-only consumers. Retain the existing spec and change paths.

## Capabilities

No gameplay or wire requirements change. No second catalog, global default, editor integration or branch automation.

## Impact

| Repository | Path | Operation and purpose |
|---|---|---|
| .github | scripts/docs-lint/check.mjs | Edit to recognize a configuration-only consumer and reject local catalogs there |
| .github | DOCUMENTATION.md | Edit to describe ownership and validation |
| hero-ai-contract | .openspec-store/store.yaml | Add portable store identity |
| hero-ai-contract | openspec/README.md | Edit setup, recovery and shared checkout guidance |
| hero-ai-contract | AGENTS.md | Edit the store entry point |
| game-bridge | openspec/config.yaml | Add shared routing |
| game-bridge | AGENTS.md | Edit the local start instructions |
| game-bridge | .github/workflows/docs-lint.yml | Edit both policy pins to the reviewed checker revision |
| hero-ai-server | openspec/config.yaml | Add shared routing |
| hero-ai-server | AGENTS.md | Edit the local start instructions |
| hero-ai-server | .github/workflows/docs-lint.yml | Edit both policy pins to the reviewed checker revision |
| game-companion | openspec/config.yaml | Add shared routing |
| game-companion | AGENTS.md | Edit the local start instructions |
| game-companion | .github/workflows/docs-lint.yml | Edit both policy pins to the reviewed checker revision |
