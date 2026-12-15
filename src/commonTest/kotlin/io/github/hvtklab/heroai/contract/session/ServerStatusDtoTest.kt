package io.github.hvtklab.heroai.contract.session

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ScenarioId
import kotlin.test.Test
import kotlin.test.assertEquals

class ServerStatusDtoTest {
    @Test
    fun roundTripsThroughContractJson() {
        val status = ServerStatusDto(
            online = true,
            activeCampaign = CampaignRef(
                playerId = HeroId("hero_caocao"),
                scenarioId = ScenarioId("scenario_190"),
                playerName = "Cao Cao",
                birthYear = 155,
            ),
            activeCampaignKey = CampaignKey("a1b2c3d4"),
            lastGameDate = GameDate(year = 190, month = 3, day = 15),
            activeMemoryCount = 42,
        )

        val encoded = ContractJson.encodeToString(status)
        val decoded = ContractJson.decodeFromString<ServerStatusDto>(encoded)
        assertEquals(status, decoded)
    }
}
