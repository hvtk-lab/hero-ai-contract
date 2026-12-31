## Context

Implements `#68` against [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md), building directly on merged `#65` (`family_evidence_edges` + `family_evidence_coverage`), `#66` (`FamilyKinshipResolver`), and `#67` (`organization_evidence_edges` + `organization_evidence_coverage`).

## Goals / Non-Goals

- **Goals:** Enforce confirmed `#66` biological paths (including verified `cao-v1` curated ancestry) across confession, marriage, and sworn oaths on both monthly and reply routes; defer only on pair-relevant credible disputes within 2 hops; withdraw stale offers between monthly ticks; keep replay and rewind deterministic with zero wire or Room schema changes.
- **Non-Goals:** No new wire payload fields, no Bridge runtime edits, no Room `11 → 12` migration, no additional curated families beyond Cao (`cao-v1`), no `#69` Social Lookup UI/DTOs, and no `#32` intervention choices.

## Decisions

1. **Shared provenance enum in Contract (`FamilyEvidenceSource`):** Define `SCENARIO`, `LIVE`, and `CURATED_HISTORICAL` once in `hero-ai-contract` (`src/commonMain/kotlin/io/github/hvtklab/heroai/contract/social/model/FamilyEvidenceSource.kt`). Server reuses it via `typealias` so stored Room strings (`"SCENARIO"`, `"LIVE"`) stay 100% compatible without migration.
2. **Server-only vanilla identity verification:** Gate `cao-v1` on both (a) `scenarioKey` ∈ the 23 verified vanilla scenario IDs and (b) observed native `SCENARIO` Cao anchor links matching expected vanilla anchors (`WJ10819` → `WJ10001`/`WJ10816`, `WJ10001` ↔ `WJ10816`, `WJ10036` ↔ `WJ10137`) with no contradicting clan/hero identities. Any mismatch or unverifiable state disables curated data for that campaign only.
3. **Static code-versioned `cao-v1` catalogue on read:** Add two anonymous intermediary nodes (`placeholder:cao-gp-1`, `placeholder:cao-p-2`) and four curated parent links (shared grandparent → Cao Song & anonymous parent; anonymous parent → Cao Ren & Cao Chun), producing 4 first-cousin pairs and 2 uncle–nephew pairs among the 5 real heroes. Curated edges are merged strictly at read time with `source = CURATED_HISTORICAL`, never persisted into `family_evidence_edges`, never emitted on the wire, and never exposed as actors or names.
   - **Historical note:** *Records of the Three Kingdoms* vol. 9 records Cao Ren as Cao Cao's younger cousin; vol. 1 notes Cao Song's adoption and uncertain birth family. The shared grandparent is an approved simulation reconstruction for vanilla campaigns.
4. **2-hop bounded consistent dispute-impact check:** Reuse `FamilyKinshipResolver` for confirmed paths. If none prohibit the pair, inspect quarantined parent/sibling claims within 2 hops of either hero. Defer if and only if some consistent subset of claims (at most 1 father, 1 mother, 2 total parents per hero, acyclic, respecting non-disjoint sibling parents) completes a supported `#66` prohibited path between the pair. Self-loops and impossible claims alone never defer.
5. **Between-month withdrawal & reply recheck:** Load `FamilyEvidenceDao.snapshotAt` once per tick after recording evidence; reuse prepared graph state across pairs. When evidence changes, recheck unresolved offers even between monthly runs, closing stale offers via `PendingChoiceDao.markResolved` + `PendingCommandDao.markAcked` in the same transaction without points, rejection, or cooldown. Recheck replies (`ProposalDecisionHandler`, `LoveRivalDecisionHandler`) against current batch evidence before any bond, cooldown, or points mutation.

## Risks / Trade-offs

- **False-positive curated enablement in a mod:** Mitigated by checking both scenario ID and observed Cao `SCENARIO` anchor links (plus checking for conflicting `GI100715` clan evidence when present). If an anchor slot is unavailable/unobserved, stay conservative (native-only) until observed.
- **2-hop combinatorial cost on large dispute sets:** Bound strictly to quarantined claims touching vertices within 2 hops of `heroA` or `heroB` and prune inconsistent selections immediately; worst-case candidate sets per hero are tiny in practice.
- **Rewind determinism:** Because `cao-v1` is read-only and versioned in code and native evidence is cutoff-filtered by `observed_day <= day AND (ended_day IS NULL OR ended_day > day)`, rewinding cleanly restores prior eligibility, choices, and commands.
