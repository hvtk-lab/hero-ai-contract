## Context

Implements `#68` against [Milestone 2 · 0C Technical Seam](../../../docs/engineering/seams/milestone-2-relationship-graph.md), building directly on merged `#65`–`#67` and addressing follow-up review findings R1–R6 (`HVTK-Issue-68-Reconciliation-Plan.md`).

> **Policy history.** Earlier `D3 = A` protected every `SPOUSE` unconditionally. The agreed shared-child policy supersedes blanket spouse protection while keeping player bonds exempt and keeping native spouse separation **disabled** until a verified separation flow and save/reload proof exist.

## Goals / Non-Goals

- **Goals:** Enforce confirmed `#66` biological paths (including verified `cao-v1`) on confession, marriage, and sworn oaths; verify loaded vanilla identity independently of stored DB rows (R2); retain campaign/session/cutoff-scoped proof for standalone replies (R6); preserve simultaneous mutable bonds alongside blood roles (R4); repair incompatible NPC non-spouse bonds once with `REVOKED_KINSHIP` and zero divorce side effects (R1, R4, R5); verify both directions in Bridge via explicit `BondRepairResult` before completion (R3); enforce `SharedChildStatus` (`PRESENT`/`ABSENT`/`UNKNOWN`) across all heroes.
- **Non-Goals:** No Room `11 → 12` migration (F5 catalogue-version DB pinning deferred until any breaking `v2`), no additional curated families beyond Cao (`cao-v1`), no `#69` Social Lookup screens, no `#32` player intervention, and no unverified native spouse separation.

## Decisions

1. **Shared provenance (`FamilyEvidenceSource`):** `SCENARIO`, `LIVE`, and `CURATED_HISTORICAL` in `hero-ai-contract` (`src/commonMain`), reused via `typealias` in Server.
2. **Independent runtime verification (`D1 = A`, R2):** `DayTickEvent.scenarioProfile` carries `profileId`, audited build `27142855` SHA-256 hashes, and loaded runtime `anchorFamilies` (including deceased `WJ10816`/`WJ10819`). `VanillaCampaignVerifier` requires the **loaded** `anchorFamilies` to independently satisfy every required link and role; stored DB `SCENARIO` edges are checked **only** for contradictions. `FamilyEvidenceRecorder` never writes unverified runtime anchors into `SCENARIO`.
3. **Static code-versioned `cao-v1` catalogue:** Two anonymous `placeholder:*` nodes and four father links (4 cousin pairs + 2 uncle–nephew pairs among the 5 real heroes), merged strictly on read with `CURATED_HISTORICAL`, never persisted or exposed player-facing.
4. **Shared `PreparedFamilyGraph` (F3) & 2-hop dispute check:** `FamilyKinshipResolver.prepare(...)` builds one reusable graph per immutable snapshot, shared by `resolve(...)`, `ProposalEligibility`, `KinshipBondReconciler`, and `SocialOverviewService`.
5. **Scoped reply proof (R6), in-batch roster (F4) & withdrawal:** `EventIngestionService` retains a raw observation for fresh verification keyed by `campaignKey` with `sessionEpoch` and `gameDay`, invalidated on rewind or session change. A new tick replaces earlier proof, including when the new observation is unavailable or incompatible. Standalone replies use retained proof iff same campaign/session and `proof.gameDay <= reply.gameDay`; replies never use future ticks.
6. **NPC-only kinship reconciliation (R1, R3, R4, R5 & shared-child policy):**
   - **Independent mutable roles (R4):** `NativeSocialSnapshot.mutableBonds` carries per-partner `Set<BondType>` observed directly from native dicts/lists, independently of `SpecialRelationsNormalizer` (`kinship > SPOUSE > BELOVED > LOVER > SWORN_BOND`).
   - **Shared child evidence:** `SharedChildStatus` (`PRESENT`, `ABSENT`, `UNKNOWN`) inspects both parents' `CHILDREN` coverage and directed parent/child edges across **all** heroes (deceased, off-roster, generated). `SWORN_BOND` repairs regardless of children; `SPOUSE`/`LOVER`/`BELOVED` preserve on `PRESENT`, defer on `UNKNOWN`, and repair `LOVER`/`BELOVED` on `ABSENT` (keeping `SPOUSE` preserved while native separation is unverified).
   - **Seed before repair & persisted IDs (R1):** In `EventIngestionService.handleDayTick`, run historical seeding and persist `specialDiff.inserts` (reloading persisted IDs) before `KinshipBondReconciler`. Protect pending repairs from `SpecialRelationReconciler`'s ordinary `DIVORCED` path. When complete native observations show the invalid bond already absent, close stale Server rows locally with `REVOKED_KINSHIP` and no native command.
   - **Graph-derived direct roles (R4) & unified friendship cap (R5):** Resolve each viewer's direct role from confirmed `PreparedFamilyGraph` paths (`FATHER`/`MOTHER` only when explicit, `CHILD`, `BROTHER`/`SISTER` only when supported) and restore `SAME_BLOOD` with `null` levels. For extended/curated kin, preserve metrics, restore stage via `FriendshipStages.stageForPoints(points, oppositeSex)`, and cap level at `BEST_FRIEND` (4) in `FriendshipStages`, `KinshipBondReconciler`, `SocialOverviewService`, and Bridge — keeping ordinary unrelated `BONDED` (5) untouched.
   - **Verified Bridge completion (R3):** `RevokeRelationCommand` never targets `SPOUSE` or players. Bridge rechecks player, exact role, spouse list, and protection immediately before mutation, verifies both directions and requested levels after mutation without swallowing failures, and returns `BondRepairResult` (`APPLIED`, `ALREADY_APPLIED`, `SUPERSEDED`, `INCOMPLETE`, `SKIPPED_PROTECTED`) on `BridgeAckCommandsRequest.repairResults`. Transport ack alone cannot finalize a repair.

## Repair and failure boundaries

```mermaid
%%{init: {"flowchart": {"nodeSpacing": 75, "rankSpacing": 75}}}%%
flowchart TD
    A[Current evidence] --> B{Confirmed NPC kin?}
    B -->|No| C[Leave unchanged]
    B -->|Yes| D{Exact role removable?}
    D -->|Protected or unknown| C
    D -->|Complete local absence| F[Close matching rows once]
    D -->|Native role present| G[Stage repair for this world]
    G --> H{Bridge result}
    H -->|Verified| F
    H -->|Incomplete| I[Retry only verified remaining work]
    I --> H
    H -->|Protected or stale| J[Retire request without revocation]
```


A queued removal is an intent. Store its directed row IDs, role and replacement in the existing campaign command record. Strip local completion data from the wire. For a native operation, commit final history and the replacement in the acknowledgment transaction only for a matching verified result. Missing or partial proof leaves the intent pending. Protected or obsolete work ends without revocation. Rewind reopens the command and its source rows together. Recheck the exact role before any native level write.

For example, an oath and a protected romance may coexist. Remove only the oath and leave the romance and levels intact. If a clean snapshot first reveals the kinship, classify that disappearance before creating divorce memories. A later independent bond keeps its own lifecycle. Preserve the direction of each family label. Include the friendship cap in simulation and lookup, leaving unrelated scores unchanged.

Missing proof after restart can require another tick. An explicit incompatible profile instead uses native evidence. Neither a reverse child list nor a mother slot can stand in for a required father slot.

**Loaded world identity.** Each WorldSession supplies one opaque `repairSnapshotId` across day captures. Server echoes it on each repair. Polling and incomplete retries may cross midnight. Bridge retains progress by command ID until world exit, then clears it. Reload, rewind and player change create a new world. Missing or mismatched IDs cannot authorize removal. Recheck live guards on every attempt. An absent role alone never authorizes new writes. The ID cannot distinguish an identical bond removed and recreated between observations.
