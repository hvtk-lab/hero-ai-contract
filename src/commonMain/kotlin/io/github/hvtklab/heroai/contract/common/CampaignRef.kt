package io.github.hvtklab.heroai.contract.common

import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.common.id.ScenarioId
import kotlinx.serialization.Serializable

@Serializable
data class CampaignRef(
    val playerId: HeroId,
    val scenarioId: ScenarioId,
    val playerName: String,
    val birthYear: Int,
    val branchId: String? = null,
) {
    init {
        require(playerName.isNotBlank()) { "playerName must not be blank" }
    }
}
