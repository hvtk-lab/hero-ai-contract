package io.github.hvtklab.heroai.contract.session

import io.github.hvtklab.heroai.contract.common.CampaignRef
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import kotlinx.serialization.Serializable

@Serializable
data class ServerStatusDto(
    val online: Boolean,
    val activeCampaign: CampaignRef? = null,
    val activeCampaignKey: CampaignKey? = null,
    val lastGameDate: GameDate? = null,
    val activeMemoryCount: Long = 0,
)
