# Resolve native hero identities (Milestone 2 · F1)

## Why

Steam QA on Milestone 2 (`Contract b64819d`, `Bridge 963b997`, `Server 82da7dc`, `Companion e3f3309`, build `27142855`) reproduced duplicate officers in Social Lookup: for Cao Pi (`WJ10104`), Cao Zhi appeared twice (`WJ10112` `DECEASED` `Full Brother` and `WJ9` `ACTIVE` `Full Sibling`), and 11 such duplicate pairs inflated Cao Pi's Family list from 26 to 37 rows.

The native game maintains a verified static replacement dictionary (`FDJBDOAONLG.GNHKEFIMIMC`, `Dictionary<string,string>`) mapping dynamically spawned historical officer IDs to their campaign-local runtime IDs (e.g., `WJ10112 -> WJ9` in Cao Cao's campaign, `WJ11049 -> WJ0` in Ma Chao's campaign). Because Bridge did not capture this mapping and Server keyed evidence, directory, and Lookup rows purely by raw ID, both the historical ID and runtime ID survived as separate candidates.

This change is a post-merge Milestone 2 follow-up linking Milestone 2, Contract `#65`/`#66`/`#68`/`#69`/`#81`, and Server `#68`.

## What Changes

- **Contract (`3.1.0`, protocol v3 minor — D7):** Add `NativeHeroIdentitySnapshot(replacements: Map<HeroId, HeroId>)` and trailing optional `DayTickEvent.heroIdentities: NativeHeroIdentitySnapshot? = null` (with C# mirror and golden JSON fixtures). Keep protocol v3 (`explicitNulls = false`, unknown keys ignored on older peers); F1 acceptance runs on matched peers supporting `heroIdentities`.
- **Bridge:** Read `FDJBDOAONLG.GNHKEFIMIMC` read-only on the game thread alongside the DayTick roster in `NativeWorldBindings` / `WorldLifecycleCoordinator`. Distinguish unavailable (`null`), confirmed empty (`{}`), and populated maps; never infer aliases from names, parents, gender, or death flags.
- **Server (Room v13 → v14):** Persist campaign-scoped, cutoff-aware `hero_identity_aliases` and `hero_identity_coverage` without rewriting existing keys in `relationships`, `social_bonds`, `family_evidence_*`, `hero_directory`, or `pending_commands` (D3, D5). Rewind both tables in `SessionService`.
- **World Context & Family Graph:** Build an immutable `HeroIdentityResolver` once per transaction in `WorldContextLoader.evidence` (D6) and normalize owner/target/candidates in family kinship traversal, Lookup projection, `ProposalEligibility`, `Crush`, `KinshipRepair`, and shared-child checks, while keeping historical IDs for `ScenarioProofStore` and curated Cao/Xiahou verification.
- **Write Fence:** Verify canonical runtime ID, snapshot, and active guards before enqueueing and before native writes; never retarget pending commands or reuse stale ACKs across alias changes (D4).

## Impact

- Affected specs: `native-social-observations`, `personal-relationships`
- Affected repos: `hero-ai-contract`, `game-bridge`, `hero-ai-server` (and `game-companion` parity verification)
- Out of scope: `+1` formatting (F4), label shortening (F5), `+1100` score rules (F6), DB retention, campaign key changes, and modifying native saves.
