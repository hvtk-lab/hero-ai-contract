package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

@Serializable
enum class RelationLevel(val tier: Int) {
    BLOOD_FEUD(-6),
    MORTAL_ENEMIES(-5),
    BITTER_ENEMIES(-4),
    ANTAGONISTIC(-3),
    GRUDGE(-2),
    AT_ODDS(-1),
    UNACQUAINTED(0),
    ACQUAINTED(1),
    FRIEND(2),
    GOOD_FRIEND(3),
    BEST_FRIEND(4),
    BONDED(5),
    KINDRED(6),
    LIFEBOUND(7),
}
