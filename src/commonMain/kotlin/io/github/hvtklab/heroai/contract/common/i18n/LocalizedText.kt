package io.github.hvtklab.heroai.contract.common.i18n

import kotlinx.serialization.Serializable

@Serializable
data class LocalizedText(
    val templateKey: String,
    val params: Map<String, LocalizedParam> = emptyMap(),
    val fallbackText: String? = null,
) {
    init {
        require(templateKey.isNotBlank()) { "templateKey must not be blank" }
    }
}
