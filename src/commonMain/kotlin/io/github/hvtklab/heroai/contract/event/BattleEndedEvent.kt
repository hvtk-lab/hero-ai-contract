package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BattleSide(
    val factionId: FactionId? = null,
    val won: Boolean,
    val participantIds: List<HeroId>,
    val initialTroops: Int? = null,
    val remainingTroops: Int? = null,
)

@Serializable
@SerialName("battle_ended")
data class BattleEndedEvent(
    val date: GameDate,
    val cityId: CityId? = null,
    val cityName: String,
    val won: Boolean = false,
    val participantIds: List<HeroId> = emptyList(),
    val battleName: String? = null,
    val sides: List<BattleSide>? = null,
) : BridgeEvent
