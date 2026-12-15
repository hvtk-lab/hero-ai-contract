package io.github.hvtklab.heroai.contract.social.journal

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
    val primaryReason: SocialReasonDto? = null,
    val reasonDetails: List<SocialReasonDto> = emptyList(),
) {
    init {
        require(primaryReason == null || reasonDetails.none { it.code == primaryReason.code }) {
            "reasonDetails must not repeat the primaryReason code"
        }
    }
}
