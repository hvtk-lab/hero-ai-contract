package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.ClanId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeClanSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeHouseholdSnapshot
import kotlin.test.Test

class OrganizationGoldenFixtureTest {
    @Test
    fun organizationEvidenceReplay() {
        val player = HeroId("principal-P")
        val clanHead = HeroId("head-H")
        val borrowed = HeroId("borrowed-B")
        val retainer = HeroId("retainer-R")
        val departed = HeroId("departed-D")
        val clanA = ClanId("GI1001")
        val clanB = ClanId("GI1002")

        val scenarioClans = mapOf(
            clanA to NativeClanSnapshot(memberHeroIds = setOf(clanHead, borrowed)),
            clanB to NativeClanSnapshot(memberHeroIds = setOf(departed)),
        )

        val day100 = DayTickEvent(
            date = GameDate(0, 4, 7),
            heroes = listOf(HeroSnapshot(player, "P"), HeroSnapshot(retainer, "R")),
            scenarioClans = scenarioClans,
            liveClans = mapOf(
                clanA to NativeClanSnapshot(headHeroId = clanHead, memberHeroIds = setOf(clanHead, borrowed)),
            ),
            playerHousehold = NativeHouseholdSnapshot(
                principalHeroId = player,
                retainerHeroIds = setOf(retainer, departed, borrowed),
                borrowedRetainerHeroIds = setOf(borrowed),
            ),
        )
        // Day 101: failed live clan read (null) and failed retainer read (null) leave prior evidence intact.
        val day101 = DayTickEvent(
            date = GameDate(0, 4, 8),
            heroes = listOf(HeroSnapshot(player, "P"), HeroSnapshot(retainer, "R")),
            liveClans = null,
            playerHousehold = NativeHouseholdSnapshot(
                principalHeroId = player,
                retainerHeroIds = null,
                borrowedRetainerHeroIds = null,
            ),
        )
        // Day 102: complete live household omits departed-D and borrowed-B; borrowed-B remains in live clanA.
        val day102 = DayTickEvent(
            date = GameDate(0, 4, 9),
            heroes = listOf(HeroSnapshot(player, "P"), HeroSnapshot(retainer, "R")),
            liveClans = mapOf(
                clanA to NativeClanSnapshot(headHeroId = clanHead, memberHeroIds = setOf(clanHead, borrowed)),
            ),
            playerHousehold = NativeHouseholdSnapshot(
                principalHeroId = player,
                retainerHeroIds = setOf(retainer),
                borrowedRetainerHeroIds = emptySet(),
            ),
        )

        val batch = BridgeSendEventsRequest(
            campaignKey = CampaignKey("example-org"),
            events = listOf(day100, day101, day102),
            sessionEpoch = 1,
            batchSequence = 1,
        )
        assertMatchesGoldenFixture(
            "organization-replay.json",
            batch,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeSendEventsRequest>(it) },
        )
    }
}
