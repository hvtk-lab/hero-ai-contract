package io.github.hvtklab.heroai.contract.social.crush

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.session.ServerStatusDto
import io.github.hvtklab.heroai.contract.social.overview.SocialOverviewDto
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class SocialCrushDtoTest {
    @Test
    fun roundTripsCrushWireDtos() {
        val req = BridgeSetCrushRequest(HeroId("hero_diaochan"), isCrush = true)
        assertEquals(req, ContractJson.decodeFromString(ContractJson.encodeToString(req)))

        val status = PlayerCrushStatusDto(
            heroId = HeroId("hero_diaochan"),
            isCrush = true,
            crushHeroIds = listOf(HeroId("hero_diaochan")),
        )
        assertEquals(status, ContractJson.decodeFromString(ContractJson.encodeToString(status)))

        val crushes = PlayerCrushesDto(crushHeroIds = listOf(HeroId("hero_diaochan"), HeroId("hero_zhenji")))
        assertEquals(crushes, ContractJson.decodeFromString(ContractJson.encodeToString(crushes)))
    }

    @Test
    fun roundTripsSocialOverviewWithCrushFieldsAndLegacyDefaults() {
        val dto = SocialOverviewDto(
            status = ServerStatusDto(online = true),
            isCrush = true,
            crushHeroIds = listOf(HeroId("hero_diaochan")),
        )
        val encoded = ContractJson.encodeToString(dto)
        assertEquals(dto, ContractJson.decodeFromString<SocialOverviewDto>(encoded))

        val legacyJson = """
            {
              "status": { "online": true }
            }
        """.trimIndent()
        val decoded = ContractJson.decodeFromString<SocialOverviewDto>(legacyJson)
        assertFalse(decoded.isCrush)
        assertEquals(emptyList(), decoded.crushHeroIds)
    }
}
