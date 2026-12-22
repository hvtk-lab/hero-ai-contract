package io.github.hvtklab.heroai.contract.social.observation

import kotlinx.serialization.Serializable

/** A partial read must never decode as zero for a missing counter. */
@Serializable
data class NativePlayerMetrics(
    val favor: Int,
    val respect: Int,
    val gratitude: Int,
    val approval: Int,
)
