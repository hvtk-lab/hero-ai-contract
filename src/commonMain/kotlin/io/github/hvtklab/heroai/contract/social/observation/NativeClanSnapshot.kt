package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

/**
 * Independently optional observations for one native clan/gentry record (`ClanId` is the enclosing map key).
 * Null means unavailable; an empty set confirms an empty member list.
 */
@Serializable
data class NativeClanSnapshot(
    /** Current clan head (`FHOEIEHGOGH[0]` in live runtime), or `null` when unavailable or unconfirmed. */
    val headHeroId: HeroId? = null,
    /** Confirmed member hero IDs (including not-yet-appeared heroes when present in the native list). */
    val memberHeroIds: Set<HeroId>? = null,
)
