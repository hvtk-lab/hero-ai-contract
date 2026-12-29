# Design references

These sources inform the [vision](../../vision/README.md). Examples from
other projects suggest questions for this game. Credit the creators when
applying an idea and check permissions before reusing any code or assets.

## What changes when a free hero enters service?

**Confirmed in the guide.** Reviewed the English in-game guide for
*Heroes' Vow: Three Kingdoms*, Steam build 27142855, on 2026-12-24.
To reproduce the reading, compare the guide topics below. This evidence
covers the rules described to players. No live save was used.

| Guide topic | What the guide describes |
|---|---|
| Travel and trade | Travel consumes stamina and affects mood. Local specialties can be bought cheaply. The best Commerce skill in the party affects prices, and trading can improve family Commerce Mastery. |
| Mercenary agreements and pacts | Joining a faction suspends Mercenary Agreements and Pacts of Faith. Their effects can resume when the hero becomes free again. |
| Domestic bulletins | Helping another officer can improve relations, create an obligation and contribute to that officer's merit. |
| Personal domestic work | An officer's main quarterly task and budget affect evaluation. Some activities also offer opportunities for study. |

**Inferred.** Taking office can cost a family a trading partner or suspend
a valuable agreement. A merchant and a serving officer may disagree about
who deserves credit for completing the same commission.

**Unknown.** Which of these decisions can an NPC initiate independently?
Which changes can be observed, attributed and verified after reload?
The guide alone leaves native execution and persistence unverified.

## Family holdings and personal funds

**Confirmed in the guide.** On the same build, compare the Family,
Private Estate and Family Technology lessons. They describe several
different interests in the same city.

| Topic | What the guide describes |
|---|---|
| Land and defense | Families favor their faction's territory when buying plots. Losing a city can cost them their holdings. Sufficient holdings support private barracks and troops that help defend the city. |
| Income and expertise | Private commercial buildings can pay the player personally. Family research uses family funds. Commerce Mastery benefits city tax revenue. |
| Relations between families | Amity, personal ties to the family head and shared interests contribute to the relationship score. Competition for land can divide allies. Better relations reduce the premium on property purchases and can unlock borrowing retainers. |
| Quarterly relationships | The player's standing with a family can improve or worsen personal relations with its retainers each quarter. |

**Inferred.** A family may have a reason to defend a particular city
even when its ruler wants troops elsewhere. A change in the player's
relationship with a retainer at a quarter boundary could have a family
cause. Timing alone cannot establish it.

**Unknown.** Do ordinary NPCs have persistent personal balances, receive
pay or rent, spend independently or trade between cities? The guide's
description of family holdings and player income leaves these questions
open. It also leaves open whether quarterly effects extend to NPC pairs.
The [integration approach](../../vision/native-game-integration.md)
explains how to handle partial evidence.

## Games and mods

The comparison questions below are design hypotheses. The linked sources
are the creators' descriptions, reviewed on 2026-12-24. They do not
establish compatibility or access to the same mechanics through the bridge.

### Heroes' Vow

| Work and creator | Question for our design |
|---|---|
| [铜雀台和华林园 · AI 幕僚议事](https://steamcommunity.com/sharedfiles/filedetails/?id=3844742851) by 尼哥 | How can advisers discuss the same situation while keeping distinct perspectives? |
| [軍師暗躍](https://steamcommunity.com/sharedfiles/filedetails/?id=3859744226) by Toki | What happens to a delayed mission when the adviser is dismissed before reporting back? |
| [FamilyExpansion](https://steamcommunity.com/sharedfiles/filedetails/?id=3853176297) by noreen | Which advantages and obligations should pass to the next generation? |
| [笑谈三国](https://steamcommunity.com/sharedfiles/filedetails/?id=3801918423) by HONG LANG | When should an officer initiate a conversation based on shared history? |
| [Petition by Letter](https://steamcommunity.com/sharedfiles/filedetails/?id=3854667122) by Longmen365 | How does a distant subordinate seek permission to leave service? |
| [Smooth Tweaks · Core](https://steamcommunity.com/sharedfiles/filedetails/?id=3860662482) by Grim | Which controls help players choose individual changes and understand their effects? |

### Other strategy games

| Work and creator | Question for our design |
|---|---|
| Crusader Kings III · [Roads to Power](https://www.paradoxinteractive.com/games/crusader-kings-iii/add-ons/crusader-kings-iii-roads-to-power) and [Friends & Foes](https://www.paradoxinteractive.com/games/crusader-kings-iii/add-ons/crusader-kings-iii-friends-and-foes) by Paradox | How can a wandering career build standing, and how can one slight become a family feud? |
| Europa Universalis V · [Tinto Talks 122](https://steamcommunity.com/games/3450310/announcements/detail/693145389614760094) by Paradox Tinto | How can routes and governors explain differences in a ruler's practical reach? |
| Total War: Three Kingdoms · [190 Expanded Overhaul](https://steamcommunity.com/sharedfiles/filedetails/?id=3010906135) by Rewan, Ironictw1st and Ironic, with [Rewan and Ironic's guide](https://steamcommunity.com/sharedfiles/filedetails/?id=3305148343) | How do salaries, appointments and relationships interact over a campaign? |
| Total War: Three Kingdoms · [Better AI Templates](https://steamcommunity.com/sharedfiles/filedetails/?id=1895244273) by Alex Zhao | How should a commander weigh unit quality, cost and availability before a campaign? |
