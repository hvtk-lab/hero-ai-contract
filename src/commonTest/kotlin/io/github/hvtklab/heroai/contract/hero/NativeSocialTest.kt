package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.event.DayTickEvent
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull

class NativeSocialTest {
    private val a = HeroId("a")
    private val b = HeroId("b")

    @Test
    fun legacyTickHasNoObservations() {
        val tick = ContractJson.decodeFromString<DayTickEvent>(
            """{"date":{"year":201,"month":2,"day":12},"heroes":[{"heroId":"a","name":"A"}]}"""
        )
        assertNull(tick.partnerNames)
        assertNull(tick.heroes.single().nativeSocial)
        val json = ContractJson.encodeToString(tick)
        assertFalse("nativeSocial" in json)
        assertFalse("partnerNames" in json)
    }

    @Test
    fun directionalLevelsAreIndependentOfPlayerTypeAndMetrics() {
        val rows = listOf(
            HeroSnapshot(a, "A", nativeSocial = NativeSocialDto(outgoingLevels = mapOf(b to -3))),
            HeroSnapshot(b, "B", nativePlayerMetrics = RelationMetrics(favor = -350),
                playerRelation = RelationType.STRANGER,
                nativeSocial = NativeSocialDto(NativePlayerProgressDto(0, -3, -350), emptyMap())),
        )
        val decoded = ContractJson.decodeFromString<List<HeroSnapshot>>(ContractJson.encodeToString(rows))
        assertEquals(rows, decoded)
        assertNull(decoded.last().nativeSocial!!.outgoingLevels!![a])
    }

    @Test
    fun missingEmptyAndZeroAreDistinctAndUnknownCodesSurvive() {
        val values = listOf(
            NativeSocialDto(),
            NativeSocialDto(outgoingLevels = emptyMap()),
            NativeSocialDto(NativePlayerProgressDto(99, 8, 123), mapOf(b to 0)),
        )
        val decoded = ContractJson.decodeFromString<List<NativeSocialDto>>(ContractJson.encodeToString(values))
        assertEquals(values, decoded)
    }

    @Test
    fun rejectSelfReferences() {
        assertFailsWith<IllegalArgumentException> {
            HeroSnapshot(a, "A", nativeSocial = NativeSocialDto(outgoingLevels = mapOf(a to 0)))
        }
        assertFailsWith<IllegalArgumentException> {
            HeroSnapshot(a, "A", nativeSocial = NativeSocialDto(
                rolesByPartner = mapOf(a to setOf(NativePartnerRole.CHILD))))
        }
    }
}
