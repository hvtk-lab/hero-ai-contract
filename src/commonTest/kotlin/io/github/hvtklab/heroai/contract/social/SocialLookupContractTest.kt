package io.github.hvtklab.heroai.contract.social

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.ClanId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.journal.SocialJournalDto
import io.github.hvtklab.heroai.contract.social.lookup.LookupCoverageNotice
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactCategory
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactCode
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactDto
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactStatus
import io.github.hvtklab.heroai.contract.social.lookup.LookupFilter
import io.github.hvtklab.heroai.contract.social.lookup.LookupLineage
import io.github.hvtklab.heroai.contract.social.lookup.LookupPartnerStatus
import io.github.hvtklab.heroai.contract.social.lookup.LookupSiblingCertainty
import io.github.hvtklab.heroai.contract.social.lookup.SocialLookupDto
import io.github.hvtklab.heroai.contract.social.lookup.SocialLookupRowDto
import io.github.hvtklab.heroai.contract.social.lookup.SocialLookupScoreDto
import io.github.hvtklab.heroai.contract.social.model.FamilyEvidenceSource
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SocialLookupContractTest {
    @Test
    fun distinguishesUnscoredFromMeasuredZeroAndAbsentFromEmptyLookup() {
        val journalOnly = SocialJournalDto()
        val encodedJournal = ContractJson.encodeToString(journalOnly)
        assertFalse(encodedJournal.contains("lookup"), "Absent lookup should omit field under explicitNulls = false")
        assertNull(ContractJson.decodeFromString<SocialJournalDto>(encodedJournal).lookup)

        val emptyLookup = SocialJournalDto(
            lookup = SocialLookupDto(
                selectedHeroId = HeroId("hero_alpha"),
                viewerHeroId = HeroId("hero_alpha"),
            ),
        )
        val decodedEmpty = ContractJson.decodeFromString<SocialJournalDto>(ContractJson.encodeToString(emptyLookup))
        assertNotNull(decodedEmpty.lookup)
        assertTrue(decodedEmpty.lookup.rows.isEmpty())

        val unscored = SocialLookupRowDto(
            partner = HeroRef(HeroId("hero_beta"), "Beta"),
            score = null,
            filters = setOf(LookupFilter.HOUSEHOLD),
            facts = listOf(
                LookupFactDto(
                    category = LookupFactCategory.HOUSEHOLD,
                    code = LookupFactCode.BORROWED_RETAINER,
                    source = FamilyEvidenceSource.LIVE,
                    status = LookupFactStatus.ACTIVE,
                ),
            ),
        )
        val measuredZero = SocialLookupRowDto(
            partner = HeroRef(HeroId("hero_gamma"), "Gamma"),
            partnerStatus = LookupPartnerStatus.DECEASED,
            score = SocialLookupScoreDto(
                metrics = RelationMetrics(favor = 0, respect = 0, gratitude = 0, approval = 0),
                relationLevel = RelationLevel.UNACQUAINTED,
            ),
            filters = setOf(LookupFilter.FAMILY),
            facts = listOf(
                LookupFactDto(
                    category = LookupFactCategory.FAMILY,
                    code = LookupFactCode.SIBLING,
                    source = FamilyEvidenceSource.SCENARIO,
                    siblingCertainty = LookupSiblingCertainty.FULL,
                ),
            ),
        )

        val encodedUnscored = ContractJson.encodeToString(unscored)
        assertFalse(encodedUnscored.contains("\"score\""), "Unscored row must omit score field")
        val decodedUnscored = ContractJson.decodeFromString<SocialLookupRowDto>(encodedUnscored)
        assertNull(decodedUnscored.score)

        val encodedZero = ContractJson.encodeToString(measuredZero)
        assertTrue(encodedZero.contains("\"score\""), "Measured zero row must preserve score object")
        val decodedZero = ContractJson.decodeFromString<SocialLookupRowDto>(encodedZero)
        assertNotNull(decodedZero.score)
        assertEquals(0, decodedZero.score.metrics.total)
        assertEquals(LookupPartnerStatus.DECEASED, decodedZero.partnerStatus)
    }

    @Test
    fun preservesHistoricalAttributionLineageStatusAndCoverageNotices() {
        val lookup = SocialLookupDto(
            selectedHeroId = HeroId("hero_descendant"),
            viewerHeroId = HeroId("hero_player"),
            rows = listOf(
                SocialLookupRowDto(
                    partner = HeroRef(HeroId("hero_cousin"), "Cousin Elder"),
                    partnerStatus = LookupPartnerStatus.NOT_IN_PLAY,
                    filters = setOf(LookupFilter.FAMILY, LookupFilter.CLAN),
                    facts = listOf(
                        LookupFactDto(
                            category = LookupFactCategory.FAMILY,
                            code = LookupFactCode.PARENT_FIRST_COUSIN,
                            source = FamilyEvidenceSource.CURATED_HISTORICAL,
                            status = LookupFactStatus.ACTIVE,
                            lineage = LookupLineage.PATERNAL,
                        ),
                        LookupFactDto(
                            category = LookupFactCategory.CLAN,
                            code = LookupFactCode.CLANMATE,
                            source = FamilyEvidenceSource.SCENARIO,
                            status = LookupFactStatus.AT_SCENARIO_START,
                            clanId = ClanId("GI0001"),
                        ),
                    ),
                ),
            ),
            coverageNotices = listOf(
                LookupCoverageNotice.CLAN_INCOMPLETE,
                LookupCoverageNotice.HOUSEHOLD_INCOMPLETE,
            ),
        )

        val roundTripped = ContractJson.decodeFromString<SocialLookupDto>(ContractJson.encodeToString(lookup))
        assertEquals(lookup, roundTripped)
    }
}
