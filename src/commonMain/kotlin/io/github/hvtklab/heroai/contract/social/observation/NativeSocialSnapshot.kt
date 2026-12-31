package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
import kotlinx.serialization.Serializable

/** Complete observations per owner. Null means unavailable, an empty map confirms absence. */
@Serializable
data class NativeSocialSnapshot(
    val playerRelationship: NativePlayerRelationship? = null,
    val outgoingLevels: Map<HeroId, NativeRelationLevel>? = null,
    /** One normalized role per partner, independent of the directional level. */
    val specialRelations: Map<HeroId, SpecialRelationType>? = null,
    val scenarioFamily: NativeFamilySnapshot? = null,
    val liveFamily: NativeFamilySnapshot? = null,
    /** Independently observed mutable bonds per partner so blood roles never hide concurrent bonds (`#68`, R4). */
    val mutableBonds: Map<HeroId, Set<BondType>>? = null,
) {
    internal fun validateOwner(owner: HeroId) {
        scenarioFamily?.validateOwner(owner)
        liveFamily?.validateOwner(owner)
        require(outgoingLevels?.containsKey(owner) != true) { "self level" }
        require(specialRelations?.containsKey(owner) != true) { "self special relation" }
        require(mutableBonds?.containsKey(owner) != true) { "self mutable bond" }
    }
}
