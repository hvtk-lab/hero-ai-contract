package io.github.hvtklab.heroai.contract.dashboard

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import kotlinx.serialization.Serializable

@Serializable
data class SocialEventDto(
    val id: Long,
    val date: GameDate,
    val category: String,
    val description: String,
    val localizedDescription: LocalizedText? = null,
    val primaryReasonCode: String? = null,
    val reasonDetails: List<String> = emptyList(),
)
