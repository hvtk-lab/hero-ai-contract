package io.github.hvtklab.heroai.contract.session

import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import kotlinx.serialization.Serializable

@Serializable
data class ServerSyncSessionResponse(
    val campaignKey: CampaignKey,
    val rewoundFromDay: Int? = null,
    val serverVersion: String,
    val sessionEpoch: Long? = null,
)
