package io.github.hvtklab.heroai.contract.session

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ScenarioId
import kotlin.test.Test

class SessionSyncGoldenFixtureTest {
    @Test
    fun sessionSyncRequestMatchesGoldenFixture() {
        val sample = BridgeSyncSessionRequest(
            schemaVersion = ContractProtocol.VERSION,
            campaign = CampaignRef(
                playerId = HeroId("hero_caocao"),
                scenarioId = ScenarioId("scenario_190"),
                playerName = "Cao Cao",
                birthYear = 155,
            ),
            currentDate = GameDate(year = 190, month = 3, day = 15),
            playerHero = HeroRef(
                heroId = HeroId("hero_caocao"),
                name = "Cao Cao",
                factionId = FactionId("faction_wei"),
            ),
            sessionEpoch = 1_790_000_000_000,
        )

        assertMatchesGoldenFixture(
            fileName = "bridge-sync-session-request.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeSyncSessionRequest>(it) },
        )
    }

    @Test
    fun sessionSyncResponseMatchesGoldenFixture() {
        val sample = ServerSyncSessionResponse(
            campaignKey = CampaignKey("a1b2c3d4e5f60708"),
            rewoundFromDay = 68580,
            serverVersion = "0.1.0",
            sessionEpoch = 1_790_000_000_000,
        )

        assertMatchesGoldenFixture(
            fileName = "server-sync-session-response.json",
            actual = sample,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<ServerSyncSessionResponse>(it) },
        )
    }
}
