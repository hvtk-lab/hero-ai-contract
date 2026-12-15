package io.github.hvtklab.heroai.contract.common.id

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class CampaignKey(val value: String) {
    init {
        require(value.isNotBlank()) { "CampaignKey must not be blank" }
    }
}
