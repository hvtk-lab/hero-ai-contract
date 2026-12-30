# Design

## Context

[Campaign history](../../../specs/campaign-history/spec.md) separates knowledge from world state. [Personal relationships](../../../specs/personal-relationships/spec.md) distinguishes private promises, mutual commitments and confirmation. D60–D84 apply both to family claims.

## Goals / Non-Goals

Explain a disputed heir at two dates and distinguish a new proposal from repair. Preserve the eight existing specs and all tagged behavior. No consumer rollout.

## Decisions

Retain typed evidence alongside derived paths. Explicit links alone lose distant relatives. An inferred tree alone loses reported siblings with missing parents. Keep recognition independent so adoption, changed surnames and conflicting branch decisions can coexist. Apply the family design only in the contract. No prior decision is reversed.

## Risks / Trade-offs

Multiple sources can disagree. Preserve conflicts and defer affected consequential choices while ordinary gaps remain usable. K16–K18 bound what a roster proves. Exact native compatibility and policy thresholds remain open. See [relationship resolution](../../../../docs/architecture/relationship-domain.md).
