# Social bonds and evidence of success

## Sworn brotherhood

**Confirmed in the 2026-12-21 Profile check.** Liu Bei, Guan Yu and Zhang Fei
showed one sworn relationship per pair without a separate friendship level.
Zhou Yu and Cao Zhen showed a second friendship row after navigation when the
mod added a level. After the fix the profile showed a single sworn row across
eight consecutive panel builds. See the [reproduction and controls](https://github.com/hvtk-lab/game-bridge/blob/cc7b0ee8b080d6fa9c1af02528032c2f4b203166/docs/native/investigations/sworn-bond-duplicates.md).

**Inferred.** The absence of a level on a sworn pair can be legitimate.
Adding one to complete the pair can change what the player sees.

**Unknown.** The test did not isolate whether the accompanying tier adjustment
was necessary or verify persistence across reload.

## Romance and marriage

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

**Inferred.** Acceptance, execution on the intended partner and persistence
are separate observations. A ceremony playing to completion cannot by itself
confirm a relationship change.

**Unknown.** The player probe did not establish how NPC-only romance or
bond removal works. See the [domain model](../../architecture/relationship-domain.md)
for the distinction between proposed and effective relationships.
