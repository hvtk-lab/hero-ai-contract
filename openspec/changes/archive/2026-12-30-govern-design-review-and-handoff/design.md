# Design

## Context

The personal relationship review exposed a mismatch between an older reconciliation diagram and what each participant could know. The decision pages and their topic tables already hold the detail.

## Goals / Non-Goals

Make design reviews repeatable without a transcript. Keep routine fixes small. Preserve the product decision process and the distinction between design and delivery.

## Decisions

Use the existing organization guide for the common rule. The contract adds concrete steps to the existing OpenSpec process and routes readers through the domain map. A third catalog of decision text would introduce another place for the same rule to drift.

Reuse Node in the existing documentation job. Check identifiers and ownership mechanically. Ask a reviewer to trace a disputed case because matching identifiers cannot establish agreement about its meaning.

## Risks / Trade-offs

A consistent table format makes the index check simple. Document that format and test it against deliberately broken examples. The two reviews can proceed independently. Prefer merging the organization guidance first. No required PR headings, store registration or runtime requirements change.
