# Sworn Brotherhood: NPC ↔ NPC Duplicate Display

Status: root cause fixed on `main` (bridge PR #55); several verification
items still open. **Fact**, unless marked *Inference* / `?`.

- Game build surveyed: app `3020510`, Unity `2021.3.43f1c1`, metadata v31.
- Native control pair (UI-recognized sworn): Liu Bei ↔ Guan Yu ↔ Zhang Fei.
- Mod pair with the symptom: Zhou Yu ↔ Cao Zhen (also Cao Pi ↔ Cao Zhen,
  Cao Zhen ↔ Zhou Tai, Zhou Yu ↔ Jiang Qin — same symptom).

## Worksheet (A → B and B → A kept separate)

| Observation | Native trio | Bridge pair | Reading |
|---|---|---|---|
| Sworn dict `CBNFNNLDMML`@0x110 present | Yes, both directions | Yes, both directions | Write path present |
| Sworn dict value | `?` (tier score is separate) | Applied 100 (800 also tried, exonerated) | Value is not the cause |
| Spouse/lover dict `MMLDBKMOPMP`@0x118 | Empty | Empty | Not involved |
| Spouse list `DNHEHPOACFA`@0x120 | Empty | Empty | Not involved |
| Level dict `CDGIJNJECOF`@0x128 entry | Absent (native sworn pairs carry none) | Apply: absent. **Panel postfix wrote 5; it persisted in save** | **Cause** — the apply-path check missed a second promotion site |
| Relation-entry list `GACLFBJHNHH`@0x100 | Empty | Empty, incl. after click-navigation | Exonerated |
| Brother/category stage | `?` | Unset, still duplicated | Exonerated |
| Hero lists / favor | count=0 both | count=0 both | Exonerated |
| Tier definition index `BGJEFHOKDCC`@0x58 slot 1 | 6 both sides | 5 both sides at apply; stamped to 6 by fix | Correlated, **necessity `?`** |
| Tier score `ILJFHKOMGJA`@0x50 slot 1 | 8080 (Liu Bei) | 6064 (Zhou Yu) | Correlates with definition |
| Profile → Connections | Sworn once, stable through clicks | Once on first open; twice after click-navigation. **After fix: once on 8 consecutive builds** | Two row sources: sworn dict + level entry |
| Officer List → Relations | `?` never traced | `?` | Still open |
| Relation to player | Unchanged | Unchanged | No singleton leak observed |

## Verdict (2026-12-21, in-game proven)

The root cause was our own code, not the tier tables. `NormalizeSworn` calls
`TrackPair`, which put NPC pairs into `restoredPairs`. The panel-build
postfix (`RelationsBuilt`) and the lookup postfix (`RelationLookup`) then ran
the player-path `PromoteLevel` for those pairs, writing level **5** into
`CDGIJNJECOF`. The native builder adds a "Best Friend" row from that level
entry beside the "Sworn Bond" row from the sworn dict. Because the postfix
runs *after* the native row build, the first open showed once and every
later build showed twice; the level entry then persisted in the save, so
later sessions duplicated even with promotion off.

Fix (on `main`): promotion is gated by `InvolvesPlayer` (local player on
either side); NPC pairs get stale level entries cleared (`ClearLevel`).
Evidence: 8 consecutive profile builds `rows=[Sworn Bond]`,
`menuLevel=<none>/<none>`, matching user visual check.

Two cautions for future work:

1. A native sworn pair legitimately has **no level entry**. Any generic
   reconciliation rule like `result.level = max(native.level, mod.level)`
   is therefore wrong for sworn pairs.
2. The tier-definition stamp (`SetSwornTier`, def 5 → 6) was present during
   the passing test; whether it is necessary is still `?`. The earlier
   "level exonerated" conclusion was wrong because it only checked the
   apply path, not the postfix — always check *every* writer of a storage
   row, including UI postfixes.

## Milestones T0–T7 status

| Milestone | Status |
|---|---|
| T0 before command | Captured late (after guesses); redo on a pre-inject save |
| T1 right after native call | Dictionary writes confirmed by dump |
| T2 after UI refresh | Was the failure point; **passes after fix** (8 single-row builds) |
| T3 day tick | Observed passively; tier tables still def 5 |
| T4 monthly | `?` |
| T5 save / T6 reload | `?` for the tier fix; reload must follow the fixed test |
| T7 load pre-sworn save | Planned: reload pre-sworn save → re-inject → end turn → click-navigate |

## Still open

- [ ] Tier stamp necessity (`SetSwornTier`) — present during passing test,
      untested without it.
- [ ] Bond survives day tick, monthly processing, save/reload (T3–T6) —
      untested for the tier fix.
- [ ] Loading a pre-sworn save carries no future bond/memory (T7).
- [ ] Retry creates no duplicate bond/journal entry.
- [ ] Confirm the NPC sworn bond on the server from a subsequent native
      snapshot. The bridge's command acknowledgement alone cannot establish
      that the bond persisted through a tick or reload.
- [ ] A stale snapshot cannot overwrite a valid result or reactivate
      completed commands.
- [ ] No unintended player/kin changes; no false blood relation (Brother
      was removed from the NPC path; the tier stamp is new surface to watch).
- [x] Absent vs explicit zero kept separate in dumps.
- [x] Bridge pair single-row both directions through click-navigation (T2);
      Officer List UI still `?`.

## Still missing: the native writer

The native writer that stamps `BGJEFHOKDCC[1]=6` (presumably the sworn
ceremony) has not been located; the current fix `SetSwornTier` in
`BondInterop.cs` mimics the end state. *Inference:* a ceremony-side call
exists in the decompile under the `OBMHKEHJGCK` ceremony path — verify the
call site before calling the fix traced.

## Investigation procedure

The companion protocol is pending merge into `game-bridge`. Its draft on
`docs/native-relationship-verification` at `docs/native/relationship-verification.md`
covers the worksheet template, T0–T7 milestones, symptom triage and checklist.
Findings traced while following it are recorded here and in the sibling
research files.
