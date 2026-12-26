package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ProvinceId
import io.github.hvtklab.heroai.contract.hero.HeroGender
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import io.github.hvtklab.heroai.contract.hero.HeroStats
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
import io.github.hvtklab.heroai.contract.social.observation.NativePlayerMetrics
import io.github.hvtklab.heroai.contract.social.observation.NativePlayerRelationship
import io.github.hvtklab.heroai.contract.social.observation.NativeRelationLevel
import io.github.hvtklab.heroai.contract.social.observation.NativeRelationStage
import io.github.hvtklab.heroai.contract.social.observation.NativeSocialSnapshot
import kotlin.test.Test

class EventBatchGoldenFixtureTest {
    @Test
    fun negativeLevelsPreserveDirectionAndLegacyCodes() {
        val levels = listOf(
            RelationLevel.BLOOD_FEUD, RelationLevel.MORTAL_ENEMIES, RelationLevel.BITTER_ENEMIES,
            RelationLevel.ANTAGONISTIC, RelationLevel.GRUDGE, RelationLevel.AT_ODDS,
        )
        kotlin.test.assertEquals((-6..-1).toList(), levels.map { it.tier })
        val observations = NativeSocialSnapshot(
            outgoingLevels = levels.associate { HeroId("target_${-it.tier}") to NativeRelationLevel(it) } +
                (HeroId("legacy") to NativeRelationLevel(unknownCode = -6)),
        )
        assertMatchesGoldenFixture(
            fileName = "negative-outgoing-levels.json",
            actual = observations,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<NativeSocialSnapshot>(it) },
        )
    }

    @Test
    fun belovedAndLoverRoundTripSeparately() {
        val beloved = NativePlayerRelationship(
            NativeRelationStage(RelationStage.GIRLFRIEND),
            NativeRelationLevel(RelationLevel.BONDED),
            NativePlayerMetrics(700, 200, 100, 100),
            1100,
        )
        val affair = NativePlayerRelationship(
            NativeRelationStage(RelationStage.LOVER),
            NativeRelationLevel(RelationLevel.BONDED),
            NativePlayerMetrics(650, 150, 100, 100),
            1000,
        )
        val snapshot = NativeSocialSnapshot(
            playerRelationship = beloved,
            specialRelations = mapOf(
                HeroId("hero_beloved") to SpecialRelationType.BELOVED,
                HeroId("hero_affair") to SpecialRelationType.LOVER,
            ),
        )
        val encodedBeloved = ContractJsonPretty.encodeToString(snapshot)
        kotlin.test.assertEquals(snapshot, ContractJsonPretty.decodeFromString<NativeSocialSnapshot>(encodedBeloved))

        val encodedAffair = ContractJsonPretty.encodeToString(affair)
        kotlin.test.assertEquals(affair, ContractJsonPretty.decodeFromString<NativePlayerRelationship>(encodedAffair))
    }

    @Test
    fun swornPlayerLevelsRoundTripAlongsideLegacyUnknownCodes() {
        val samples = listOf(
            Triple(RelationStage.GOOD_BROTHER, RelationLevel.KINDRED, 925),
            Triple(RelationStage.BEST_BROTHER, RelationLevel.LIFEBOUND, 1831),
        ).flatMap { (stage, level, favor) ->
            val observation = NativePlayerRelationship(
                NativeRelationStage(stage), NativeRelationLevel(level),
                NativePlayerMetrics(favor, 300, 300, 100), favor + 700,
            )
            listOf(observation, observation.copy(level = NativeRelationLevel(unknownCode = level.tier)))
        }
        assertMatchesGoldenFixture(
            fileName = "sworn-player-levels.json",
            actual = samples,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<List<NativePlayerRelationship>>(it) },
        )
    }

    @Test
    fun eventBatchRequestMatchesGoldenFixture() {
        val sample = BridgeSendEventsRequest(
            schemaVersion = 1,
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            events = listOf(
                DayTickEvent(
                    date = GameDate(year = 190, month = 3, day = 15),
                    referencedHeroNames = mapOf(
                        HeroId("hero_child") to "Guan Ping",
                        HeroId("hero_zhangxiong") to "Zhang Xiong",
                    ),
                    heroes = listOf(
                        HeroSnapshot(
                            heroId = HeroId("hero_guanyu"),
                            name = "Guan Yu",
                            factionId = FactionId("faction_shu"),
                            cityId = CityId("city_xiapi"),
                            provinceId = ProvinceId("province_xu"),
                            nativePlayerMetrics = RelationMetrics(favor = 75),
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
                            nativeSocial = NativeSocialSnapshot(
                                playerRelationship = NativePlayerRelationship(
                                    stage = NativeRelationStage(RelationStage.BROTHER),
                                    level = NativeRelationLevel(RelationLevel.BONDED),
                                    metrics = NativePlayerMetrics(favor = 75, respect = 0, gratitude = 0, approval = 0),
                                    total = 75,
                                ),
                                outgoingLevels = emptyMap(),
                                specialRelations = mapOf(
                                    HeroId("hero_child") to SpecialRelationType.CHILD,
                                    HeroId("hero_liubei") to SpecialRelationType.SWORN_BOND,
                                ),
                            ),
                            historicalAffinity = mapOf(HeroId("hero_liubei") to 8),
                        ),
                        HeroSnapshot(
                            heroId = HeroId("hero_guotu"),
                            name = "Guo Tu",
                            nativeSocial = NativeSocialSnapshot(
                                outgoingLevels = mapOf(
                                    HeroId("hero_zhanghe") to NativeRelationLevel(RelationLevel.ANTAGONISTIC),
                                    HeroId("hero_unknown") to NativeRelationLevel(unknownCode = 8),
                                ),
                            ),
                        ),
                        HeroSnapshot(
                            heroId = HeroId("hero_zhanghe"),
                            name = "Zhang He",
                            nativeSocial = NativeSocialSnapshot(
                                outgoingLevels = emptyMap(),
                                specialRelations = mapOf(
                                    HeroId("hero_zhangxiong") to SpecialRelationType.CHILD,
                                    HeroId("hero_lover") to SpecialRelationType.LOVER,
                                    HeroId("hero_spouse") to SpecialRelationType.SPOUSE,
                                ),
                            ),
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
            fileName = "bridge-send-events-request.json",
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
            fileName = "server-event-ack-response.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<ServerEventAckResponse>(it) },
        )
    }

    @Test
    fun dayTickDeceasedHeroIdsRoundTripAndDefaultToNull() {
        val withDeceased = DayTickEvent(
            date = GameDate(year = 195, month = 5, day = 27),
            heroes = emptyList(),
            deceasedHeroIds = setOf(HeroId("WJ10038"), HeroId("WJ10393")),
        )
        val encoded = ContractJsonPretty.encodeToString<BridgeEvent>(withDeceased)
        val decoded = ContractJsonPretty.decodeFromString<BridgeEvent>(encoded) as DayTickEvent
        kotlin.test.assertEquals(withDeceased, decoded)

        val legacyJson = """{"type":"day_tick","date":{"year":195,"month":5,"day":27},"heroes":[]}"""
        val decodedLegacy = ContractJsonPretty.decodeFromString<BridgeEvent>(legacyJson) as DayTickEvent
        kotlin.test.assertEquals(null, decodedLegacy.deceasedHeroIds)
    }

    @Test
    fun battleEndedSidesRoundTripAndDefaultToLegacy() {
        val unified = BattleEndedEvent(
            date = GameDate(year = 201, month = 7, day = 23),
            cityId = CityId("CS1076"),
            cityName = "Yunzhong",
            battleName = "The Battle of Yunzhong",
            sides = listOf(
                BattleSide(
                    factionId = FactionId("WJ10377"),
                    won = true,
                    participantIds = listOf(HeroId("WJ10377"), HeroId("WJ10171")),
                    initialTroops = 29104,
                    remainingTroops = 22053,
                ),
                BattleSide(
                    factionId = FactionId("WJ10060"),
                    won = false,
                    participantIds = listOf(HeroId("WJ10060"), HeroId("WJ10008")),
                    initialTroops = 32312,
                    remainingTroops = 1,
                ),
            ),
        )
        val encoded = ContractJsonPretty.encodeToString<BridgeEvent>(unified)
        val decoded = ContractJsonPretty.decodeFromString<BridgeEvent>(encoded) as BattleEndedEvent
        kotlin.test.assertEquals(unified, decoded)

        val legacyJson = """{"type":"battle_ended","date":{"year":190,"month":3,"day":15},"cityName":"Xiapi","won":true,"participantIds":["hero_liubei","hero_guanyu"]}"""
        val decodedLegacy = ContractJsonPretty.decodeFromString<BridgeEvent>(legacyJson) as BattleEndedEvent
        kotlin.test.assertEquals(true, decodedLegacy.won)
        kotlin.test.assertEquals(null, decodedLegacy.sides)
        kotlin.test.assertEquals(null, decodedLegacy.battleName)
    }
}
