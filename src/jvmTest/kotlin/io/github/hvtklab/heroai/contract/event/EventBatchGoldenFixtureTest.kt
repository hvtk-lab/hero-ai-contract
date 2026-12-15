package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.hero.HeroGender
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import io.github.hvtklab.heroai.contract.hero.HeroStats
import io.github.hvtklab.heroai.contract.social.model.HeroRelationType
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ProvinceId
import kotlin.test.Test

class EventBatchGoldenFixtureTest {
    @Test
    fun eventBatchRequestMatchesGoldenFixture() {
        val sample = BridgeSendEventsRequest(
            schemaVersion = 1,
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            events = listOf(
                DayTickEvent(
                    date = GameDate(year = 190, month = 3, day = 15),
                    heroes = listOf(
                        HeroSnapshot(
                            heroId = HeroId("hero_guanyu"),
                            name = "Guan Yu",
                            factionId = FactionId("faction_shu"),
                            cityId = CityId("city_xiapi"),
                            provinceId = ProvinceId("province_xu"),
                            nativePlayerMetrics = RelationMetrics(favor = 75),
                            playerRelation = HeroRelationType.SWORN_SIBLING,
                            gender = HeroGender.MALE,
                            age = 30,
                            traits = listOf("loyal", "brave"),
                            stats = HeroStats(
                                leadership = 95,
                                valor = 97,
                                intelligence = 75,
                                politics = 62,
                                charm = 93,
                                will = 93,
                            ),
                            merit = 14500,
                            nativeRelations = mapOf(HeroId("hero_liubei") to HeroRelationType.SWORN_SIBLING),
                            historicalAffinity = mapOf(HeroId("hero_liubei") to 8),
                        ),
                    ),
                ),
                BattleEndedEvent(
                    date = GameDate(year = 190, month = 3, day = 15),
                    cityId = CityId("city_xiapi"),
                    cityName = "Xiapi",
                    won = true,
                    participantIds = listOf(HeroId("hero_liubei"), HeroId("hero_guanyu")),
                ),
                PlayerDecisionEvent(
                    commandId = CommandId("cmd_004"),
                    choiceIndex = 0,
                    date = GameDate(year = 190, month = 3, day = 15),
                ),
            ),
            sessionEpoch = 1_790_000_000_000,
            batchSequence = 1,
        )

        assertMatchesGoldenFixture(
            fileName = "event-batch-request.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeSendEventsRequest>(it) },
        )
    }

    @Test
    fun eventBatchAckResponseMatchesGoldenFixture() {
        val sample = ServerEventAckResponse(
            accepted = true,
            processedEvents = 3,
            queuedCommands = 2,
        )

        assertMatchesGoldenFixture(
            fileName = "event-batch-ack-response.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<ServerEventAckResponse>(it) },
        )
    }
}
