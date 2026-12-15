package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

@Serializable
enum class HeroRelationType {
    STRANGER,
    ACQUAINTANCE,
    FRIEND,
    CLOSE_FRIEND,
    SWORN_SIBLING,
    LOVER,
    SPOUSE,
    PARENT,
    CHILD,
    SIBLING,
    RIVAL,
    HOSTILE,
}
