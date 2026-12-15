package io.github.hvtklab.heroai.contract.common.id

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class CityId(val value: String) {
    init {
        require(value.isNotBlank()) { "CityId must not be blank" }
    }
}
