package io.github.hvtklab.heroai.contract.social

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import io.github.hvtklab.heroai.contract.common.id.ClanId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.journal.SocialEventDto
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

class SocialJournalGoldenFixtureTest {
    @Test
    fun socialJournalDtoMatchesGoldenFixture() {
        val sample = SocialJournalDto(
            lookup = SocialLookupDto(
                selectedHeroId = HeroId("hero_principal"),
                viewerHeroId = HeroId("hero_principal"),
                rows = listOf(
                    SocialLookupRowDto(
                        partner = HeroRef(HeroId("hero_retainer_borrowed"), "Borrowed Retainer"),
                        partnerStatus = LookupPartnerStatus.ACTIVE,
                        score = null,
                        filters = setOf(LookupFilter.HOUSEHOLD),
                        facts = listOf(
                            LookupFactDto(
                                category = LookupFactCategory.HOUSEHOLD,
                                code = LookupFactCode.BORROWED_RETAINER,
                                source = FamilyEvidenceSource.LIVE,
                                status = LookupFactStatus.ACTIVE,
                            ),
                            LookupFactDto(
                                category = LookupFactCategory.CLAN,
                                code = LookupFactCode.CLAN_AFFILIATION,
                                source = FamilyEvidenceSource.LIVE,
                                status = LookupFactStatus.ACTIVE,
                                clanId = ClanId("GI0002"),
                            ),
                        ),
                    ),
                    SocialLookupRowDto(
                        partner = HeroRef(HeroId("hero_kin_sworn"), "Kin Sworn Peer"),
                        partnerStatus = LookupPartnerStatus.DECEASED,
                        score = SocialLookupScoreDto(
                            metrics = RelationMetrics(favor = 0, respect = 0, gratitude = 0, approval = 0),
                            relationLevel = RelationLevel.UNACQUAINTED,
                        ),
                        filters = setOf(LookupFilter.BONDS, LookupFilter.FAMILY, LookupFilter.CLAN),
                        facts = listOf(
                            LookupFactDto(
                                category = LookupFactCategory.BOND,
                                code = LookupFactCode.SWORN_BOND,
                                status = LookupFactStatus.ACTIVE,
                            ),
                            LookupFactDto(
                                category = LookupFactCategory.FAMILY,
                                code = LookupFactCode.SIBLING,
                                source = FamilyEvidenceSource.SCENARIO,
                                status = LookupFactStatus.ACTIVE,
                                siblingCertainty = LookupSiblingCertainty.FULL,
                            ),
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
                    SocialLookupRowDto(
                        partner = HeroRef(HeroId("hero_last_known_retainer"), "Prior Retainer"),
                        partnerStatus = LookupPartnerStatus.NOT_IN_PLAY,
                        score = SocialLookupScoreDto(
                            metrics = RelationMetrics(favor = -210),
                            relationLevel = RelationLevel.GRUDGE,
                        ),
                        filters = setOf(LookupFilter.HOUSEHOLD, LookupFilter.HOSTILE),
                        facts = listOf(
                            LookupFactDto(
                                category = LookupFactCategory.HOSTILE,
                                code = LookupFactCode.HOSTILE,
                                status = LookupFactStatus.ACTIVE,
                            ),
                            LookupFactDto(
                                category = LookupFactCategory.HOUSEHOLD,
                                code = LookupFactCode.HOUSEHOLD_RETAINER,
                                source = FamilyEvidenceSource.LIVE,
                                status = LookupFactStatus.LAST_KNOWN,
                            ),
                        ),
                    ),
                ),
                coverageNotices = listOf(LookupCoverageNotice.HOUSEHOLD_INCOMPLETE),
            ),
            recentEvents = listOf(
                SocialEventDto(
                    id = 101L,
                    date = GameDate(year = 194, month = 4, day = 12),
                    category = "SOCIAL",
                    description = "Principal and Kin Sworn Peer gathered to strengthen their bond (+20).",
                    localizedDescription = LocalizedText(
                        templateKey = "journal.harmony.kinship",
                        fallbackText = "Principal and Kin Sworn Peer gathered to strengthen their bond (+20).",
                    ),
                ),
            ),
            isCrush = false,
            crushHeroIds = listOf(HeroId("hero_crush_candidate")),
        )

        assertMatchesGoldenFixture(
            fileName = "social-journal-dto.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<SocialJournalDto>(it) },
        )
    }
}
