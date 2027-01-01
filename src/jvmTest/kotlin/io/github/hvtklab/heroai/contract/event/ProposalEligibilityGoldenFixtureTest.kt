package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.command.BondRepairResult
import io.github.hvtklab.heroai.contract.command.BondRepairStatus
import io.github.hvtklab.heroai.contract.command.BridgeAckCommandsRequest
import io.github.hvtklab.heroai.contract.command.RevokeRelationCommand
import io.github.hvtklab.heroai.contract.command.ServerCommandBatchResponse
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.SiblingRole
import io.github.hvtklab.heroai.contract.social.observation.NativeBondSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeFamilySnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeScenarioProfileSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeSocialSnapshot
import kotlin.test.Test

class ProposalEligibilityGoldenFixtureTest {
    @Test
    fun scenarioProfileReplay() {
        val batch = BridgeSendEventsRequest(
            campaignKey = CampaignKey("example-profile"),
            events = listOf(
                DayTickEvent(
                    repairSnapshotId = "capture-42",
                    date = GameDate(200, 3, 1),
                    heroes = listOf(
                        HeroSnapshot(
                            HeroId("anchor-A"),
                            "A",
                            nativeSocial = NativeSocialSnapshot(
                                bonds = NativeBondSnapshot(
                                    sworn = setOf(HeroId("anchor-D")),
                                    romance = emptyMap(),
                                    spouse = emptySet(),
                                ),
                                liveFamily = NativeFamilySnapshot(
                                    siblings = mapOf(HeroId("anchor-D") to SiblingRole.BROTHER),
                                ),
                            ),
                        ),
                        HeroSnapshot(HeroId("anchor-R"), "R"),
                    ),
                    scenarioProfile = NativeScenarioProfileSnapshot(
                        profileId = "vanilla-example",
                        heroCatalogueSha256 = "0000000000000000000000000000000000000000000000000000000000000001",
                        storyHeroCatalogueSha256 = "0000000000000000000000000000000000000000000000000000000000000002",
                        gentryCatalogueSha256 = "0000000000000000000000000000000000000000000000000000000000000003",
                        anchorFamilies = mapOf(
                            HeroId("anchor-A") to NativeFamilySnapshot(
                                fathers = setOf(HeroId("anchor-S")),
                                siblings = mapOf(HeroId("anchor-D") to SiblingRole.BROTHER),
                            ),
                            HeroId("anchor-D") to NativeFamilySnapshot(
                                fathers = setOf(HeroId("anchor-S")),
                                siblings = mapOf(HeroId("anchor-A") to SiblingRole.BROTHER),
                            ),
                            HeroId("anchor-S") to NativeFamilySnapshot(
                                fathers = emptySet(),
                                children = setOf(HeroId("anchor-A"), HeroId("anchor-D")),
                            ),
                            HeroId("anchor-R") to NativeFamilySnapshot(
                                fathers = emptySet(),
                                siblings = mapOf(HeroId("anchor-C") to SiblingRole.BROTHER),
                            ),
                            HeroId("anchor-C") to NativeFamilySnapshot(
                                fathers = emptySet(),
                                siblings = mapOf(HeroId("anchor-R") to SiblingRole.BROTHER),
                            ),
                        ),
                    ),
                ),
            ),
            sessionEpoch = 1,
            batchSequence = 1,
        )
        assertMatchesGoldenFixture(
            "proposal-eligibility-replay.json",
            batch,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeSendEventsRequest>(it) },
        )
    }

    @Test
    fun revokeRelationCommands() {
        val response = ServerCommandBatchResponse(
            campaignKey = CampaignKey("example-profile"),
            commands = listOf(
                RevokeRelationCommand(
                    commandId = CommandId("cmd-revoke-direct"),
                    pair = HeroPair.of(HeroId("anchor-A"), HeroId("anchor-D")),
                    relation = BondType.SWORN_BOND,
                ),
                RevokeRelationCommand(
                    commandId = CommandId("cmd-revoke-extended"),
                    repairSnapshotId = "capture-42",
                    pair = HeroPair.of(HeroId("anchor-A"), HeroId("anchor-R")),
                    relation = BondType.BELOVED,
                    restoredLevelAToB = RelationLevel.BEST_FRIEND,
                    restoredLevelBToA = RelationLevel.GOOD_FRIEND,
                ),
            ),
        )
        assertMatchesGoldenFixture(
            "revoke-relation-command.json",
            response,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<ServerCommandBatchResponse>(it) },
        )
    }

    @Test
    fun bondRepairAck() {
        val ack = BridgeAckCommandsRequest(
            campaignKey = CampaignKey("example-profile"),
            commandIds = listOf(CommandId("cmd-revoke-direct"), CommandId("cmd-revoke-extended")),
            sessionEpoch = 1,
            appliedGameDay = 100,
            repairResults = listOf(
                BondRepairResult(
                    commandId = CommandId("cmd-revoke-direct"),
                    pair = HeroPair.of(HeroId("anchor-A"), HeroId("anchor-D")),
                    status = BondRepairStatus.APPLIED,
                ),
                BondRepairResult(
                    commandId = CommandId("cmd-revoke-extended"),
                    pair = HeroPair.of(HeroId("anchor-A"), HeroId("anchor-R")),
                    status = BondRepairStatus.APPLIED,
                    restoredLevelAToB = RelationLevel.BEST_FRIEND,
                    restoredLevelBToA = RelationLevel.GOOD_FRIEND,
                ),
            ),
        )
        assertMatchesGoldenFixture(
            "bond-repair-ack.json",
            ack,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeAckCommandsRequest>(it) },
        )
    }
}
