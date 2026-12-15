package io.github.hvtklab.heroai.contract.hero

import kotlinx.serialization.Serializable

@Serializable
data class HeroStats(
    val leadership: Int = 50,
    val valor: Int = 50,
    val intelligence: Int = 50,
    val politics: Int = 50,
    val charm: Int = 50,
    val will: Int = 50,
) {
    init {
        require(
            leadership >= 0 &&
                valor >= 0 &&
                intelligence >= 0 &&
                politics >= 0 &&
                charm >= 0 &&
                will >= 0,
        ) {
            "Hero stats must be non-negative"
        }
    }
}
