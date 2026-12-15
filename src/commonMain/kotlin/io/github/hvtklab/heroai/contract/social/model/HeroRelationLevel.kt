package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

@Serializable
enum class HeroRelationLevel(val tier: Int) {
    ANTAGONISTIC(-3),
    GRUDGE(-2),
    AT_ODDS(-1),
    UNACQUAINTED(0),
    ACQUAINTANCE(1),
    FRIEND(2),
    GOOD_FRIEND(3),
    CLOSE_FRIEND(4),
    BONDED(5),
}
