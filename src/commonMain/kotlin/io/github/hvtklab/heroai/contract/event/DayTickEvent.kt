package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("day_tick")
data class DayTickEvent(
    val date: GameDate,
    val heroes: List<HeroSnapshot>,
    /** Display names for referenced partners outside the simulation roster. */
    val referencedHeroNames: Map<HeroId, String>? = null,
    /** Hero IDs explicitly confirmed deceased in the native world roster (`Death` status). */
    val deceasedHeroIds: Set<HeroId>? = null,
) : BridgeEvent
