package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.model.HeroRelationLevel
import io.github.hvtklab.heroai.contract.social.model.HeroRelationType
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SocialRelationshipDtoTest {
    @Test
    fun roundTripsHostileWithNegativeMetricsAndRelationLevel() {
        val dto = SocialRelationshipDto(
            heroA = HeroRef(HeroId("hero_caocao"), "Cao Cao"),
            heroB = HeroRef(HeroId("hero_dongzhuo"), "Dong Zhuo"),
            relationType = HeroRelationType.HOSTILE,
            metrics = RelationMetrics(favor = -193),
            relationLevel = HeroRelationLevel.GRUDGE,
        )

        val encoded = ContractJson.encodeToString(dto)
        val decoded = ContractJson.decodeFromString<SocialRelationshipDto>(encoded)
        assertEquals(dto, decoded)
        assertEquals(-2, decoded.relationLevel?.tier)
    }

    @Test
    fun deserializesLegacyPayloadWithoutRelationLevel() {
        val legacyJson = """
            {
              "heroA": { "heroId": "hero_a", "name": "Hero A" },
              "heroB": { "heroId": "hero_b", "name": "Hero B" },
              "relationType": "FRIEND",
              "metrics": { "favor": 320, "respect": 0, "gratitude": 0, "approval": 0 }
            }
        """.trimIndent()

        val decoded = ContractJson.decodeFromString<SocialRelationshipDto>(legacyJson)
        assertEquals(HeroRelationType.FRIEND, decoded.relationType)
        assertEquals(320, decoded.metrics.total)
        assertNull(decoded.relationLevel)
    }
}
