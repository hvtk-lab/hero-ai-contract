package io.github.hvtklab.heroai.contract.social.observation

import kotlinx.serialization.Serializable
import io.github.hvtklab.heroai.contract.social.model.RelationType

/** One complete native read on an NPC row relative to the session player. */
@Serializable
data class NativePlayerRelationship(
    val type: RelationType,
    val stage: NativeRelationStage,
    val level: NativeRelationLevel,
    val metrics: NativePlayerMetrics,
    /** Native display total can differ from the sum of the four counters. */
    val total: Int,
)
