package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.Serializable

@Serializable
data class BridgeAckCommandsRequest(
    val schemaVersion: Int = 1,
    val campaignKey: CampaignKey,
    val commandIds: List<CommandId>,
    val sessionEpoch: Long? = null,
    val appliedGameDay: Int? = null,
    /** Explicit verification outcomes for kinship repair commands (`#68`, R3). */
    val repairResults: List<BondRepairResult>? = null,
)
