package io.github.hvtklab.heroai.contract.social.lookup

import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import kotlinx.serialization.Serializable

/** Measured relationship score from the selected officer toward the partner; absent (`null`) when unscored. */
@Serializable
data class SocialLookupScoreDto(
    val metrics: RelationMetrics,
    val relationStage: RelationStage? = null,
    val relationLevel: RelationLevel? = null,
)
