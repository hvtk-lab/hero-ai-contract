package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.common.id.FactionId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

@Serializable
data class HeroRef(
    val heroId: HeroId,
    val name: String,
    val factionId: FactionId? = null,
)
