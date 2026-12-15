package io.github.hvtklab.heroai.contract.social.crush

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

@Serializable
data class PlayerCrushStatusDto(
    val heroId: HeroId,
    val isCrush: Boolean,
    val crushHeroIds: List<HeroId> = emptyList(),
)
