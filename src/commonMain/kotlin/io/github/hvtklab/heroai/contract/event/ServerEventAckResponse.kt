package io.github.hvtklab.heroai.contract.event

import kotlinx.serialization.Serializable

@Serializable
data class ServerEventAckResponse(
    val accepted: Boolean = true,
    val processedEvents: Int,
    val queuedCommands: Int,
)
