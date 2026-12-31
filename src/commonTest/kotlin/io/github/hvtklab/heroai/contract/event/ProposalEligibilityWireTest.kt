package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.command.RevokeRelationCommand
import io.github.hvtklab.heroai.contract.command.ServerCommand
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.SiblingRole
import io.github.hvtklab.heroai.contract.social.observation.NativeFamilySnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeScenarioProfileSnapshot
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class ProposalEligibilityWireTest {
    @Test
    fun legacyDayTickDecodesWithNullScenarioProfile() {
        val legacyJson = """{"type":"day_tick","date":{"year":200,"month":3,"day":1},"heroes":[]}"""
        val decoded = ContractJson.decodeFromString<BridgeEvent>(legacyJson) as DayTickEvent
        assertNull(decoded.scenarioProfile)
    }

    @Test
    fun scenarioProfileRoundTripsDeceasedAnchorFamilies() {
        val tick = DayTickEvent(
            date = GameDate(200, 3, 1),
            heroes = emptyList(),
            scenarioProfile = NativeScenarioProfileSnapshot(
                profileId = "vanilla-27142855",
                heroCatalogueSha256 = "h1",
                storyHeroCatalogueSha256 = "s1",
                gentryCatalogueSha256 = "g1",
                anchorFamilies = mapOf(
                    HeroId("WJ10816") to NativeFamilySnapshot(
                        fathers = setOf(HeroId("WJ10819")),
                        siblings = mapOf(HeroId("WJ10001") to SiblingRole.BROTHER),
                    ),
                ),
            ),
        )
        val json = ContractJson.encodeToString<BridgeEvent>(tick)
        assertEquals(tick, ContractJson.decodeFromString<BridgeEvent>(json))
    }

    @Test
    fun revokeRelationCommandRoundTripsAndRejectsSpouse() {
        val extended = RevokeRelationCommand(
            commandId = CommandId("cmd-rev-1"),
            pair = HeroPair.of(HeroId("WJ10001"), HeroId("WJ10036")),
            relation = BondType.SWORN_BOND,
            restoredLevelAToB = RelationLevel.BEST_FRIEND,
            restoredLevelBToA = RelationLevel.GOOD_FRIEND,
        )
        val encoded = ContractJson.encodeToString<ServerCommand>(extended)
        assertEquals(extended, ContractJson.decodeFromString<ServerCommand>(encoded))

        val direct = RevokeRelationCommand(
            commandId = CommandId("cmd-rev-2"),
            pair = HeroPair.of(HeroId("WJ10001"), HeroId("WJ10816")),
            relation = BondType.BELOVED,
        )
        val encodedDirect = ContractJson.encodeToString<ServerCommand>(direct)
        assertEquals(direct, ContractJson.decodeFromString<ServerCommand>(encodedDirect))

        assertFailsWith<IllegalArgumentException> {
            RevokeRelationCommand(
                commandId = CommandId("cmd-rev-spouse"),
                pair = HeroPair.of(HeroId("a"), HeroId("b")),
                relation = BondType.SPOUSE,
            )
        }
    }
}
