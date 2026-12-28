package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
import io.github.hvtklab.heroai.contract.common.i18n.CityParam
import io.github.hvtklab.heroai.contract.common.i18n.HeroParam
import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import io.github.hvtklab.heroai.contract.common.i18n.TextParam
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class CommandBatchGoldenFixtureTest {
    @Test
    fun commandBatchResponseMatchesGoldenFixture() {
        val sample = ServerCommandBatchResponse(
            schemaVersion = 1,
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            commands = listOf(
                AdjustRelationMetricsCommand(
                    commandId = CommandId("cmd_001"),
                    pair = HeroPair.of(HeroId("hero_liubei"), HeroId("hero_guanyu")),
                    delta = RelationMetrics(
                        favor = 5,
                        respect = 3,
                        gratitude = 1,
                        approval = 2,
                    ),
                ),
                SetRelationCommand(
                    commandId = CommandId("cmd_002"),
                    pair = HeroPair.of(HeroId("hero_liubei"), HeroId("hero_guanyu")),
                    relation = BondType.SWORN_BOND,
                ),
                ShowNotificationCommand(
                    commandId = CommandId("cmd_003"),
                    title = LocalizedText(templateKey = "social.sworn_brotherhood.title"),
                    message = LocalizedText(
                        templateKey = "social.sworn_brotherhood.body",
                        params = mapOf(
                            "heroA" to HeroParam(HeroId("hero_liubei"), "Liu Bei"),
                            "heroB" to HeroParam(HeroId("hero_guanyu"), "Guan Yu"),
                            "city" to CityParam(CityId("city_xiapi"), "Xiapi"),
                            "battles" to TextParam("3"),
                        ),
                    ),
                    importance = NotificationImportance.HIGH,
                    subjectHeroId = HeroId("hero_guanyu"),
                ),
                PromptPlayerChoiceCommand(
                    commandId = CommandId("cmd_004"),
                    title = LocalizedText(templateKey = "social.proposal.title"),
                    description = LocalizedText(
                        templateKey = "social.proposal.body",
                        params = mapOf(
                            "hero" to HeroParam(HeroId("hero_diaochan"), "Diao Chan"),
                        ),
                    ),
                    choices = listOf(
                        LocalizedText(templateKey = "common.accept"),
                        LocalizedText(templateKey = "common.decline"),
                    ),
                ),
            ),
        )

        assertMatchesGoldenFixture(
            fileName = "server-command-batch-response.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<ServerCommandBatchResponse>(it) },
        )
    }

    @Test
    fun commandAckRequestMatchesGoldenFixture() {
        val sample = BridgeAckCommandsRequest(
            schemaVersion = 1,
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            commandIds = listOf(CommandId("cmd_001"), CommandId("cmd_002")),
            sessionEpoch = 1_790_000_000_000,
            appliedGameDay = 70_757,
        )

        assertMatchesGoldenFixture(
            fileName = "bridge-ack-commands-request.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeAckCommandsRequest>(it) },
        )
    }

    @Test
    fun bondTypeCoversOnlyMutableBondsAndExcludesBloodRelatives() {
        for (bond in BondType.entries) {
            assertEquals(bond, bond.toSpecialRelationType().toBondTypeOrNull())
        }
        for (special in SpecialRelationType.entries.filter { it.isBloodRelative }) {
            assertNull(special.toBondTypeOrNull())
        }
        assertEquals(
            setOf(BondType.SWORN_BOND, BondType.BELOVED, BondType.LOVER, BondType.SPOUSE),
            BondType.entries.toSet(),
        )
    }

    @Test
    fun revokeRelationCommandRoundTripsPolymorphically() {
        val cmd: ServerCommand = RevokeRelationCommand(
            commandId = CommandId("cmd_revoke_1"),
            pair = HeroPair.of(HeroId("WJ10001"), HeroId("WJ10031")),
            relation = BondType.SWORN_BOND,
        )
        val encoded = ContractJsonPretty.encodeToString<ServerCommand>(cmd)
        val decoded = ContractJsonPretty.decodeFromString<ServerCommand>(encoded)
        assertEquals(cmd, decoded)
    }
}
