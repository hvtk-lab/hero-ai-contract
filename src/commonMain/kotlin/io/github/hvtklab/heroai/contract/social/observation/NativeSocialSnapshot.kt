package io.github.hvtklab.heroai.contract.social.observation

import kotlinx.serialization.Serializable
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.social.model.FamilyRole
import io.github.hvtklab.heroai.contract.social.model.RelationLevel

/** Independent sources owned by one hero. A missing collection means unavailable. */
@Serializable
data class NativeSocialSnapshot(
    val playerRelationship: NativePlayerRelationship? = null,
    val outgoingLevels: Map<HeroId, RelationLevel>? = null,
    /** Disjoint supplement to outgoingLevels, replaced together with that map. */
    val unknownOutgoingLevelCodes: Map<HeroId, Int>? = null,
    /** Each partner has one kinship role relative to this owner. Omit the entire map on conflict. */
    val familyRoles: Map<HeroId, FamilyRole>? = null,
    val swornBonds: Set<HeroId>? = null,
    val romanticBonds: Set<HeroId>? = null,
    val spouses: Set<HeroId>? = null,
) {
    init {
        if (unknownOutgoingLevelCodes != null) {
            require(outgoingLevels != null) { "Missing outgoing level source" }
            require(unknownOutgoingLevelCodes.keys.none { it in outgoingLevels }) { "Conflicting levels" }
        }
    }

    internal fun validateOwner(owner: HeroId) {
        require(outgoingLevels?.containsKey(owner) != true) { "self level" }
        require(unknownOutgoingLevelCodes?.containsKey(owner) != true) { "self unknown level" }
        require(familyRoles?.containsKey(owner) != true) { "self family role" }
        require(swornBonds?.contains(owner) != true) { "self sworn bond" }
        require(romanticBonds?.contains(owner) != true) { "self romantic bond" }
        require(spouses?.contains(owner) != true) { "self spouse" }
    }
}
