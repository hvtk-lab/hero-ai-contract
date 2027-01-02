package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.event.DayTickEvent
import kotlinx.serialization.SerializationException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class NativeHeroIdentityTest {
    @Test
    fun roundTripsPopulatedEmptyAndUnavailableDayTickHeroIdentities() {
        val replacements = linkedMapOf(
            HeroId("WJ10112") to HeroId("WJ9"),
            HeroId("WJ10109") to HeroId("WJ5"),
            HeroId("WJ1029215") to HeroId("WJ0"),
            HeroId("WJ10199") to HeroId("WJ10"),
        )
        val populated = DayTickEvent(
            date = GameDate(200, 6, 14),
            heroes = emptyList(),
            heroIdentities = NativeHeroIdentitySnapshot(replacements),
        )
        val encoded = ContractJson.encodeToString(DayTickEvent.serializer(), populated)
        assertTrue(encoded.contains(""""heroIdentities":{"replacements":{"WJ10112":"WJ9","WJ10109":"WJ5","WJ1029215":"WJ0","WJ10199":"WJ10"}}"""))
        assertEquals(populated, ContractJson.decodeFromString(DayTickEvent.serializer(), encoded))

        val confirmedEmpty = DayTickEvent(
            date = GameDate(200, 6, 14),
            heroes = emptyList(),
            heroIdentities = NativeHeroIdentitySnapshot(emptyMap()),
        )
        val emptyJson = ContractJson.encodeToString(DayTickEvent.serializer(), confirmedEmpty)
        assertTrue(emptyJson.contains(""""heroIdentities":{"replacements":{}}"""))
        assertEquals(confirmedEmpty, ContractJson.decodeFromString(DayTickEvent.serializer(), emptyJson))

        val unavailable = DayTickEvent(date = GameDate(200, 6, 14), heroes = emptyList())
        val unavailableJson = ContractJson.encodeToString(DayTickEvent.serializer(), unavailable)
        assertFalse(unavailableJson.contains("heroIdentities"))
        assertNull(ContractJson.decodeFromString(DayTickEvent.serializer(), unavailableJson).heroIdentities)

        val explicitNullJson = """{"date":{"year":200,"month":6,"day":14},"heroes":[],"heroIdentities":null}"""
        assertNull(ContractJson.decodeFromString(DayTickEvent.serializer(), explicitNullJson).heroIdentities)
    }

    @Test
    fun rejectsMissingReplacementsFieldAndBlankIds() {
        assertFailsWith<SerializationException> {
            ContractJson.decodeFromString(
                DayTickEvent.serializer(),
                """{"date":{"year":200,"month":6,"day":14},"heroes":[],"heroIdentities":{}}""",
            )
        }
        assertFailsWith<IllegalArgumentException> {
            NativeHeroIdentitySnapshot(mapOf(HeroId("") to HeroId("WJ0")))
        }
        assertFailsWith<IllegalArgumentException> {
            NativeHeroIdentitySnapshot(mapOf(HeroId("WJ10112") to HeroId("  ")))
        }
    }

    @Test
    fun preservesDistinctCampaignMappingsForSharedRuntimeWj0() {
        val caoCao = ContractJson.decodeFromString(
            DayTickEvent.serializer(),
            """{"date":{"year":200,"month":6,"day":14},"heroes":[],"heroIdentities":{"replacements":{"WJ1029215":"WJ0"}}}""",
        )
        val maChao = ContractJson.decodeFromString(
            DayTickEvent.serializer(),
            """{"date":{"year":200,"month":6,"day":14},"heroes":[],"heroIdentities":{"replacements":{"WJ11049":"WJ0"}}}""",
        )
        assertEquals(HeroId("WJ0"), assertNotNull(caoCao.heroIdentities).replacements[HeroId("WJ1029215")])
        assertEquals(HeroId("WJ0"), assertNotNull(maChao.heroIdentities).replacements[HeroId("WJ11049")])
    }
}
