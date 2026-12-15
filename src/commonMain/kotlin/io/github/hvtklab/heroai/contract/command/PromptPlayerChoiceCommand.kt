package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("prompt_player_choice")
data class PromptPlayerChoiceCommand(
    override val commandId: CommandId,
    val title: LocalizedText,
    val description: LocalizedText,
    val choices: List<LocalizedText>,
) : ServerCommand {
    init {
        require(choices.isNotEmpty()) { "choices must not be empty" }
    }
}
