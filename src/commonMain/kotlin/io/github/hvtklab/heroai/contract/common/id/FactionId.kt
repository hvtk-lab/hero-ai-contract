package io.github.hvtklab.heroai.contract.common.id

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class FactionId(val value: String) {
    init {
        require(value.isNotBlank()) { "FactionId must not be blank" }
    }
}
