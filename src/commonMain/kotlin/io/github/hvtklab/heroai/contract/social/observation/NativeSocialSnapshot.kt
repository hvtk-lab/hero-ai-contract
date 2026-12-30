package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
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
) {
    // Preserve the 2.2 JVM entry points, including default-argument calls.
    @Deprecated("Binary compatibility with 2.2", level = DeprecationLevel.HIDDEN)
    constructor(
        playerRelationship: NativePlayerRelationship? = null,
        outgoingLevels: Map<HeroId, NativeRelationLevel>? = null,
        specialRelations: Map<HeroId, SpecialRelationType>? = null,
    ) : this(playerRelationship, outgoingLevels, specialRelations, null, null)

    @Deprecated("Binary compatibility with 2.2", level = DeprecationLevel.HIDDEN)
    fun copy(
        playerRelationship: NativePlayerRelationship? = this.playerRelationship,
        outgoingLevels: Map<HeroId, NativeRelationLevel>? = this.outgoingLevels,
        specialRelations: Map<HeroId, SpecialRelationType>? = this.specialRelations,
    ): NativeSocialSnapshot = NativeSocialSnapshot(
        playerRelationship, outgoingLevels, specialRelations, scenarioFamily, liveFamily,
    )

    internal fun validateOwner(owner: HeroId) {
        scenarioFamily?.validateOwner(owner)
        liveFamily?.validateOwner(owner)
        require(outgoingLevels?.containsKey(owner) != true) { "self level" }
        require(specialRelations?.containsKey(owner) != true) { "self special relation" }
    }
}
