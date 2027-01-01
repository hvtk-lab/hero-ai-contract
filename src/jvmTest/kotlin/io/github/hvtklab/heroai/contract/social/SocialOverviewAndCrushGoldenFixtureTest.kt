package io.github.hvtklab.heroai.contract.social

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ScenarioId
import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.session.ServerStatusDto
import io.github.hvtklab.heroai.contract.social.crush.BridgeSetCrushRequest
import io.github.hvtklab.heroai.contract.social.crush.PlayerCrushStatusDto
import io.github.hvtklab.heroai.contract.social.crush.PlayerCrushesDto
import io.github.hvtklab.heroai.contract.social.journal.ReasonCode
import io.github.hvtklab.heroai.contract.social.journal.SocialEventDto
import io.github.hvtklab.heroai.contract.social.journal.SocialReasonDto
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactCategory
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactCode
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactDto
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactStatus
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.FamilyEvidenceSource
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.overview.SocialOverviewDto
import io.github.hvtklab.heroai.contract.social.overview.SocialRelationshipDto
import kotlin.test.Test

class SocialOverviewAndCrushGoldenFixtureTest {
    @Test
    fun socialOverviewDtoMatchesGoldenFixture() {
        val sample = SocialOverviewDto(
            status = ServerStatusDto(
                online = true,
                activeCampaign = CampaignRef(
                    playerId = HeroId("hero_caocao"),
                    scenarioId = ScenarioId("scenario_190"),
                    playerName = "Cao Cao",
                    birthYear = 155,
                ),
                activeCampaignKey = CampaignKey("a1b2c3d4e5f60708"),
                lastGameDate = GameDate(year = 190, month = 3, day = 15),
                activeMemoryCount = 12L,
            ),
            relationships = listOf(
                SocialRelationshipDto(
                    heroA = HeroRef(HeroId("hero_caocao"), "Cao Cao", FactionId("faction_wei")),
                    heroB = HeroRef(HeroId("hero_dongzhuo"), "Dong Zhuo"),
                    metrics = RelationMetrics(favor = -193),
                    relationLevel = RelationLevel.GRUDGE,
                ),
                SocialRelationshipDto(
                    heroA = HeroRef(HeroId("hero_liubei"), "Liu Bei", FactionId("faction_shu")),
                    heroB = HeroRef(HeroId("hero_guanyu"), "Guan Yu", FactionId("faction_shu")),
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
                    relationStage = io.github.hvtklab.heroai.contract.social.model.RelationStage.GOOD_BROTHER,
                    relationLevel = RelationLevel.KINDRED,
                ),
            ),
            recentEvents = listOf(
                SocialEventDto(
                    id = 42L,
                    date = GameDate(year = 190, month = 3, day = 15),
                    category = "ROMANCE",
                    description = "Cao Cao confessed to Diao Chan.",
                    localizedDescription = LocalizedText(
                        templateKey = "journal.confession",
                        fallbackText = "Cao Cao confessed to Diao Chan.",
                    ),
                    primaryReason = SocialReasonDto(
                        code = ReasonCode("HIGH_COMPATIBILITY"),
                        params = mapOf("score" to "24"),
                    ),
                    reasonDetails = listOf(
                        SocialReasonDto(
                            code = ReasonCode("SHARED_HOBBY"),
                            params = mapOf("hobby" to "Poetry"),
                        ),
                    ),
                ),
            ),
            isCrush = true,
            crushHeroIds = listOf(HeroId("hero_diaochan")),
        )

        assertMatchesGoldenFixture(
            fileName = "social-overview-dto.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<SocialOverviewDto>(it) },
        )
    }

    @Test
    fun bridgeSetCrushRequestMatchesGoldenFixture() {
        val sample = BridgeSetCrushRequest(
            heroId = HeroId("hero_diaochan"),
            isCrush = true,
        )

        assertMatchesGoldenFixture(
            fileName = "bridge-set-crush-request.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeSetCrushRequest>(it) },
        )
    }

    @Test
    fun playerCrushStatusDtoMatchesGoldenFixture() {
        val sample = PlayerCrushStatusDto(
            heroId = HeroId("hero_diaochan"),
            isCrush = true,
            crushHeroIds = listOf(HeroId("hero_diaochan")),
        )

        assertMatchesGoldenFixture(
            fileName = "player-crush-status-dto.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<PlayerCrushStatusDto>(it) },
        )
    }

    @Test
    fun playerCrushesDtoMatchesGoldenFixture() {
        val sample = PlayerCrushesDto(
            crushHeroIds = listOf(HeroId("hero_diaochan"), HeroId("hero_zhenji")),
        )

        assertMatchesGoldenFixture(
            fileName = "player-crushes-dto.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<PlayerCrushesDto>(it) },
        )
    }
}
