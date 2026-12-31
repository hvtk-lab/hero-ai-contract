package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.command.BondRepairResult
import io.github.hvtklab.heroai.contract.command.BondRepairStatus
import io.github.hvtklab.heroai.contract.command.BridgeAckCommandsRequest
import io.github.hvtklab.heroai.contract.command.RevokeRelationCommand
import io.github.hvtklab.heroai.contract.command.ServerCommand
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.SiblingRole
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
import io.github.hvtklab.heroai.contract.social.observation.NativeFamilySnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeRelationLevel
import io.github.hvtklab.heroai.contract.social.observation.NativeScenarioProfileSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeSocialSnapshot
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

    @Test
    fun t18MutableBondsAndRepairResultsPreserveAbsentEmptyZeroAndPartialStates() {
        // Legacy snapshot omits mutableBonds -> decodes as null (unavailable).
        val legacySnap = ContractJson.decodeFromString<NativeSocialSnapshot>("""{}""")
        assertNull(legacySnap.mutableBonds)

        // Explicit empty map stays distinct from null; explicit zero level stays preserved.
        val emptyAndZero = NativeSocialSnapshot(
            outgoingLevels = mapOf(HeroId("x") to NativeRelationLevel(level = RelationLevel.UNACQUAINTED)),
            specialRelations = mapOf(HeroId("sib") to SpecialRelationType.BROTHER),
            mutableBonds = mapOf(HeroId("sib") to setOf(BondType.SWORN_BOND)),
        )
        val encodedSnap = ContractJson.encodeToString(emptyAndZero)
        assertEquals(emptyAndZero, ContractJson.decodeFromString<NativeSocialSnapshot>(encodedSnap))
        val confirmedEmpty = NativeSocialSnapshot(mutableBonds = emptyMap())
        assertEquals(emptyMap(), ContractJson.decodeFromString<NativeSocialSnapshot>(ContractJson.encodeToString(confirmedEmpty)).mutableBonds)

        // Legacy BridgeAckCommandsRequest omits repairResults -> decodes as null.
        val legacyAck = ContractJson.decodeFromString<BridgeAckCommandsRequest>(
            """{"campaignKey":"c1","commandIds":["cmd-1"],"appliedGameDay":10}""",
        )
        assertNull(legacyAck.repairResults)

        // Explicit repairResults round-trip all statuses.
        val ack = BridgeAckCommandsRequest(
            campaignKey = CampaignKey("c1"),
            commandIds = listOf(CommandId("cmd-1"), CommandId("cmd-2")),
            sessionEpoch = 2,
            appliedGameDay = 10,
            repairResults = listOf(
                BondRepairResult(
                    commandId = CommandId("cmd-1"),
                    pair = HeroPair.of(HeroId("a"), HeroId("b")),
                    status = BondRepairStatus.APPLIED,
                    restoredLevelAToB = RelationLevel.BEST_FRIEND,
                    restoredLevelBToA = RelationLevel.GOOD_FRIEND,
                ),
                BondRepairResult(
                    commandId = CommandId("cmd-2"),
                    pair = HeroPair.of(HeroId("a"), HeroId("c")),
                    status = BondRepairStatus.SKIPPED_PROTECTED,
                    reason = "active_spouse",
                ),
            ),
        )
        assertEquals(ack, ContractJson.decodeFromString<BridgeAckCommandsRequest>(ContractJson.encodeToString(ack)))
    }
}
