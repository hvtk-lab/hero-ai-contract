package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

/**
 * Player personal household observation scoped to [principalHeroId].
 * Null slots mean unavailable; empty sets confirm absence in that slot.
 */
@Serializable
data class NativeHouseholdSnapshot(
    val principalHeroId: HeroId,
    /** Confirmed active retainer IDs (`FDJBDOAONLG.BJKBMIBJOOD`). */
    val retainerHeroIds: Set<HeroId>? = null,
    /** Confirmed temporary borrowed retainer IDs (subset/overlay when readable). */
    val borrowedRetainerHeroIds: Set<HeroId>? = null,
) {
    init {
        require(retainerHeroIds?.contains(principalHeroId) != true) { "principal cannot be own retainer" }
        require(borrowedRetainerHeroIds?.contains(principalHeroId) != true) { "principal cannot be own borrowed retainer" }
    }
}
