package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PreBirthDeathWireTest {
    @Test
    fun roundTripsPopulatedEmptyAndUnavailablePreBirthDeathHeroIds() {
        val populated = DayTickEvent(
            date = GameDate(200, 6, 14),
            heroes = listOf(HeroSnapshot(heroId = HeroId("WJ10001"), name = "Cao Cao")),
            deceasedHeroIds = setOf(HeroId("WJ10136"), HeroId("WJ10819")),
            preBirthDeathHeroIds = setOf(HeroId("WJ1005215"), HeroId("WJ1000115"), HeroId("WJ1014415")),
        )
        val encoded = ContractJson.encodeToString(DayTickEvent.serializer(), populated)
        assertTrue(encoded.contains(""""preBirthDeathHeroIds":["WJ1005215","WJ1000115","WJ1014415"]"""))
        assertEquals(populated, ContractJson.decodeFromString(DayTickEvent.serializer(), encoded))

        val confirmedEmpty = DayTickEvent(
            date = GameDate(200, 6, 14),
            heroes = emptyList(),
            deceasedHeroIds = emptySet(),
            preBirthDeathHeroIds = emptySet(),
        )
        val emptyJson = ContractJson.encodeToString(DayTickEvent.serializer(), confirmedEmpty)
        assertTrue(emptyJson.contains(""""preBirthDeathHeroIds":[]"""))
        assertEquals(confirmedEmpty, ContractJson.decodeFromString(DayTickEvent.serializer(), emptyJson))

        val unavailable = DayTickEvent(date = GameDate(200, 6, 14), heroes = emptyList())
        val unavailableJson = ContractJson.encodeToString(DayTickEvent.serializer(), unavailable)
        assertFalse(unavailableJson.contains("preBirthDeathHeroIds"))
        assertNull(ContractJson.decodeFromString(DayTickEvent.serializer(), unavailableJson).preBirthDeathHeroIds)

        val explicitNullJson = """{"date":{"year":200,"month":6,"day":14},"heroes":[],"preBirthDeathHeroIds":null}"""
        assertNull(ContractJson.decodeFromString(DayTickEvent.serializer(), explicitNullJson).preBirthDeathHeroIds)
    }

    @Test
    fun rejectsBlankIdsAndConflictingSetOverlapsWhileAllowingLegacyActiveDeceasedOverlap() {
        assertFailsWith<IllegalArgumentException> {
            ContractJson.decodeFromString(
                DayTickEvent.serializer(),
                """{"date":{"year":200,"month":6,"day":14},"heroes":[],"preBirthDeathHeroIds":[""]}""",
            )
        }
        assertFailsWith<IllegalArgumentException> {
            ContractJson.decodeFromString(
                DayTickEvent.serializer(),
                """{"date":{"year":200,"month":6,"day":14},"heroes":[],"deceasedHeroIds":["WJ1005215"],"preBirthDeathHeroIds":["WJ1005215"]}""",
            )
        }
        assertFailsWith<IllegalArgumentException> {
            ContractJson.decodeFromString(
                DayTickEvent.serializer(),
                """{"date":{"year":200,"month":6,"day":14},"heroes":[{"heroId":"WJ1005215","name":"Cao Kai"}],"preBirthDeathHeroIds":["WJ1005215"]}""",
            )
        }

        // Legacy active + deceasedHeroIds overlap remains allowed (active wins on Server).
        val legacyOverlap = DayTickEvent(
            date = GameDate(200, 6, 14),
            heroes = listOf(HeroSnapshot(heroId = HeroId("WJ10001"), name = "Cao Cao")),
            deceasedHeroIds = setOf(HeroId("WJ10001")),
        )
        assertEquals(setOf(HeroId("WJ10001")), legacyOverlap.deceasedHeroIds)
    }
}
