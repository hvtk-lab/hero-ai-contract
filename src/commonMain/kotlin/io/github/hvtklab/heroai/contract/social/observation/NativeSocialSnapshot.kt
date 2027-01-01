package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

/** Complete observations per owner. Null means unavailable, an empty collection confirms absence. */
@Serializable
data class NativeSocialSnapshot(
    val playerRelationship: NativePlayerRelationship? = null,
    val outgoingLevels: Map<HeroId, NativeRelationLevel>? = null,
    /** Independently observed mutable bonds (`sworn`, `romance`, `spouse`), separate from family evidence (`#81`). */
    val bonds: NativeBondSnapshot? = null,
    val scenarioFamily: NativeFamilySnapshot? = null,
    val liveFamily: NativeFamilySnapshot? = null,
) {
    internal fun validateOwner(owner: HeroId) {
        scenarioFamily?.validateOwner(owner)
        liveFamily?.validateOwner(owner)
        bonds?.validateOwner(owner)
        require(outgoingLevels?.containsKey(owner) != true) { "self level" }
    }
}
