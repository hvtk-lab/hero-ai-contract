# ADR-0011 — Preserve capability evidence by measure and context

- Status — Accepted for design
- Date — 2026-12-31
- Related work — [Hero capabilities](../../../openspec/specs/hero-capabilities/spec.md) · [Campaign history](../../../openspec/specs/campaign-history/spec.md)

## Context

An officer's displayed ability changes after training and recovery. A generated officer may have no reliable baseline. Selecting a tutor requires different evidence from assigning urgent work.

## Decision

Preserve [starting, trained, effective and potential measures](../../architecture/capabilities/attributes-and-development.md) with their sources and dates. Keep observed progress distinct from its explanation and from personal experience.

## Alternatives considered

A single current profile makes recovery look like learning. Deriving trained values by removing assumed bonuses depends on hidden inputs and rounding. A complete profile prerequisite would exclude officers with partial evidence.

## Consequences

A comparison can remain inconclusive while a hero still has enough evidence to act. A later measurement can narrow uncertainty without rewriting an earlier judgment. Revisit if native history exposes independently verifiable changes with cause and time.
