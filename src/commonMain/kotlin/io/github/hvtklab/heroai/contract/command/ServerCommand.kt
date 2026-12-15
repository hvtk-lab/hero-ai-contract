package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.Serializable

@Serializable
sealed interface ServerCommand {
    val commandId: CommandId
}
