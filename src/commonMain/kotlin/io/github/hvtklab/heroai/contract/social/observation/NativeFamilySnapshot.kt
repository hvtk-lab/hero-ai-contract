package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.social.model.SiblingRole
import kotlinx.serialization.Serializable

/**
 * One owner's observations from one source. Every slot is independent.
 * Null means unavailable, empty means read successfully. Retain competing IDs and roles.
 */
@Serializable
data class NativeFamilySnapshot(
    val fathers: Set<HeroId>? = null,
    val mothers: Set<HeroId>? = null,
    val children: Set<HeroId>? = null,
    val siblings: Map<HeroId, SiblingRole>? = null,
    /** Only actual unmapped role codes, never relationship scores or stages. */
    val unknownRoleCodes: Map<HeroId, Int>? = null,
) {
    internal fun validateOwner(owner: HeroId) {
        require(
            fathers?.contains(owner) != true && mothers?.contains(owner) != true &&
                children?.contains(owner) != true && siblings?.containsKey(owner) != true &&
                unknownRoleCodes?.containsKey(owner) != true,
        ) { "self family observation" }
    }
}
