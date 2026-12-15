package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("player_decision")
data class PlayerDecisionEvent(
    val commandId: CommandId,
    val choiceIndex: Int,
    val date: GameDate? = null,
) : BridgeEvent
