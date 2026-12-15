package io.github.hvtklab.heroai.contract.common.id

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class ProvinceId(val value: String) {
    init {
        require(value.isNotBlank()) { "ProvinceId must not be blank" }
    }
}
