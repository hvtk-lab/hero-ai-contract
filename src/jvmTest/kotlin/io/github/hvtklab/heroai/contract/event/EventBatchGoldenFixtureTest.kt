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
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.observation.NativeBondSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeFamilySnapshot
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
            bonds = NativeBondSnapshot(
                romance = mapOf(
                    HeroId("hero_beloved") to BondType.BELOVED,
                    HeroId("hero_affair") to BondType.LOVER,
                ),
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
                                bonds = NativeBondSnapshot(
                                    sworn = setOf(HeroId("hero_liubei")),
                                    romance = emptyMap(),
                                    spouse = emptySet(),
                                ),
                                liveFamily = NativeFamilySnapshot(
                                    children = setOf(HeroId("hero_child")),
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
                                bonds = NativeBondSnapshot(
                                    sworn = emptySet(),
                                    romance = mapOf(HeroId("hero_lover") to BondType.LOVER),
                                    spouse = setOf(HeroId("hero_spouse")),
                                ),
                                liveFamily = NativeFamilySnapshot(
                                    children = setOf(HeroId("hero_zhangxiong")),
                                ),
                            ),
                        ),
                    ),
                ),
                BattleEndedEvent(
                    date = GameDate(year = 190, month = 3, day = 15),
                    cityId = CityId("city_xiapi"),
                    cityName = "Xiapi",
                    battleName = "The Battle of Xiapi",
                    sides = listOf(
                        BattleSide(
                            factionId = FactionId("faction_shu"),
                            won = true,
                            participantIds = listOf(HeroId("hero_liubei"), HeroId("hero_guanyu")),
                            initialTroops = 25000,
                            remainingTroops = 19800,
                        ),
                        BattleSide(
                            factionId = FactionId("faction_wei"),
                            won = false,
                            participantIds = listOf(HeroId("hero_caocao")),
                            initialTroops = 20000,
                            remainingTroops = 1200,
                        ),
                    ),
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
    fun nativeBondSlotsCoverFullPartialEmptyAndZero() {
        val samples = listOf(
            NativeSocialSnapshot(
                outgoingLevels = mapOf(HeroId("hero_zero") to NativeRelationLevel(RelationLevel.UNACQUAINTED)),
                bonds = NativeBondSnapshot(
                    sworn = setOf(HeroId("hero_sworn")),
                    romance = mapOf(
                        HeroId("hero_beloved") to BondType.BELOVED,
                        HeroId("hero_lover") to BondType.LOVER,
                    ),
                    spouse = setOf(HeroId("hero_spouse")),
                ),
            ),
            NativeSocialSnapshot(
                bonds = NativeBondSnapshot(
                    romance = mapOf(HeroId("hero_beloved") to BondType.BELOVED),
                    spouse = emptySet(),
                ),
            ),
            NativeSocialSnapshot(
                bonds = NativeBondSnapshot(
                    sworn = setOf(HeroId("hero_sworn")),
                    spouse = emptySet(),
                ),
            ),
            NativeSocialSnapshot(
                bonds = NativeBondSnapshot(
                    sworn = emptySet(),
                    romance = emptyMap(),
                ),
            ),
            NativeSocialSnapshot(
                bonds = NativeBondSnapshot(
                    sworn = emptySet(),
                    romance = emptyMap(),
                    spouse = emptySet(),
                ),
            ),
            NativeSocialSnapshot(
                bonds = NativeBondSnapshot(
                    romance = mapOf(HeroId("hero_beloved") to BondType.BELOVED),
                    spouse = emptySet(),
                    unclassifiedRomance = setOf(HeroId("hero_unknown_romance")),
                ),
            ),
            NativeSocialSnapshot(
                bonds = NativeBondSnapshot(
                    romance = emptyMap(),
                    spouse = emptySet(),
                    unclassifiedRomance = setOf(HeroId("hero_npc_romance")),
                ),
            ),
        )
        assertMatchesGoldenFixture(
            fileName = "native-bond-slots.json",
            actual = samples,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<List<NativeSocialSnapshot>>(it) },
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
        kotlin.test.assertEquals(null, decodedLegacy.preBirthDeathHeroIds)
    }

    @Test
    fun preBirthDeathHeroIdsMatchGoldenFixture() {
        val sample = linkedMapOf<String, BridgeEvent>(
            "guanduCaoCao" to DayTickEvent(
                date = GameDate(year = 200, month = 6, day = 14),
                heroes = emptyList(),
                deceasedHeroIds = setOf(HeroId("WJ10136"), HeroId("WJ10819")),
                preBirthDeathHeroIds = setOf(HeroId("WJ1005215"), HeroId("WJ1000115"), HeroId("WJ1014415")),
            ),
            "confirmedEmpty" to DayTickEvent(
                date = GameDate(year = 200, month = 6, day = 14),
                heroes = emptyList(),
                deceasedHeroIds = emptySet(),
                preBirthDeathHeroIds = emptySet(),
            ),
            "omittedLegacy" to DayTickEvent(
                date = GameDate(year = 200, month = 6, day = 14),
                heroes = emptyList(),
            ),
        )
        assertMatchesGoldenFixture(
            fileName = "pre-birth-death-hero-ids.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<Map<String, BridgeEvent>>(it) },
        )
    }

    @Test
    fun battleEndedSidesRoundTripWithOptionalFieldsOmitted() {
        val minimal = BattleEndedEvent(
            date = GameDate(year = 201, month = 7, day = 23),
            cityName = "Jinan Port",
            sides = listOf(
                BattleSide(
                    won = true,
                    participantIds = listOf(HeroId("WJ10377"), HeroId("WJ10171")),
                ),
            ),
        )
        val encoded = ContractJsonPretty.encodeToString<BridgeEvent>(minimal)
        val decoded = ContractJsonPretty.decodeFromString<BridgeEvent>(encoded) as BattleEndedEvent
        kotlin.test.assertEquals(minimal, decoded)
    }
}
