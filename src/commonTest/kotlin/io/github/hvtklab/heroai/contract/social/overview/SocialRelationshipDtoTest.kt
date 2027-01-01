package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactCategory
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactCode
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactDto
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactStatus
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.FamilyEvidenceSource
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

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
        assertFalse("specialRole" in encoded)
        val decoded = ContractJson.decodeFromString<SocialRelationshipDto>(encoded)
        assertEquals(dto, decoded)
        assertNull(decoded.bond)
        assertTrue(decoded.familyFacts.isEmpty())
        assertNull(decoded.relationStage)
        assertEquals(-2, decoded.relationLevel?.tier)
    }

    @Test
    fun roundTripsBondFamilyFactsStageAndLevelSeparately() {
        val dto = SocialRelationshipDto(
            heroA = HeroRef(HeroId("hero_a"), "Hero A"),
            heroB = HeroRef(HeroId("hero_b"), "Hero B"),
            metrics = RelationMetrics(favor = 1200, respect = 300, gratitude = 200, approval = 100),
            bond = BondType.SWORN_BOND,
            familyFacts = listOf(
                LookupFactDto(
                    category = LookupFactCategory.FAMILY,
                    code = LookupFactCode.BROTHER,
                    source = FamilyEvidenceSource.LIVE,
                    status = LookupFactStatus.ACTIVE,
                ),
            ),
            relationStage = RelationStage.GOOD_BROTHER,
            relationLevel = RelationLevel.KINDRED,
        )

        val encoded = ContractJson.encodeToString(dto)
        assertFalse("specialRole" in encoded)
        val decoded = ContractJson.decodeFromString<SocialRelationshipDto>(encoded)
        assertEquals(dto, decoded)
        assertEquals(BondType.SWORN_BOND, decoded.bond)
        assertEquals(LookupFactCode.BROTHER, decoded.familyFacts.single().code)
        assertEquals(RelationStage.GOOD_BROTHER, decoded.relationStage)
        assertEquals(RelationLevel.KINDRED, decoded.relationLevel)
    }
}
