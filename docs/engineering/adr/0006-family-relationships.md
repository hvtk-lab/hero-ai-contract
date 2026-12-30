# ADR-0006 — Resolve family claims by evidence, date and purpose

- Status — Accepted for design
- Date — 2026-12-30
- Related work — [Family relationships](../../../openspec/specs/family-relationships/spec.md) · [Personal judgments](0005-personal-relationships.md)

## Context

An adopted heir can acknowledge his ancestry, retain his adoptive ties and face disagreement about clan membership. A roster can establish service while parentage remains unknown.

## Decision

Preserve dated connections, records, recognition and personal accounts. Derive supported paths for the question being asked. Evaluate permission for each action independently of a viewer's belief. See [the disputed heir](../../architecture/relationships/kinship-and-lineage.md).

## Alternatives considered

A single family identifier loses overlapping ties. A tree of biological links omits caregiving and institutional recognition. Trusting every register as fact lets a forged record silently change established ancestry.

## Consequences

The design can explain a mistaken choice after correction and restore an earlier perspective. It requires explicit uncertainty and identity checks. Revisit if new authoritative evidence changes how family claims are established. Storage, succession rules and native repair remain open.
