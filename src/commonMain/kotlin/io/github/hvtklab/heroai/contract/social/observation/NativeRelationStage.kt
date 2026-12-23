package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.social.model.RelationStage
import kotlinx.serialization.Serializable

/** A recognized stage or the unmapped code observed by the bridge. */
@Serializable
data class NativeRelationStage(
    val stage: RelationStage? = null,
    val unknownCode: Int? = null,
) {
    init {
        require((stage != null) xor (unknownCode != null)) {
            "Provide exactly one of stage or unknownCode"
        }
    }
}
