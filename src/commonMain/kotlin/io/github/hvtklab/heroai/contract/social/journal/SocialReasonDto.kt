package io.github.hvtklab.heroai.contract.social.journal

import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

/** Stable reason identifier (UPPER_SNAKE_CASE). Serialized as a plain string for forward compatibility. */
@JvmInline
@Serializable
value class ReasonCode(val value: String) {
    init {
        require(value.isNotBlank()) { "ReasonCode must not be blank" }
    }

    override fun toString(): String = value
}

/** A structured reason: a [code] plus optional [params] used for localized rendering. */
@Serializable
data class SocialReasonDto(
    val code: ReasonCode,
    val params: Map<String, String> = emptyMap(),
)
