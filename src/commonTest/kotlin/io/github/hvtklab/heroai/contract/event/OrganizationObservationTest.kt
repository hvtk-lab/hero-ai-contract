package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.ClanId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeClanSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeHouseholdSnapshot
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull

class OrganizationObservationTest {
    @Test
    fun legacyDayTickDecodesWithOrganizationObservationsUnavailable() {
        val legacyJson = """{"type":"day_tick","date":{"year":0,"month":4,"day":7},"heroes":[{"heroId":"h1","name":"Hero"}]}"""
        val decoded = ContractJson.decodeFromString<BridgeEvent>(legacyJson) as DayTickEvent
        assertNull(decoded.scenarioClans)
        assertNull(decoded.liveClans)
        assertNull(decoded.playerHousehold)
    }

    @Test
    fun preservesNullUnavailableVersusEmptyConfirmedAbsenceAndConcurrentMembership() {
        val player = HeroId("player-A")
        val borrowed = HeroId("borrowed-B")
        val clanHead = HeroId("head-C")
        val clanId = ClanId("GI1001")

        val tick = DayTickEvent(
            date = GameDate(0, 4, 7),
            heroes = listOf(HeroSnapshot(player, "Player")),
            scenarioClans = emptyMap(),
            liveClans = mapOf(
                clanId to NativeClanSnapshot(
                    headHeroId = clanHead,
                    memberHeroIds = setOf(clanHead, borrowed),
                ),
            ),
            playerHousehold = NativeHouseholdSnapshot(
                principalHeroId = player,
                retainerHeroIds = setOf(borrowed),
                borrowedRetainerHeroIds = null,
            ),
        )
        val encoded = ContractJson.encodeToString<BridgeEvent>(tick)
        assertFalse(encoded.contains("borrowedRetainerHeroIds"))
        val decoded = ContractJson.decodeFromString<BridgeEvent>(encoded) as DayTickEvent
        assertEquals(tick, decoded)
        assertEquals(emptyMap(), decoded.scenarioClans)
        assertNull(decoded.playerHousehold?.borrowedRetainerHeroIds)
    }

    @Test
    fun rejectsBlankClanIdAndPrincipalSelfRetainer() {
        assertFailsWith<IllegalArgumentException> { ClanId("  ") }
        val player = HeroId("player-A")
        assertFailsWith<IllegalArgumentException> {
            NativeHouseholdSnapshot(principalHeroId = player, retainerHeroIds = setOf(player))
        }
        assertFailsWith<IllegalArgumentException> {
            NativeHouseholdSnapshot(principalHeroId = player, borrowedRetainerHeroIds = setOf(player))
        }
    }
}
