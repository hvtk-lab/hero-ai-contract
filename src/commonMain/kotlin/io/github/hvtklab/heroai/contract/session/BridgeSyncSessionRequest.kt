package io.github.hvtklab.heroai.contract.session

import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.hero.HeroRef
import kotlinx.serialization.Serializable

@Serializable
data class BridgeSyncSessionRequest(
    val schemaVersion: Int = 1,
    val campaign: CampaignRef,
    val currentDate: GameDate,
    val playerHero: HeroRef,
    val sessionEpoch: Long? = null,
)
