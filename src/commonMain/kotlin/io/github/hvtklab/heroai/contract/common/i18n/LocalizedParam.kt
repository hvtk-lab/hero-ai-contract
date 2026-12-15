package io.github.hvtklab.heroai.contract.common.i18n

import io.github.hvtklab.heroai.contract.common.id.CityId
import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
sealed interface LocalizedParam

@Serializable
@SerialName("text")
data class TextParam(
    val value: String,
) : LocalizedParam

@Serializable
@SerialName("hero")
data class HeroParam(
    val heroId: HeroId,
    val fallbackName: String,
) : LocalizedParam

@Serializable
@SerialName("city")
data class CityParam(
    val cityId: CityId,
    val fallbackName: String,
) : LocalizedParam

@Serializable
@SerialName("faction")
data class FactionParam(
    val factionId: FactionId,
    val fallbackName: String,
) : LocalizedParam
