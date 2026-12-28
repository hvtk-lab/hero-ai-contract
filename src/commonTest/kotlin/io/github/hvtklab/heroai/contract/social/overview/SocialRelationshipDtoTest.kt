package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.model.KinshipKind
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SocialRelationshipDtoTest {
    @Test
    fun roundTripsNegativeRelationLevelAndOptionalAxes() {
        val dto = SocialRelationshipDto(
            heroA = HeroRef(HeroId("hero_caocao"), "Cao Cao"),
            heroB = HeroRef(HeroId("hero_dongzhuo"), "Dong Zhuo"),
            metrics = RelationMetrics(favor = -193),
            relationLevel = RelationLevel.GRUDGE,
        )

        val encoded = ContractJson.encodeToString(dto)
        val decoded = ContractJson.decodeFromString<SocialRelationshipDto>(encoded)
        assertEquals(dto, decoded)
        assertNull(decoded.specialRole)
        assertNull(decoded.relationStage)
        assertEquals(-2, decoded.relationLevel?.tier)
    }

    @Test
    fun roundTripsSpecialRoleStageAndLevelSeparately() {
        val dto = SocialRelationshipDto(
            heroA = HeroRef(HeroId("hero_a"), "Hero A"),
            heroB = HeroRef(HeroId("hero_b"), "Hero B"),
            metrics = RelationMetrics(favor = 1200, respect = 300, gratitude = 200, approval = 100),
            specialRole = SpecialRelationType.SWORN_BOND,
            relationStage = RelationStage.GOOD_BROTHER,
            relationLevel = RelationLevel.KINDRED,
        )

        val encoded = ContractJson.encodeToString(dto)
        val decoded = ContractJson.decodeFromString<SocialRelationshipDto>(encoded)
        assertEquals(dto, decoded)
        assertEquals(SpecialRelationType.SWORN_BOND, decoded.specialRole)
        assertEquals(RelationStage.GOOD_BROTHER, decoded.relationStage)
        assertEquals(RelationLevel.KINDRED, decoded.relationLevel)
        assertNull(decoded.kinshipKind)
    }

    @Test
    fun roundTripsOptionalKinshipKindSeparatelyFromSpecialRole() {
        val dto = SocialRelationshipDto(
            heroA = HeroRef(HeroId("WJ10001"), "Cao Cao"),
            heroB = HeroRef(HeroId("WJ10031"), "Cao Ren"),
            metrics = RelationMetrics(favor = 500),
            kinshipKind = KinshipKind.CLANMATE,
        )

        val encoded = ContractJson.encodeToString(dto)
        val decoded = ContractJson.decodeFromString<SocialRelationshipDto>(encoded)
        assertEquals(dto, decoded)
        assertNull(decoded.specialRole)
        assertEquals(KinshipKind.CLANMATE, decoded.kinshipKind)
    }
}
