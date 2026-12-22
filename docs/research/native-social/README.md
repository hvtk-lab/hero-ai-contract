# Native Social Research

These notes describe how the base game (Steam app `3020510`) stores and
resolves relationships and how the *Heroes Have Souls* mod interacts with
that state. They were consolidated from two untracked workspace files
(`native-social-research.md`, `native-social-worksheet.md`) and reconciled
against merged PRs and current `main` source. Claims are tagged **Fact**
unless marked *Inference* or `?` (not yet measured).

| File | Question it answers |
|---|---|
| [relationship-storage.md](./relationship-storage.md) | Where does each native relationship fact live, and which direction does it belong to? |
| [relationship-progression.md](./relationship-progression.md) | How do stage, level, thresholds and personality interact? |
| [sworn-brotherhood.md](./sworn-brotherhood.md) | Why did mod-applied NPC ↔ NPC sworn bonds display twice, and what is still open? |
| [romance-and-marriage.md](./romance-and-marriage.md) | What did the instrumented player-romance probe actually prove? |

Design decisions derived from this research live in
[ADR-0003](../../engineering/adr/0003-native-relationships.md) and
[TD-0002](../../engineering/technical-designs/0002-native-social-snapshots.md).

## Provenance and staleness

- **Fact** — Source chat "Trace sai lệch dữ liệu game và mod" (native
  tracing) and runtime dumps + Cpp2IL decompile on the build surveyed at the
  time: app `3020510`, Unity `2021.3.43f1c1`, metadata v31. Obfuscated
  symbols are per-build; re-verify declaring type, signature, overload and
  call sites on any new game build before reuse.
- **Fact** — The earlier research note said the sworn-bond storage was
  unknown. The worksheet (2026-12-21, in-game proven) superseded that:
  storage is now identified, see [sworn-brotherhood.md](./sworn-brotherhood.md).
  Where the two sources conflict, the worksheet and merged PRs win.
- **Fact** — TEMP diagnostics from bridge PR #54 (`PartnerDump`/`GroupDump`)
  are obsolete and intentionally not carried over.

## Regression cases carried over from tracing

| Case | Expected |
|---|---|
| Guo Tu → Zhang He | Antagonistic (−3) |
| Zhang He → Guo Tu | Absent (no entry) |
| Zhang He → Xun Chen | Good Friend (3) |
| Zhang He → Ju Shou | Friend (2) |
| Zhang He → Zhang Xiong | Child |
| Zhang Xiong → Zhang He | Father |
| Stranger type + level −3 | Can coexist |
| Stage None + total 1 | Acquainted (1) |

## Open questions (not yet traced)

- Officer List → Relations UI (`NEALICDLJEB`) was never traced; only Profile
  → Connections is understood.
- Is the tier-definition stamp (`SetSwornTier`, def 5 → 6) necessary, or
  does clearing the stale level entry alone fix the duplicate display?
- Which native writer stamps `BGJEFHOKDCC[1] = 6` during a real sworn
  ceremony? *Inference:* a ceremony-side call exists in the decompile under
  the `OBMHKEHJGCK` ceremony path — verify the call site before calling the
  current mimicry "traced".
- Player metric caps: the four player ↔ NPC counters (favor, respect,
  gratitude, approval) may have native minima/maxima, gain modifiers,
  progression thresholds and eligibility rules. These four mechanisms are
  easy to confuse and none is fully traced yet. Personality effects traced
  so far touch progression thresholds, not proven metric maxima. Until
  traced, track *actual* applied deltas and observed values; do not invent
  a mod-side cap formula.
- Player romance checks the native bond. How should the server confirm
  actual metric deltas and NPC ↔ NPC bonds from later snapshots? See
  [TD-0002](../../engineering/technical-designs/0002-native-social-snapshots.md).

## Bridge implementation references

| Change | Merged PR |
|---|---|
| NPC sworn normalization and duplicate rows | [#55](https://github.com/hvtk-lab/game-bridge/pull/55) |
| Romance target binding and bond verification | [#57](https://github.com/hvtk-lab/game-bridge/pull/57) |
| Native binding isolation | [#61](https://github.com/hvtk-lab/game-bridge/pull/61) |
| Ceremony opening speaker | [#62](https://github.com/hvtk-lab/game-bridge/pull/62) |

## Guardrail rule (worksheet-first)

> Before any code edit or install/test cycle aimed at a native bond/relation
> display bug, fill the worksheet in [sworn-brotherhood.md](./sworn-brotherhood.md)
> for a native-recognized control pair **and** the mod pair, both directions
> separately. If a storage row is `?`, the next action is dump/decompile —
> never a mutation guess (Brother stage, favor raise, level entry, bonded
> value). One hypothesis per install cycle, named in advance with the dump
> that would falsify it.
