package io.github.hvtklab.heroai.contract.common.id

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

@Serializable
@JvmInline
value class ScenarioId(val value: String) {
    init {
        require(value.isNotBlank()) { "ScenarioId must not be blank" }
    }
}
