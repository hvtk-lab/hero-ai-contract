package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("battle_ended")
data class BattleEndedEvent(
    val date: GameDate,
    val cityId: CityId? = null,
    val cityName: String,
    val won: Boolean,
    val participantIds: List<HeroId>,
) : BridgeEvent
