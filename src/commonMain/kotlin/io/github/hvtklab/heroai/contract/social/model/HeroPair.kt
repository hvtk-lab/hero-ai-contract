package io.github.hvtklab.heroai.contract.social.model

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

@Serializable
data class HeroPair(
    val heroA: HeroId,
    val heroB: HeroId,
) {
    init {
        require(heroA != heroB) { "A hero cannot form a pair with themselves" }
    }

    fun toList(): List<HeroId> = listOf(heroA, heroB)

    companion object {
        fun of(first: HeroId, second: HeroId): HeroPair =
            if (first.value <= second.value) {
                HeroPair(heroA = first, heroB = second)
            } else {
                HeroPair(heroA = second, heroB = first)
            }
    }
}
