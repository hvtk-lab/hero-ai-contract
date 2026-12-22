package io.github.hvtklab.heroai.contract.social.observation

import kotlinx.serialization.Serializable
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.model.RelationType

/** One complete native read on an NPC row relative to the session player. */
@Serializable
data class NativePlayerRelationship(
    val type: RelationType,
    val stage: RelationStage,
    val level: RelationLevel?,
    val metrics: NativePlayerMetrics,
    /** Native display total can differ from the sum of the four counters. */
    val total: Int,
    val unknownStageCode: Int? = null,
    val unknownLevelCode: Int? = null,
) {
    init {
        require((stage == RelationStage.UNKNOWN) == (unknownStageCode != null)) {
            "Only UNKNOWN stages require a raw stage code"
        }
        require((level == null) == (unknownLevelCode != null)) {
            "Provide either a known level or an unknown native level code"
        }
    }
}
