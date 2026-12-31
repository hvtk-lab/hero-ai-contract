package io.github.hvtklab.heroai.contract.common.id

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class ClanId(val value: String) {
    init {
        require(value.isNotBlank()) { "ClanId must not be blank" }
    }
}
