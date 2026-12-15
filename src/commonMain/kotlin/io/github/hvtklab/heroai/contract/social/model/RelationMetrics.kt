package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

/**
 * The four game-native relation metrics (used both as cumulative totals and as deltas).
 */
@Serializable
data class RelationMetrics(
    val favor: Int = 0,
    val respect: Int = 0,
    val gratitude: Int = 0,
    val approval: Int = 0,
) {
    val total: Int
        get() = favor + respect + gratitude + approval

    operator fun plus(delta: RelationMetrics): RelationMetrics = RelationMetrics(
        favor = favor + delta.favor,
        respect = respect + delta.respect,
        gratitude = gratitude + delta.gratitude,
        approval = approval + delta.approval,
    )
}
