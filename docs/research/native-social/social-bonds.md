# Social bonds and evidence of success

## Research question

When does a visible bond provide evidence of a successful change?

## Scope and provenance

The December 2026 checks below compare profile displays and individual pair outcomes. The cited reports describe their controls.

## Observations

The [observation requirements](../../../openspec/specs/native-social-observations/spec.md) describe the wire guarantees. The cases below record what individual checks established.

### Sworn brotherhood

**Confirmed in the 2026-12-21 Profile check.** Liu Bei, Guan Yu and Zhang Fei
showed one sworn relationship per pair without a separate friendship level.
Zhou Yu and Cao Zhen showed a second friendship row after navigation when the
mod added a level. After the fix the profile showed a single sworn row across
eight consecutive panel builds. See the [reproduction and controls](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/sworn-bond-duplicates.md).

**Inferred.** The absence of a level on a sworn pair can be legitimate.
Adding one to complete the pair can change what the player sees.

**Unknown.** The test did not isolate whether the accompanying tier adjustment
was necessary or verify persistence across reload.

### Romance and marriage

**Confirmed in the 2026-12-22 Yuan Shao probe.** An existing spouse appeared
in both romance and marriage records. The pair had different stages in opposite
directions. The server recorded acceptance for Wang Yi and Qin Luofu while
the game showed neither intended bond. One event had an empty target and the
other chose a different partner. See the [target-resolution evidence](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/romance-target-resolution.md).

**Confirmed statically (2026-12-26, `GameEvent.json` + `PHGCCAEHCHB.GFHCLLNLBGK` ISIL).**
Native `RelationUp` (`eventType=200`) distinguishes two separate pre-marriage
romantic roles before `Couple` (`stage=11`, `SPOUSE`):

- `BELOVED` (`stage=10` `GIRLFRIEND`, 恋人, `event 1172008` `option=1`, `UI_RelationUI.OpenUI(2)`, achievement `#8`): official unmarried romantic partner.
- `LOVER` (`stage=14` `LOVER`, 情人, `event 1197308` `option=2`, `UI_RelationUI.OpenUI(3)`, achievement `#9`): extramarital romantic partner when married; adds `+50` to the romance dictionary without adding to the spouse list.
- `SPOUSE` (`stage=11` `COUPLE`, 夫妻, wedding `option=3`, `UI_RelationUI.OpenUI(0)`, achievement `#10`): adds `+50` (floored at `700`) to the romance dictionary and writes both partners to the spouse list.

Both `BELOVED` and `LOVER` share the same native romance dictionary without a
spouse-list entry, so player-pair observations distinguish them via `stage`
(`GIRLFRIEND` vs `LOVER`) while ordinary NPC-NPC dictionary entries lack a
native stage field. Additionally, live shadow reconciliation on `S10202`
confirmed that deceased historical spouses (e.g. Sun Jian `WJ10038`, died 192)
remain inside runtime spouse storage for living widows (`WJ10039`, `WJ11001`);
the game UI hides deceased partners rather than removing dictionary entries.

**Confirmed in live UI tooltips (2026-12-26, Steam build 27142855, Wu Guotai `WJ10039`):**

| Native action | Minimum gate | Effects & scaling | Re-bond restriction |
|---|---|---|---|
| **Love Confession** | Level 2 + adult | Promotes to `Beloved`; +50% interaction bonus; Score cap rises to `1200`; unlocks Romantic interactions. Success scales with Total Score, player-to-target CHA ratio, and target `Romantic` stacks. | Blocked if previously divorced or broke an oath with the target. |
| **Propose** | Level 4 + adult + unmarried | Promotes to `Spouse`; removes Score cap; shares wealth; unlocks Romantic interactions & Three Battles Spouse Skill. **Does not require `Beloved`/`Lover` first** (tooltip notes raising Score as `Beloved`/`Lover` first improves odds). Success scales with Total Score and CHA ratio. | Blocked if previously divorced or severed ties with the target. |
| **Swear Brotherhood** | Level 4 | Promotes to sworn sibling; removes Score cap; shares wealth; grants Three Battles Oath Skill. Success scales with Total Score. | Blocked if previously divorced or severed ties with the target. |

**Confirmed in live NPC-NPC check (2026-12-26, `Zhang He WJ10008 ↔ Yuan Sique WJ10981`):**
- Because NPC-NPC entries in `MMLDBKMOPMP` (without `DNHEHPOACFA`) carry no native `stage` field, the Officer Profile showed `Lover` for this pair even though both heroes were unmarried. Only player pairs carry `NICEEFBKNMH` (`GirlFriend=10` vs `Lover=14`), enabling the native UI and bridge to distinguish `Beloved` from `Lover`.
- Stale friendship-tier rows in `CDGIJNJECOF` (`RelationLevels`) beside an NPC-NPC `MMLDBKMOPMP` bond produce duplicate cards in Profile → Connections (e.g., both `Yuan Sique — Lover` and `Yuan Sique — Good Friend`), matching the [sworn duplicate pattern](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/investigations/sworn-bond-duplicates.md). Removing `CDGIJNJECOF` on apply and during load sweep (`game-bridge#91`) removes the duplicate card.

**Inferred.** Acceptance, execution on the intended partner and persistence
are separate observations. A ceremony playing to completion cannot by itself
confirm a relationship change.

**Unknown.** The player probe did not establish how NPC-only romance or
bond removal works natively. See the [domain model](../../architecture/relationship-domain.md)
for the distinction between proposed and effective relationships.

## Interpretation

A duplicate row may reflect an additional friendship entry. The selected partner matters when interpreting a label.

## Limitations and unknowns

A single panel check cannot establish persistence after reload or identify every possible partner.

## Related architecture and specifications

[Relationship domain](../../architecture/relationship-domain.md) · [Observation guarantees](../../../openspec/specs/native-social-observations/spec.md)

## Sources

- [reproduction and controls](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/sworn-bond-duplicates.md)
- [target-resolution evidence](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/romance-target-resolution.md)
- [sworn duplicate pattern](https://github.com/hvtk-lab/game-bridge/blob/main/docs/native/investigations/sworn-bond-duplicates.md)
