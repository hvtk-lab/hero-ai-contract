package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("day_tick")
data class DayTickEvent(
    val date: GameDate,
    val heroes: List<HeroSnapshot>,
) : BridgeEvent
