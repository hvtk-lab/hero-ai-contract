package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("show_notification")
data class ShowNotificationCommand(
    override val commandId: CommandId,
    val title: LocalizedText,
    val message: LocalizedText,
    val importance: NotificationImportance = NotificationImportance.DEFAULT,
    val subjectHeroId: HeroId? = null,
) : ServerCommand
