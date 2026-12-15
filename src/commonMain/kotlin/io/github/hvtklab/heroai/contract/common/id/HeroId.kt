package io.github.hvtklab.heroai.contract.common.id

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class HeroId(val value: String) {
    init {
        require(value.isNotBlank()) { "HeroId must not be blank" }
    }
}
