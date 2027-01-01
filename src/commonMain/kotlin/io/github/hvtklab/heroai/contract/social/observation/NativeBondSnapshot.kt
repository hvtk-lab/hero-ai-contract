package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.social.model.BondType
import kotlinx.serialization.Serializable

/**
 * Independent mutable-bond observations per owner (`#81`, D11/D17).
 *
 * Each slot is independently nullable (`null` = unavailable read, empty collection = confirmed empty).
 * [romance] carries only unmarried romantic bonds (`BELOVED` or `LOVER`); married spouses belong in [spouse].
 * [unclassifiedRomance] holds partners confirmed in the unmarried romance source whose subtype cannot
 * be proven from native stage (D22), keeping classified partners intact without guessing `LOVER`.
 */
@Serializable
data class NativeBondSnapshot(
    val sworn: Set<HeroId>? = null,
    val romance: Map<HeroId, BondType>? = null,
    val spouse: Set<HeroId>? = null,
    val unclassifiedRomance: Set<HeroId>? = null,
) {
    init {
        require(
            romance?.values?.all { it == BondType.BELOVED || it == BondType.LOVER } != false,
        ) { "romance slot accepts only BELOVED or LOVER" }
        require(
            unclassifiedRomance.isNullOrEmpty() || romance != null,
        ) { "A nonempty unclassifiedRomance requires a complete romance map" }
        require(
            romance == null || unclassifiedRomance == null ||
                romance.keys.none { it in unclassifiedRomance },
        ) { "partner cannot appear in both romance and unclassifiedRomance" }
    }

    internal fun validateOwner(owner: HeroId) {
        require(
            sworn?.contains(owner) != true &&
                romance?.containsKey(owner) != true &&
                spouse?.contains(owner) != true &&
                unclassifiedRomance?.contains(owner) != true,
        ) { "self bond observation" }
    }
}
