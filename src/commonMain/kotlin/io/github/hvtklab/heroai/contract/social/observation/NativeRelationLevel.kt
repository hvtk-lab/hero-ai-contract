package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import kotlinx.serialization.Serializable

/** A recognized level or the unmapped code observed by the bridge. */
@Serializable
data class NativeRelationLevel(
    val level: RelationLevel? = null,
    val unknownCode: Int? = null,
) {
    init {
        require((level != null) xor (unknownCode != null)) {
            "Provide exactly one of level or unknownCode"
        }
    }
}
